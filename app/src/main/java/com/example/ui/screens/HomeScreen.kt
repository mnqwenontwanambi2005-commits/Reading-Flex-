package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.StoryCatalog
import com.example.data.model.Story
import com.example.data.model.StoryCategory
import com.example.ui.components.AdinkraGoldDivider
import com.example.ui.components.CategoryCard
import com.example.ui.components.FeaturedStoryCard
import com.example.ui.components.ReadingFlexLogoMark
import com.example.ui.components.StoryCoverArt
import com.example.ui.components.StoryRowCard
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldDeep
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.IvoryText
import com.example.ui.theme.MutedBronzeText
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.ObsidianDeep
import com.example.ui.theme.ObsidianNight
import com.example.ui.theme.ObsidianOutline
import com.example.ui.theme.ParchmentText

@Composable
fun HomeScreen(
    savedStoryIds: Set<String>,
    lastReadStory: Story?,
    lastReadChapterIndex: Int,
    isGoldPreviewActive: Boolean,
    onReadStory: (Story) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onCategoryClick: (StoryCategory) -> Unit,
    onOpenLibrary: () -> Unit,
    onOpenFlexyMode: () -> Unit,
    onOpenMembership: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val heroStory = StoryCatalog.featuredHeroStory
    val featuredStories = StoryCatalog.featuredStories
    val trendingStories = StoryCatalog.trendingStories
    val categories = StoryCategory.entries

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF15110B),
                        ObsidianNight,
                        ObsidianNight,
                    ),
                ),
            ),
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 920.dp)
                .align(Alignment.TopCenter),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(26.dp),
        ) {
            item(key = "header") {
                HomeTopHeader(
                    isGoldPreviewActive = isGoldPreviewActive,
                    onOpenMembership = onOpenMembership,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                )
            }

            item(key = "hero") {
                HeroSpotlightBanner(
                    story = heroStory,
                    onReadPreview = { onReadStory(heroStory) },
                    onExploreLibrary = onOpenLibrary,
                    modifier = Modifier.padding(horizontal = 20.dp),
                )
            }

            if (lastReadStory != null) {
                item(key = "continue_reading") {
                    ContinueReadingCard(
                        story = lastReadStory,
                        chapterIndex = lastReadChapterIndex,
                        onResume = { onReadStory(lastReadStory) },
                        modifier = Modifier.padding(horizontal = 20.dp),
                    )
                }
            }

            item(key = "categories") {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    SectionHeading(
                        title = stringResource(R.string.home_categories_title),
                        subtitle = stringResource(R.string.home_categories_subtitle),
                    )
                    CategoriesResponsiveGrid(
                        categories = categories,
                        onCategoryClick = onCategoryClick,
                    )
                }
            }

            item(key = "featured_carousel") {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(start = 20.dp, end = 8.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = stringResource(R.string.home_featured_stories_title),
                            style = MaterialTheme.typography.headlineMedium,
                            color = IvoryText,
                            modifier = Modifier.weight(1f),
                        )
                        TextButton(
                            onClick = onOpenLibrary,
                            modifier = Modifier.testTag("home_see_all_featured"),
                        ) {
                            Text(
                                text = stringResource(R.string.home_see_all),
                                color = GoldBright,
                                style = MaterialTheme.typography.labelLarge,
                            )
                            Spacer(modifier = Modifier.width(2.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = null,
                                tint = GoldBright,
                                modifier = Modifier.size(16.dp),
                            )
                        }
                    }

                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 20.dp),
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        items(featuredStories, key = { it.id }) { story ->
                            FeaturedStoryCard(
                                story = story,
                                onClick = { onReadStory(story) },
                            )
                        }
                    }
                }
            }

            item(key = "flexy_banner") {
                FlexyModePromoBanner(
                    onLearnMore = onOpenFlexyMode,
                    modifier = Modifier.padding(horizontal = 20.dp),
                )
            }

            item(key = "trending") {
                Column(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    SectionHeading(
                        title = stringResource(R.string.home_trending_title),
                    )
                    trendingStories.forEach { story ->
                        StoryRowCard(
                            story = story,
                            rank = story.trendingRank,
                            isBookmarked = story.id in savedStoryIds,
                            onClick = { onReadStory(story) },
                            onToggleBookmark = { onToggleBookmark(story.id) },
                        )
                    }
                }
            }

            item(key = "footer") {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 28.dp, vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    AdinkraGoldDivider()
                    Text(
                        text = stringResource(R.string.home_footer_note),
                        style = MaterialTheme.typography.bodySmall,
                        color = MutedBronzeText,
                        textAlign = TextAlign.Center,
                    )
                }
            }
        }
    }
}

