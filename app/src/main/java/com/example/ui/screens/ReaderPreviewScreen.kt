package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.FormatListBulleted
import androidx.compose.material.icons.outlined.TextFields
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.local.ReaderSurfaceMode
import com.example.data.model.Story
import com.example.ui.components.AdinkraGoldDivider
import com.example.ui.components.StoryCoverArt
import com.example.ui.components.TierBadge
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldDeep
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.IvoryText
import com.example.ui.theme.MutedBronzeText
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.ObsidianNight
import com.example.ui.theme.ObsidianOutline
import com.example.ui.theme.ParchmentText
import com.example.ui.theme.PlayfairDisplayFontFamily
import com.example.ui.theme.PlusJakartaSansFontFamily

private data class ReaderPalette(
    val background: Color,
    val surface: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val accent: Color,
    val outline: Color,
)

private fun paletteFor(mode: ReaderSurfaceMode): ReaderPalette = when (mode) {
    ReaderSurfaceMode.OBSIDIAN -> ReaderPalette(
        background = ObsidianNight,
        surface = ObsidianCard,
        textPrimary = IvoryText.copy(alpha = 0.94f),
        textSecondary = ParchmentText,
        accent = GoldBright,
        outline = ObsidianOutline,
    )
    ReaderSurfaceMode.SEPIA -> ReaderPalette(
        background = Color(0xFF2B2118),
        surface = Color(0xFF362A1F),
        textPrimary = Color(0xFFF3E4CE),
        textSecondary = Color(0xFFCBB699),
        accent = GoldSoftFallback,
        outline = Color(0xFF4D3C2C),
    )
    ReaderSurfaceMode.IVORY -> ReaderPalette(
        background = Color(0xFFF8F2E4),
        surface = Color(0xFFEEE5D0),
        textPrimary = Color(0xFF1E1912),
        textSecondary = Color(0xFF5D503C),
        accent = GoldDeep,
        outline = Color(0xFFD5C8AC),
    )
}

