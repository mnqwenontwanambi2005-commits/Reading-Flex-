package com.example.ui.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.StoryCatalog
import com.example.data.ai.FlexyAiRepository
import com.example.data.ai.FlexyMessage
import com.example.data.ai.FlexySender
import com.example.data.local.ReaderPreferencesStore
import com.example.data.local.ReaderSurfaceMode
import com.example.data.model.AppDestination
import com.example.data.model.Story
import com.example.data.model.StoryCategory
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

private const val TAG = "ReadingFlexVM"

data class ReadingFlexUiState(
    val activeDestination: AppDestination = AppDestination.HOME,
    val selectedCategory: StoryCategory? = null,
    val savedOnlyFilter: Boolean = false,
    val searchQuery: String = "",
    val activeReaderStory: Story? = null,
    val activeChapterIndex: Int = 0,
    val readerFontSizeSp: Int = 18,
    val readerUseSerif: Boolean = true,
    val readerSurfaceMode: ReaderSurfaceMode = ReaderSurfaceMode.OBSIDIAN,
    val savedStoryIds: Set<String> = emptySet(),
    val chapterProgress: Map<String, Int> = emptyMap(),
    val lastReadStoryId: String? = null,
    val activePlanId: String = "free",
    val allStories: List<Story> = StoryCatalog.allReadableStories(),
    // Live Flexy Mode AI state
    val flexyMessages: List<FlexyMessage> = emptyList(),
    val flexyContextStory: Story? = null,
    val flexyIsGenerating: Boolean = false,
    val flexyError: String? = null,
    val lastFailedPrompt: String? = null,
) {
    val isGoldPreviewActive: Boolean
        get() = activePlanId == "premium"

    val lastReadStory: Story?
        get() = StoryCatalog.findStoryById(lastReadStoryId)

    val filteredLibraryStories: List<Story>
        get() = allStories.filter { story ->
            val matchesSaved = !savedOnlyFilter || story.id in savedStoryIds
            val matchesCategory = selectedCategory == null || story.category == selectedCategory
            val trimmed = searchQuery.trim()
            val matchesQuery = trimmed.isEmpty() ||
                story.title.contains(trimmed, ignoreCase = true) ||
                story.author.contains(trimmed, ignoreCase = true) ||
                story.region.contains(trimmed, ignoreCase = true) ||
                story.category.title.contains(trimmed, ignoreCase = true)
            matchesSaved && matchesCategory && matchesQuery
        }
}