@Composable
private fun ContinueReadingCard(
    story: Story,
    chapterIndex: Int,
    onResume: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val safeChapter = (chapterIndex + 1).coerceIn(1, story.totalChapters.coerceAtLeast(1))
    val fraction = safeChapter.toFloat() / story.totalChapters.coerceAtLeast(1).toFloat()

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("home_continue_reading_card")
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onResume),
        shape = RoundedCornerShape(20.dp),
        color = ObsidianCard,
        border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.45f)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            StoryCoverArt(
                story = story,
                showCompactTitle = true,
                modifier = Modifier
                    .width(56.dp)
                    .aspectRatio(3f / 4f),
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = stringResource(R.string.home_continue_reading).uppercase(),
                    style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.sp),
                    color = GoldPrimary,
                )
                Text(
                    text = story.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = IvoryText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = stringResource(R.string.home_chapter_progress, safeChapter, story.totalChapters),
                    style = MaterialTheme.typography.bodySmall,
                    color = ParchmentText,
                )
                LinearProgressIndicator(
                    progress = { fraction },
                    color = GoldPrimary,
                    trackColor = ObsidianOutline,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(3.dp)
                        .clip(RoundedCornerShape(999.dp)),
                )
            }

            Surface(
                shape = CircleShape,
                color = GoldPrimary,
                modifier = Modifier.size(48.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = stringResource(R.string.home_resume),
                        tint = ObsidianNight,
                        modifier = Modifier.size(24.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun HomeTopHeader(
    isGoldPreviewActive: Boolean,
    onOpenMembership: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            ReadingFlexLogoMark(size = 36.dp)
            Column {
                Text(
                    text = stringResource(R.string.app_name),
                    style = MaterialTheme.typography.titleLarge.copy(
                        color = IvoryText,
                        fontSize = 21.sp,
                        letterSpacing = 0.2.sp,
                    ),
                )
                Text(
                    text = stringResource(R.string.brand_tagline).uppercase(),
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontSize = 8.5.sp,
                        letterSpacing = 1.2.sp,
                    ),
                    color = GoldPrimary,
                )
            }
        }

        Box(
            modifier = Modifier
                .height(48.dp)
                .testTag("header_membership_button")
                .clip(RoundedCornerShape(999.dp))
                .clickable(onClick = onOpenMembership),
            contentAlignment = Alignment.Center,
        ) {
            Surface(
                shape = RoundedCornerShape(999.dp),
                color = if (isGoldPreviewActive) GoldPrimary else GoldContainer,
                border = BorderStroke(1.dp, GoldPrimary.copy(alpha = if (isGoldPreviewActive) 1f else 0.55f)),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.WorkspacePremium,
                        contentDescription = stringResource(R.string.cd_membership_action),
                        tint = if (isGoldPreviewActive) ObsidianNight else GoldBright,
                        modifier = Modifier.size(15.dp),
                    )
                    Text(
                        text = stringResource(
                            if (isGoldPreviewActive) R.string.badge_gold_tier else R.string.badge_active_tier,
                        ),
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isGoldPreviewActive) ObsidianNight else GoldBright,
                    )
                }
            }
        }
    }
}

