package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.ai.FlexyMessage
import com.example.data.ai.FlexySender
import com.example.data.model.Story
import com.example.ui.theme.ErrorContainerDark
import com.example.ui.theme.ErrorCrimson
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.IvoryText
import com.example.ui.theme.MutedBronzeText
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.ObsidianDeep
import com.example.ui.theme.ObsidianNight
import com.example.ui.theme.ObsidianOutline
import com.example.ui.theme.ParchmentText

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun FlexyModeScreen(
    messages: List<FlexyMessage>,
    contextStory: Story?,
    isGenerating: Boolean,
    errorMessage: String?,
    onSendMessage: (String) -> Unit,
    onRetry: () -> Unit,
    onClearConversation: () -> Unit,
    onClearContextStory: () -> Unit,
    modifier: Modifier = Modifier,
) {
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    val starterPrompts = listOf(
        stringResource(R.string.flexy_prompt_1),
        stringResource(R.string.flexy_prompt_2),
        stringResource(R.string.flexy_prompt_3),
        stringResource(R.string.flexy_prompt_4),
    )

    // Keep newest message visible while streaming
    val latestTextLength = messages.lastOrNull()?.text?.length ?: 0
    LaunchedEffect(messages.size, latestTextLength) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    val submitMessage: () -> Unit = {
        val text = inputText.trim()
        if (text.isNotEmpty() && !isGenerating) {
            onSendMessage(text)
            inputText = ""
        }
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianNight)
            .imePadding(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 820.dp)
                .align(Alignment.TopCenter),
        ) {
            // Flexy Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(ObsidianDeep)
                    .padding(horizontal = 20.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.weight(1f),
                ) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(GoldPrimary.copy(alpha = 0.16f))
                            .border(1.dp, GoldPrimary.copy(alpha = 0.65f), CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = GoldBright,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                    Column {
                        Text(
                            text = stringResource(R.string.flexy_title),
                            style = MaterialTheme.typography.titleLarge.copy(color = IvoryText),
                        )
                        Text(
                            text = stringResource(R.string.flexy_subtitle),
                            style = MaterialTheme.typography.bodySmall,
                            color = GoldPrimary,
                        )
                    }
                }

                if (messages.isNotEmpty()) {
                    IconButton(
                        onClick = onClearConversation,
                        enabled = !isGenerating,
                        modifier = Modifier.testTag("flexy_clear_chat"),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.DeleteOutline,
                            contentDescription = stringResource(R.string.flexy_clear_chat),
                            tint = ParchmentText,
                        )
                    }
                }
            }

            // Optional active story context chip
            AnimatedVisibility(visible = contextStory != null) {
                contextStory?.let { story ->
                    Surface(
                        color = GoldContainer.copy(alpha = 0.72f),
                        border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.4f)),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                    ) {
                        Row(
                            modifier = Modifier.padding(start = 12.dp, end = 4.dp, top = 2.dp, bottom = 2.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = stringResource(R.string.flexy_context_label, story.title),
                                style = MaterialTheme.typography.labelMedium,
                                color = GoldBright,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.weight(1f),
                            )
                            IconButton(
                                onClick = onClearContextStory,
                                modifier = Modifier.testTag("flexy_clear_context"),
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Close,
                                    contentDescription = stringResource(R.string.flexy_remove_context),
                                    tint = GoldBright,
                                    modifier = Modifier.size(18.dp),
                                )
                            }
                        }
                    }
                }
            }

            // Conversation list or warm welcome screen
            if (messages.isEmpty()) {
                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(18.dp),
                ) {
                    item(key = "welcome_card") {
                        Surface(
                            shape = RoundedCornerShape(24.dp),
                            color = ObsidianCard,
                            border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.45f)),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .background(
                                        Brush.verticalGradient(
                                            listOf(
                                                GoldContainer.copy(alpha = 0.55f),
                                                ObsidianCard,
                                            ),
                                        ),
                                    )
                                    .padding(22.dp),
                                verticalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                Text(
                                    text = stringResource(R.string.flexy_welcome_eyebrow),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = GoldPrimary,
                                )
                                Text(
                                    text = stringResource(R.string.flexy_welcome_headline),
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = IvoryText,
                                )
                                Text(
                                    text = stringResource(R.string.flexy_welcome_body),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = ParchmentText,
                                    lineHeight = 20.sp,
                                )
                            }
                        }
                    }

                    item(key = "starter_prompts") {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(
                                text = "TRY ASKING",
                                style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.2.sp),
                                color = MutedBronzeText,
                            )
                            FlowRow(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                starterPrompts.forEachIndexed { idx, prompt ->
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = ObsidianCard,
                                        border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.35f)),
                                        modifier = Modifier
                                            .testTag("flexy_prompt_chip_$idx")
                                            .clip(RoundedCornerShape(14.dp))
                                            .clickable(enabled = !isGenerating) {
                                                onSendMessage(prompt)
                                            },
                                    ) {
                                        Text(
                                            text = prompt,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = GoldBright,
                                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                LazyColumn(
                    state = listState,
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(messages, key = { it.id }) { message ->
                        FlexyMessageBubble(message = message)
                    }
                }
            }

            // Transparent error surface with Retry
            AnimatedVisibility(visible = !errorMessage.isNullOrBlank()) {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = ErrorContainerDark,
                    border = BorderStroke(1.dp, ErrorCrimson.copy(alpha = 0.55f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 6.dp),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Text(
                            text = errorMessage.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = IvoryText,
                            modifier = Modifier.weight(1f),
                        )
                        TextButton(
                            onClick = onRetry,
                            modifier = Modifier.testTag("flexy_retry_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Refresh,
                                contentDescription = null,
                                tint = GoldBright,
                                modifier = Modifier.size(16.dp),
                            )
                            Spacer(modifier = Modifier.size(4.dp))
                            Text(
                                text = stringResource(R.string.flexy_retry),
                                color = GoldBright,
                                style = MaterialTheme.typography.labelLarge,
                            )
                        }
                    }
                }
            }

            // Composer Bar
            Surface(
                color = ObsidianDeep,
                border = BorderStroke(1.dp, ObsidianOutline),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    OutlinedTextField(
                        value = inputText,
                        onValueChange = { inputText = it },
                        placeholder = {
                            Text(
                                text = stringResource(R.string.flexy_input_hint),
                                color = MutedBronzeText,
                                style = MaterialTheme.typography.bodyMedium,
                            )
                        },
                        maxLines = 4,
                        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                        keyboardActions = KeyboardActions(onSend = { submitMessage() }),
                        shape = RoundedCornerShape(18.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GoldPrimary,
                            unfocusedBorderColor = ObsidianOutline,
                            focusedContainerColor = ObsidianCard,
                            unfocusedContainerColor = ObsidianCard,
                            focusedTextColor = IvoryText,
                            unfocusedTextColor = IvoryText,
                            cursorColor = GoldBright,
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("flexy_input_field"),
                    )

                    Surface(
                        shape = CircleShape,
                        color = if (inputText.isNotBlank() && !isGenerating) GoldPrimary else ObsidianCard,
                        border = BorderStroke(
                            1.dp,
                            if (inputText.isNotBlank() && !isGenerating) GoldPrimary else ObsidianOutline,
                        ),
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("flexy_send_button")
                            .clip(CircleShape)
                            .clickable(
                                enabled = inputText.isNotBlank() && !isGenerating,
                                onClick = submitMessage,
                            ),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            if (isGenerating) {
                                CircularProgressIndicator(
                                    color = GoldBright,
                                    strokeWidth = 2.dp,
                                    modifier = Modifier.size(20.dp),
                                )
                            } else {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Rounded.Send,
                                    contentDescription = stringResource(R.string.flexy_send),
                                    tint = if (inputText.isNotBlank()) ObsidianNight else MutedBronzeText,
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FlexyMessageBubble(
    message: FlexyMessage,
) {
    val isUser = message.sender == FlexySender.USER
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start,
    ) {
        Surface(
            shape = RoundedCornerShape(
                topStart = 18.dp,
                topEnd = 18.dp,
                bottomStart = if (isUser) 18.dp else 4.dp,
                bottomEnd = if (isUser) 4.dp else 18.dp,
            ),
            color = if (isUser) GoldContainer else ObsidianCard,
            border = BorderStroke(
                1.dp,
                if (isUser) GoldPrimary.copy(alpha = 0.55f) else ObsidianOutline,
            ),
            modifier = Modifier.widthIn(max = 310.dp),
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                if (!isUser) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = GoldPrimary,
                            modifier = Modifier.size(13.dp),
                        )
                        Text(
                            text = "FLEXY",
                            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
                            color = GoldPrimary,
                        )
                    }
                }

                if (message.text.isBlank() && message.isStreaming) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        CircularProgressIndicator(
                            color = GoldBright,
                            strokeWidth = 2.dp,
                            modifier = Modifier.size(14.dp),
                        )
                        Text(
                            text = stringResource(R.string.flexy_thinking),
                            style = MaterialTheme.typography.bodySmall,
                            color = ParchmentText,
                        )
                    }
                } else {
                    Text(
                        text = message.text,
                        style = MaterialTheme.typography.bodyLarge.copy(
                            fontSize = 14.5.sp,
                            lineHeight = 21.sp,
                        ),
                        color = if (isUser) IvoryText else IvoryText.copy(alpha = 0.94f),
                    )
                }
            }
        }
    }
}