private val GoldSoftFallback = Color(0xFFE5C467)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReaderPreviewScreen(
    story: Story,
    chapterIndex: Int,
    fontSizeSp: Int,
    useSerifFont: Boolean,
    surfaceMode: ReaderSurfaceMode,
    isBookmarked: Boolean,
    onBack: () -> Unit,
    onSelectChapter: (Int) -> Unit,
    onIncreaseFontSize: () -> Unit,
    onDecreaseFontSize: () -> Unit,
    onToggleFontFamily: () -> Unit,
    onSelectSurfaceMode: (ReaderSurfaceMode) -> Unit,
    onToggleBookmark: () -> Unit,
    onAskFlexyAboutStory: () -> Unit,
    modifier: Modifier = Modifier,
) {
    BackHandler(onBack = onBack)

    var showChaptersSheet by remember { mutableStateOf(false) }
    var showTypographySheet by remember { mutableStateOf(false) }
    val scrollState = rememberScrollState()

    val safeIndex = chapterIndex.coerceIn(0, (story.chapters.size - 1).coerceAtLeast(0))
    val currentChapter = story.chapters[safeIndex]
    val progressFraction = (safeIndex + 1).toFloat() / story.chapters.size.coerceAtLeast(1).toFloat()

    // Scroll back to top smoothly when moving between chapters
    LaunchedEffect(story.id, safeIndex) {
        scrollState.scrollTo(0)
    }

    val targetPalette = paletteFor(surfaceMode)
    val bgColor by animateColorAsState(targetPalette.background, label = "reader_bg")
    val barColor by animateColorAsState(targetPalette.surface, label = "reader_bar")
    val textColor by animateColorAsState(targetPalette.textPrimary, label = "reader_text")
    val secondaryColor by animateColorAsState(targetPalette.textSecondary, label = "reader_secondary")
    val accentColor by animateColorAsState(targetPalette.accent, label = "reader_accent")

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(bgColor),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 760.dp)
                .align(Alignment.TopCenter),
        ) {
            // Top Reader Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 6.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.testTag("reader_back_button"),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                        contentDescription = stringResource(R.string.reader_back),
                        tint = textColor,
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = story.title,
                        style = MaterialTheme.typography.titleSmall.copy(color = textColor),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = stringResource(R.string.home_chapter_progress, safeIndex + 1, story.totalChapters),
                        style = MaterialTheme.typography.labelSmall,
                        color = accentColor,
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { showChaptersSheet = true },
                        modifier = Modifier.testTag("reader_chapters_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.FormatListBulleted,
                            contentDescription = stringResource(R.string.reader_chapters),
                            tint = textColor,
                        )
                    }
                    IconButton(
                        onClick = onToggleBookmark,
                        modifier = Modifier.testTag("reader_bookmark_button"),
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                            contentDescription = stringResource(
                                if (isBookmarked) R.string.reader_saved else R.string.reader_save,
                            ),
                            tint = if (isBookmarked) GoldPrimary else textColor,
                        )
                    }
                }
            }

            LinearProgressIndicator(
                progress = { progressFraction },
                color = GoldPrimary,
                trackColor = targetPalette.outline.copy(alpha = 0.55f),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(2.5.dp),
            )

            // Main Reading Canvas
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(scrollState)
                    .padding(horizontal = 24.dp, vertical = 20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp),
            ) {
                if (safeIndex == 0) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        StoryCoverArt(
                            story = story,
                            showCompactTitle = true,
                            modifier = Modifier
                                .width(84.dp)
                                .aspectRatio(3f / 4f),
                        )

                        Column(
                            modifier = Modifier.weight(1f),
                            verticalArrangement = Arrangement.spacedBy(5.dp),
                        ) {
                            TierBadge(tier = story.tier)
                            Text(
                                text = story.title,
                                style = MaterialTheme.typography.headlineMedium,
                                color = textColor,
                            )
                            Text(
                                text = story.subtitle,
                                style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                                color = accentColor,
                            )
                            Text(
                                text = stringResource(R.string.reader_by_author, story.author, story.region),
                                style = MaterialTheme.typography.bodySmall,
                                color = secondaryColor,
                            )
                        }
                    }
                    AdinkraGoldDivider(color = accentColor.copy(alpha = 0.45f))
                }

                // Chapter Title Heading
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(
                        text = stringResource(R.string.reader_chapter_label, currentChapter.number),
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.6.sp),
                        color = accentColor,
                    )
                    Text(
                        text = currentChapter.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = textColor,
                        textAlign = TextAlign.Center,
                    )
                }

                val activeFont = if (useSerifFont) PlayfairDisplayFontFamily else PlusJakartaSansFontFamily

                Column(verticalArrangement = Arrangement.spacedBy(18.dp)) {
                    currentChapter.paragraphs.forEach { paragraph ->
                        Text(
                            text = paragraph,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontFamily = activeFont,
                                fontSize = fontSizeSp.sp,
                                lineHeight = (fontSizeSp * 1.72f).sp,
                                letterSpacing = if (useSerifFont) 0.15.sp else 0.2.sp,
                            ),
                            color = textColor,
                        )
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))
                AdinkraGoldDivider(color = accentColor.copy(alpha = 0.40f))

                // Chapter Navigation Controls
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    OutlinedButton(
                        onClick = { onSelectChapter(safeIndex - 1) },
                        enabled = safeIndex > 0,
                        border = BorderStroke(
                            1.dp,
                            if (safeIndex > 0) GoldPrimary.copy(alpha = 0.65f) else targetPalette.outline,
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("reader_prev_chapter"),
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.reader_prev_chapter),
                            style = MaterialTheme.typography.labelLarge,
                        )
                    }

                    if (safeIndex < story.chapters.lastIndex) {
                        Button(
                            onClick = { onSelectChapter(safeIndex + 1) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = GoldPrimary,
                                contentColor = ObsidianNight,
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("reader_next_chapter"),
                        ) {
                            Text(
                                text = stringResource(R.string.reader_next_chapter),
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                            )
                        }
                    } else {
                        Button(
                            onClick = onAskFlexyAboutStory,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = GoldPrimary,
                                contentColor = ObsidianNight,
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("reader_finish_ask_flexy"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp),
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = stringResource(R.string.reader_ask_flexy),
                                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            )
                        }
                    }
                }

                if (safeIndex == story.chapters.lastIndex) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = barColor,
                        border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.4f)),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = GoldPrimary,
                                    modifier = Modifier.size(18.dp),
                                )
                                Text(
                                    text = stringResource(R.string.reader_story_complete, story.totalChapters),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = textColor,
                                )
                            }
                            Text(
                                text = stringResource(R.string.reader_ask_flexy_cta),
                                style = MaterialTheme.typography.bodySmall,
                                color = secondaryColor,
                                textAlign = TextAlign.Center,
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
            }

            // Bottom Reader Toolbar
            Surface(
                color = barColor,
                border = BorderStroke(1.dp, targetPalette.outline),
                shape = RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp),
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    // Quick Ask Flexy button
                    Box(
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("reader_toolbar_ask_flexy")
                            .clip(RoundedCornerShape(12.dp))
                            .clickable(onClick = onAskFlexyAboutStory),
                        contentAlignment = Alignment.Center,
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = GoldPrimary,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(
                                text = stringResource(R.string.reader_ask_flexy),
                                style = MaterialTheme.typography.labelLarge,
                                color = accentColor,
                            )
                        }
                    }

                    // Quick font size & typography trigger
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(2.dp),
                    ) {
                        IconButton(
                            onClick = onDecreaseFontSize,
                            enabled = fontSizeSp > 14,
                            modifier = Modifier.testTag("reader_font_decrease"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Remove,
                                contentDescription = stringResource(R.string.reader_text_smaller),
                                tint = if (fontSizeSp > 14) accentColor else secondaryColor.copy(alpha = 0.45f),
                            )
                        }

                        Text(
                            text = stringResource(R.string.reader_text_size_label, fontSizeSp),
                            style = MaterialTheme.typography.labelLarge,
                            color = textColor,
                        )

                        IconButton(
                            onClick = onIncreaseFontSize,
                            enabled = fontSizeSp < 24,
                            modifier = Modifier.testTag("reader_font_increase"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Add,
                                contentDescription = stringResource(R.string.reader_text_larger),
                                tint = if (fontSizeSp < 24) accentColor else secondaryColor.copy(alpha = 0.45f),
                            )
                        }

                        IconButton(
                            onClick = { showTypographySheet = true },
                            modifier = Modifier.testTag("reader_display_settings_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.TextFields,
                                contentDescription = stringResource(R.string.reader_display_settings),
                                tint = textColor,
                            )
                        }
                    }
                }
            }
        }
    }

    if (showChaptersSheet) {
        ModalBottomSheet(
            onDismissRequest = { showChaptersSheet = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = ObsidianCard,
            contentColor = IvoryText,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 28.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text(
                    text = story.title,
                    style = MaterialTheme.typography.titleLarge,
                    color = IvoryText,
                )
                Text(
                    text = stringResource(R.string.reader_chapters),
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.2.sp),
                    color = GoldPrimary,
                )
                Spacer(modifier = Modifier.height(4.dp))
                story.chapters.forEachIndexed { index, chapter ->
                    val isCurrent = index == safeIndex
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = if (isCurrent) GoldContainer else ObsidianNight.copy(alpha = 0.7f),
                        border = BorderStroke(
                            1.dp,
                            if (isCurrent) GoldPrimary else ObsidianOutline,
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("chapter_sheet_item_$index")
                            .clip(RoundedCornerShape(14.dp))
                            .clickable {
                                onSelectChapter(index)
                                showChaptersSheet = false
                            },
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Text(
                                text = String.format("%02d", chapter.number),
                                style = MaterialTheme.typography.titleMedium,
                                color = if (isCurrent) GoldBright else MutedBronzeText,
                            )
                            Text(
                                text = chapter.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = if (isCurrent) IvoryText else ParchmentText,
                                modifier = Modifier.weight(1f),
                            )
                            if (isCurrent) {
                                Text(
                                    text = "READING",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = GoldBright,
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (showTypographySheet) {
        ModalBottomSheet(
            onDismissRequest = { showTypographySheet = false },
            sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
            containerColor = ObsidianCard,
            contentColor = IvoryText,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp),
            ) {
                Text(
                    text = stringResource(R.string.reader_display_settings),
                    style = MaterialTheme.typography.titleLarge,
                    color = IvoryText,
                )

                // Font family toggle
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (useSerifFont) GoldContainer else ObsidianNight,
                        border = BorderStroke(1.dp, if (useSerifFont) GoldPrimary else ObsidianOutline),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { if (!useSerifFont) onToggleFontFamily() },
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "Aa ${stringResource(R.string.reader_font_serif)}",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontFamily = PlayfairDisplayFontFamily,
                                ),
                                color = if (useSerifFont) GoldBright else ParchmentText,
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (!useSerifFont) GoldContainer else ObsidianNight,
                        border = BorderStroke(1.dp, if (!useSerifFont) GoldPrimary else ObsidianOutline),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .clickable { if (useSerifFont) onToggleFontFamily() },
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "Aa ${stringResource(R.string.reader_font_sans)}",
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontFamily = PlusJakartaSansFontFamily,
                                ),
                                color = if (!useSerifFont) GoldBright else ParchmentText,
                            )
                        }
                    }
                }

                // Surface Theme Picker
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = stringResource(R.string.reader_surface_label),
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.2.sp),
                        color = MutedBronzeText,
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        ReaderSurfaceMode.entries.forEach { mode ->
                            val swatchPalette = paletteFor(mode)
                            val isSelected = surfaceMode == mode
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable { onSelectSurfaceMode(mode) }
                                    .padding(vertical = 6.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(6.dp),
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(48.dp)
                                        .clip(CircleShape)
                                        .background(swatchPalette.background)
                                        .border(
                                            width = if (isSelected) 2.5.dp else 1.dp,
                                            color = if (isSelected) GoldPrimary else ObsidianOutline,
                                            shape = CircleShape,
                                        ),
                                )
                                Text(
                                    text = mode.label,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (isSelected) GoldBright else ParchmentText,
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