@Composable
private fun HeroSpotlightBanner(
    story: Story,
    onReadPreview: () -> Unit,
    onExploreLibrary: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val previewPainter = if (LocalInspectionMode.current && story.coverRes != null) {
        painterResource(story.coverRes)
    } else {
        null
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .border(1.dp, GoldDeep.copy(alpha = 0.55f), RoundedCornerShape(24.dp))
            .background(ObsidianDeep),
    ) {
        AsyncImage(
            model = story.coverRes,
            contentDescription = stringResource(R.string.cd_hero_cover),
            placeholder = previewPainter,
            error = previewPainter,
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(16f / 11f),
        )

        Box(
            modifier = Modifier
                .matchParentSize()
                .background(
                    Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to ObsidianNight.copy(alpha = 0.28f),
                            0.38f to ObsidianNight.copy(alpha = 0.50f),
                            0.72f to ObsidianNight.copy(alpha = 0.88f),
                            1.0f to ObsidianNight.copy(alpha = 0.98f),
                        ),
                    ),
                ),
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Surface(
                    shape = RoundedCornerShape(999.dp),
                    color = GoldPrimary.copy(alpha = 0.20f),
                    border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.70f)),
                ) {
                    Text(
                        text = stringResource(R.string.home_featured_label),
                        style = MaterialTheme.typography.labelSmall,
                        color = GoldBright,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Schedule,
                        contentDescription = null,
                        tint = ParchmentText,
                        modifier = Modifier.size(13.dp),
                    )
                    Text(
                        text = "${story.totalChapters} ch \u00b7 ${stringResource(R.string.reader_reading_time, story.readMinutes)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = ParchmentText,
                    )
                }
            }

            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text(
                    text = story.title,
                    style = MaterialTheme.typography.displaySmall.copy(
                        color = IvoryText,
                        fontSize = 27.sp,
                        lineHeight = 32.sp,
                    ),
                )
                Text(
                    text = "${story.author} \u00b7 ${story.category.title}",
                    style = MaterialTheme.typography.labelLarge,
                    color = GoldBright,
                )
            }

            Text(
                text = story.synopsis,
                style = MaterialTheme.typography.bodyMedium,
                color = ParchmentText,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )

            Row(
                modifier = Modifier.padding(top = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Button(
                    onClick = onReadPreview,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GoldPrimary,
                        contentColor = ObsidianNight,
                    ),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("hero_read_preview_button"),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.MenuBook,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = stringResource(R.string.home_read_now),
                        style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                    )
                }

                OutlinedButton(
                    onClick = onExploreLibrary,
                    border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.65f)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = IvoryText),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .height(48.dp)
                        .testTag("hero_explore_library_button"),
                ) {
                    Text(
                        text = stringResource(R.string.home_explore_library),
                        style = MaterialTheme.typography.labelLarge,
                    )
                }
            }
        }
    }
}

@Composable
private fun CategoriesResponsiveGrid(
    categories: List<StoryCategory>,
    onCategoryClick: (StoryCategory) -> Unit,
) {
    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
        val columns = if (maxWidth >= 600.dp) 3 else 2
        val rows = categories.chunked(columns)
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            rows.forEach { rowItems ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    rowItems.forEach { category ->
                        CategoryCard(
                            category = category,
                            storyCount = StoryCatalog.storyCountFor(category),
                            onClick = { onCategoryClick(category) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                    repeat(columns - rowItems.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun FlexyModePromoBanner(
    onLearnMore: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("home_flexy_banner")
            .clip(RoundedCornerShape(22.dp))
            .clickable(onClick = onLearnMore),
        shape = RoundedCornerShape(22.dp),
        color = ObsidianCard,
        border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.45f)),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF2B2110),
                            ObsidianCard,
                            Color(0xFF17130D),
                        ),
                    ),
                )
                .padding(18.dp),
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(GoldPrimary.copy(alpha = 0.16f))
                        .border(1.dp, GoldPrimary.copy(alpha = 0.6f), CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = GoldBright,
                        modifier = Modifier.size(24.dp),
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = stringResource(R.string.home_flexy_banner_eyebrow),
                        style = MaterialTheme.typography.labelSmall,
                        color = GoldPrimary,
                    )
                    Text(
                        text = stringResource(R.string.home_flexy_banner_title),
                        style = MaterialTheme.typography.titleLarge.copy(color = IvoryText),
                    )
                    Text(
                        text = stringResource(R.string.home_flexy_banner_desc),
                        style = MaterialTheme.typography.bodySmall,
                        color = ParchmentText,
                        lineHeight = 16.sp,
                    )
                }

                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = stringResource(R.string.home_flexy_banner_cta),
                    tint = GoldBright,
                    modifier = Modifier.size(20.dp),
                )
            }
        }
    }
}

@Composable
private fun SectionHeading(
    title: String,
    subtitle: String? = null,
) {
    Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            color = IvoryText,
        )
        if (!subtitle.isNullOrBlank()) {
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MutedBronzeText,
            )
        }
    }
}