class ReadingFlexViewModel(
    application: Application,
) : AndroidViewModel(application) {

    private val prefsStore = ReaderPreferencesStore(application.applicationContext)
    private val flexyAi = FlexyAiRepository()
    private var flexyJob: Job? = null

    private val _uiState = MutableStateFlow(ReadingFlexUiState())
    val uiState: StateFlow<ReadingFlexUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            prefsStore.preferencesFlow.collect { prefs ->
                _uiState.update { state ->
                    state.copy(
                        savedStoryIds = prefs.savedStoryIds,
                        chapterProgress = prefs.chapterProgress,
                        lastReadStoryId = prefs.lastReadStoryId,
                        readerFontSizeSp = prefs.fontSizeSp,
                        readerUseSerif = prefs.useSerifFont,
                        readerSurfaceMode = prefs.surfaceMode,
                        activePlanId = prefs.activePlanId,
                    )
                }
            }
        }
    }

    fun navigateTo(destination: AppDestination) {
        _uiState.update { state ->
            state.copy(
                activeDestination = destination,
                activeReaderStory = null,
            )
        }
    }

    fun openCategoryInLibrary(category: StoryCategory) {
        _uiState.update { state ->
            state.copy(
                activeDestination = AppDestination.LIBRARY,
                selectedCategory = category,
                savedOnlyFilter = false,
                searchQuery = "",
                activeReaderStory = null,
            )
        }
    }

    fun selectCategoryFilter(category: StoryCategory?) {
        _uiState.update { it.copy(selectedCategory = category, savedOnlyFilter = false) }
    }

    fun toggleSavedFilter() {
        _uiState.update { state ->
            val nextSavedOnly = !state.savedOnlyFilter
            state.copy(
                savedOnlyFilter = nextSavedOnly,
                selectedCategory = if (nextSavedOnly) null else state.selectedCategory,
            )
        }
    }

    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }

    fun openStory(story: Story, startChapterIndex: Int? = null) {
        val savedIdx = _uiState.value.chapterProgress[story.id] ?: 0
        val resolvedIdx = (startChapterIndex ?: savedIdx).coerceIn(0, (story.chapters.size - 1).coerceAtLeast(0))
        _uiState.update {
            it.copy(
                activeReaderStory = story,
                activeChapterIndex = resolvedIdx,
            )
        }
        viewModelScope.launch {
            prefsStore.saveChapterProgress(story.id, resolvedIdx)
        }
    }

    fun closeStoryReader() {
        _uiState.update { it.copy(activeReaderStory = null) }
    }

    fun selectChapter(chapterIndex: Int) {
        val story = _uiState.value.activeReaderStory ?: return
        val clamped = chapterIndex.coerceIn(0, (story.chapters.size - 1).coerceAtLeast(0))
        _uiState.update { it.copy(activeChapterIndex = clamped) }
        viewModelScope.launch {
            prefsStore.saveChapterProgress(story.id, clamped)
        }
    }

    fun increaseReaderFontSize() {
        val next = (_uiState.value.readerFontSizeSp + 2).coerceAtMost(24)
        _uiState.update { it.copy(readerFontSizeSp = next) }
        viewModelScope.launch { prefsStore.setFontSize(next) }
    }

    fun decreaseReaderFontSize() {
        val next = (_uiState.value.readerFontSizeSp - 2).coerceAtLeast(14)
        _uiState.update { it.copy(readerFontSizeSp = next) }
        viewModelScope.launch { prefsStore.setFontSize(next) }
    }

    fun toggleReaderFontFamily() {
        val next = !_uiState.value.readerUseSerif
        _uiState.update { it.copy(readerUseSerif = next) }
        viewModelScope.launch { prefsStore.setUseSerif(next) }
    }

    fun setReaderSurfaceMode(mode: ReaderSurfaceMode) {
        _uiState.update { it.copy(readerSurfaceMode = mode) }
        viewModelScope.launch { prefsStore.setSurfaceMode(mode) }
    }

    fun toggleBookmark(storyId: String) {
        viewModelScope.launch {
            prefsStore.toggleBookmark(storyId)
        }
    }

    fun setActivePlanPreview(planId: String) {
        _uiState.update { it.copy(activePlanId = planId) }
        viewModelScope.launch {
            prefsStore.setActivePlanId(planId)
        }
    }

    // --- Live Flexy Mode AI Integration ---

    fun askFlexyAboutStory(story: Story) {
        _uiState.update { state ->
            state.copy(
                activeReaderStory = null,
                activeDestination = AppDestination.FLEXY_MODE,
                flexyContextStory = story,
                flexyError = null,
            )
        }
        sendFlexyMessage(
            "Tell me about the cultural themes and symbolism behind \"${story.title}\" by ${story.author}, and give me 2 thoughtful book club questions.",
        )
    }

    fun clearFlexyStoryContext() {
        _uiState.update { it.copy(flexyContextStory = null) }
    }

    fun clearFlexyConversation() {
        flexyJob?.cancel()
        _uiState.update {
            it.copy(
                flexyMessages = emptyList(),
                flexyIsGenerating = false,
                flexyError = null,
                lastFailedPrompt = null,
            )
        }
    }

    fun retryLastFlexyMessage() {
        val prompt = _uiState.value.lastFailedPrompt ?: return
        _uiState.update { it.copy(flexyError = null) }
        sendFlexyMessage(prompt, skipAddingUserBubble = true)
    }

    fun sendFlexyMessage(rawText: String, skipAddingUserBubble: Boolean = false) {
        val prompt = rawText.trim()
        if (prompt.isEmpty() || _uiState.value.flexyIsGenerating) return

        val historySnapshot = _uiState.value.flexyMessages
        val activeStory = _uiState.value.flexyContextStory
        val userMessage = FlexyMessage(
            id = "u_${UUID.randomUUID()}",
            sender = FlexySender.USER,
            text = prompt,
        )
        val streamingId = "f_${UUID.randomUUID()}"
        val placeholderMessage = FlexyMessage(
            id = streamingId,
            sender = FlexySender.FLEXY,
            text = "",
            isStreaming = true,
        )

        _uiState.update { state ->
            state.copy(
                flexyMessages = if (skipAddingUserBubble) {
                    state.flexyMessages + placeholderMessage
                } else {
                    state.flexyMessages + userMessage + placeholderMessage
                },
                flexyIsGenerating = true,
                flexyError = null,
                lastFailedPrompt = null,
            )
        }

        flexyJob?.cancel()
        flexyJob = viewModelScope.launch {
            try {
                flexyAi.streamReply(
                    historyMessages = historySnapshot,
                    userMessage = prompt,
                    activeStory = activeStory,
                ).collect { accumulated ->
                    _uiState.update { state ->
                        state.copy(
                            flexyMessages = state.flexyMessages.map { msg ->
                                if (msg.id == streamingId) {
                                    msg.copy(text = accumulated, isStreaming = true)
                                } else {
                                    msg
                                }
                            },
                        )
                    }
                }

                _uiState.update { state ->
                    state.copy(
                        flexyMessages = state.flexyMessages.map { msg ->
                            if (msg.id == streamingId) {
                                msg.copy(isStreaming = false)
                            } else {
                                msg
                            }
                        },
                        flexyIsGenerating = false,
                    )
                }
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Flexy Mode timed out", e)
                failStreamingMessage(
                    streamingId = streamingId,
                    failedPrompt = prompt,
                    errorMessage = "Flexy took a little too long to respond. Please tap retry.",
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Flexy Mode generation failed", e)
                failStreamingMessage(
                    streamingId = streamingId,
                    failedPrompt = prompt,
                    errorMessage = e.localizedMessage ?: "Unable to reach Flexy right now. Please try again.",
                )
            }
        }
    }

    private fun failStreamingMessage(
        streamingId: String,
        failedPrompt: String,
        errorMessage: String,
    ) {
        _uiState.update { state ->
            state.copy(
                flexyMessages = state.flexyMessages.filterNot { it.id == streamingId && it.text.isBlank() }
                    .map { msg -> if (msg.id == streamingId) msg.copy(isStreaming = false) else msg },
                flexyIsGenerating = false,
                flexyError = errorMessage,
                lastFailedPrompt = failedPrompt,
            )
        }
    }
}
