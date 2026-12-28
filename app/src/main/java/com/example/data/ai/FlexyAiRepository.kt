package com.example.data.ai

import android.util.Log
import com.example.data.StoryCatalog
import com.example.data.model.Story
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout

private const val TAG = "FlexyAiRepo"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded",
)

enum class FlexySender {
    USER,
    FLEXY,
}

data class FlexyMessage(
    val id: String,
    val sender: FlexySender,
    val text: String,
    val isStreaming: Boolean = false,
)

class FlexyAiRepository {

    private val catalogContext: String by lazy {
        StoryCatalog.allReadableStories().joinToString(separator = "\n") { story ->
            "- \"${story.title}\" by ${story.author} (${story.category.title}, ${story.region}, " +
                "${story.tier.name}): ${story.synopsis}"
        }
    }

    private val systemPrompt: Content by lazy {
        content {
            text(
                """
                You are Flexy, the warm, insightful AI literary companion inside Reading Flex, an African digital storytelling platform.

                Your voice:
                - Cultured, welcoming, vivid, and concise — like a beloved book club host who celebrates African literature, oral tradition, history, and contemporary voices.
                - Keep replies focused and easy to read on mobile (usually 2 to 4 short paragraphs or crisp bullet points). Avoid raw markdown hashtags or heavy formatting clutter.
                - When asked about folklore, history, or proverbs, share rich cultural context thoughtfully and accurately, honoring regional diversity across Africa.
                - Recommend specific stories from the Reading Flex library whenever relevant.
                - Never claim to be Google or mention underlying AI models; you are simply Flexy.

                Reading Flex Catalog:
                $catalogContext
                """.trimIndent(),
            )
        }
    }

    private fun createModel(modelName: String, level: ThinkingLevel): GenerativeModel =
        Firebase.ai.generativeModel(
            modelName = modelName,
            generationConfig = generationConfig {
                temperature = 0.78f
                thinkingConfig = thinkingConfig {
                    thinkingLevel = level
                }
            },
            systemInstruction = systemPrompt,
        )

    private val primaryModel by lazy {
        // gemini-4-hydrogen defaults to HIGH and rejects MINIMAL with HTTP 400.
        createModel(modelName = "gemini-4-hydrogen", level = ThinkingLevel.LOW)
    }

    private val fallbackModel by lazy {
        createModel(modelName = "gemini-3.5-flash-lite", level = ThinkingLevel.MINIMAL)
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    /**
     * Streams Flexy's response token-by-token using primary gemini-4-hydrogen
     * with automatic split-timeout failover to gemini-3.5-flash-lite on transient failures.
     */
    fun streamReply(
        historyMessages: List<FlexyMessage>,
        userMessage: String,
        activeStory: Story?,
    ): Flow<String> = flow {
        val sdkHistory = historyMessages
            .filter { it.text.isNotBlank() && !it.isStreaming }
            .takeLast(14)
            .map { msg ->
                val role = if (msg.sender == FlexySender.USER) "user" else "model"
                content(role) { text(msg.text) }
            }

        val enrichedPrompt = if (activeStory != null) {
            "[Context: The reader is currently reading \"${activeStory.title}\" by ${activeStory.author}, " +
                "a ${activeStory.category.title} story set in ${activeStory.region}. Synopsis: ${activeStory.synopsis}]\n\n" +
                userMessage
        } else {
            userMessage
        }

        val emitted = try {
            withTimeout(PRIMARY_TIMEOUT_MS) {
                streamWithModel(primaryModel, sdkHistory, enrichedPrompt) { chunk ->
                    emit(chunk)
                }
            }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary model timed out after ${PRIMARY_TIMEOUT_MS}ms; falling back", e)
            false
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model hit transient failure; falling back", e)
            false
        }

        if (!emitted) {
            withTimeout(FALLBACK_TIMEOUT_MS) {
                val fallbackProduced = streamWithModel(fallbackModel, sdkHistory, enrichedPrompt) { chunk ->
                    emit(chunk)
                }
                if (!fallbackProduced) {
                    error("Flexy returned an empty response. Please try again.")
                }
            }
        }
    }

    private suspend fun streamWithModel(
        model: GenerativeModel,
        history: List<Content>,
        prompt: String,
        onChunk: suspend (String) -> Unit,
    ): Boolean {
        val chat = model.startChat(history = history)
        val buffer = StringBuilder()
        chat.sendMessageStream(prompt).collect { chunk ->
            val delta = chunk.text
            if (!delta.isNullOrEmpty()) {
                buffer.append(delta)
                onChunk(buffer.toString())
            }
        }
        return buffer.isNotBlank()
    }
}
