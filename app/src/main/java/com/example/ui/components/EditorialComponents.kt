package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.LocationCity
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.Story
import com.example.data.model.StoryCategory
import com.example.data.model.StoryTier
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldDeep
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.IvoryText
import com.example.ui.theme.MutedBronzeText
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.ObsidianDeep
import com.example.ui.theme.ObsidianNight
import com.example.ui.theme.ObsidianOutline
import com.example.ui.theme.ParchmentText

fun StoryCategory.iconVector(): ImageVector = when (this) {
    StoryCategory.FOLKLORE -> Icons.Outlined.MenuBook
    StoryCategory.HISTORICAL -> Icons.Rounded.AccountBalance
    StoryCategory.AFROFUTURISM -> Icons.Outlined.AutoAwesome
    StoryCategory.URBAN -> Icons.Outlined.LocationCity
    StoryCategory.ROMANCE -> Icons.Rounded.Favorite
    StoryCategory.MYSTERY -> Icons.Outlined.Psychology
}

/**
 * Custom geometric brand mark echoing the gold open-book-and-rising-sun launcher icon.
 */
@Composable
fun ReadingFlexLogoMark(
    modifier: Modifier = Modifier,
    size: Dp = 32.dp,
) {
    val goldMain = MaterialTheme.colorScheme.primary
    val goldLight = MaterialTheme.colorScheme.tertiary
    Canvas(modifier = modifier.size(size)) {
        val w = this.size.width
        val h = this.size.height
        val stroke = w * 0.065f
        val cx = w / 2f
        val sunCenterY = h * 0.44f
        val sunRadius = w * 0.14f

        // Rising sun semicircle
        drawArc(
            brush = Brush.verticalGradient(listOf(goldLight, goldMain)),
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = true,
            topLeft = Offset(cx - sunRadius, sunCenterY - sunRadius),
            size = androidx.compose.ui.geometry.Size(sunRadius * 2f, sunRadius * 2f),
        )

        // Minimal rays
        val rayOffsets = listOf(-60f, -30f, 0f, 30f, 60f)
        rayOffsets.forEach { deg ->
            val rad = Math.toRadians((deg - 90f).toDouble())
            val startR = sunRadius * 1.45f
            val endR = sunRadius * 2.15f
            drawLine(
                color = goldLight.copy(alpha = 0.9f),
                start = Offset(
                    cx + (kotlin.math.cos(rad) * startR).toFloat(),
                    sunCenterY + (kotlin.math.sin(rad) * startR).toFloat(),
                ),
                end = Offset(
                    cx + (kotlin.math.cos(rad) * endR).toFloat(),
                    sunCenterY + (kotlin.math.sin(rad) * endR).toFloat(),
                ),
                strokeWidth = stroke * 0.85f,
                cap = StrokeCap.Round,
            )
        }

        // Open book pages
        val leftPage = Path().apply {
            moveTo(cx, h * 0.80f)
            lineTo(w * 0.16f, h * 0.66f)
            lineTo(w * 0.16f, h * 0.42f)
            lineTo(cx - w * 0.05f, h * 0.56f)
            lineTo(cx, h * 0.80f)
            close()
        }
        val rightPage = Path().apply {
            moveTo(cx, h * 0.80f)
            lineTo(w * 0.84f, h * 0.66f)
            lineTo(w * 0.84f, h * 0.42f)
            lineTo(cx + w * 0.05f, h * 0.56f)
            lineTo(cx, h * 0.80f)
            close()
        }
        drawPath(
            path = leftPage,
            color = goldMain,
            style = Stroke(width = stroke, cap = StrokeCap.Round),
        )
        drawPath(
            path = rightPage,
            color = goldMain,
            style = Stroke(width = stroke, cap = StrokeCap.Round),
        )
        // Lower keel line
        val keel = Path().apply {
            moveTo(w * 0.12f, h * 0.72f)
            lineTo(cx, h * 0.88f)
            lineTo(w * 0.88f, h * 0.72f)
        }
        drawPath(
            path = keel,
            color = goldLight.copy(alpha = 0.85f),
            style = Stroke(width = stroke * 0.9f, cap = StrokeCap.Round),
        )
    }
}

/**
 * Refined West African brasswork-inspired horizontal divider featuring a centered gold diamond.
 */
@Composable
fun AdinkraGoldDivider(
    modifier: Modifier = Modifier,
    color: Color = GoldPrimary.copy(alpha = 0.45f),
) {
    Canvas(
        modifier = modifier
            .fillMaxWidth()
            .height(14.dp),
    ) {
        val cy = size.height / 2f
        val cx = size.width / 2f
        val diamond = 5.dp.toPx()

        drawLine(
            brush = Brush.horizontalGradient(
                listOf(Color.Transparent, color),
                startX = 0f,
                endX = cx - diamond * 2.2f,
            ),
            start = Offset(0f, cy),
            end = Offset(cx - diamond * 2.2f, cy),
            strokeWidth = 1.dp.toPx(),
        )
        drawLine(
            brush = Brush.horizontalGradient(
                listOf(color, Color.Transparent),
                startX = cx + diamond * 2.2f,
                endX = size.width,
            ),
            start = Offset(cx + diamond * 2.2f, cy),
            end = Offset(size.width, cy),
            strokeWidth = 1.dp.toPx(),
        )

        val centerPath = Path().apply {
            moveTo(cx, cy - diamond)
            lineTo(cx + diamond, cy)
            lineTo(cx, cy + diamond)
            lineTo(cx - diamond, cy)
            close()
        }
        drawPath(centerPath, color = color, style = Stroke(width = 1.2.dp.toPx()))
        drawCircle(color = GoldBright.copy(alpha = 0.85f), radius = 1.8.dp.toPx(), center = Offset(cx, cy))
        drawCircle(color = color, radius = 1.4.dp.toPx(), center = Offset(cx - diamond * 2.1f, cy))
        drawCircle(color = color, radius = 1.4.dp.toPx(), center = Offset(cx + diamond * 2.1f, cy))
    }
}

@Composable
fun TierBadge(
    tier: StoryTier,
    modifier: Modifier = Modifier,
) {
    val isPremium = tier == StoryTier.PREMIUM
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(999.dp),
        color = if (isPremium) {
            GoldPrimary.copy(alpha = 0.92f)
        } else {
            ObsidianNight.copy(alpha = 0.80f)
        },
        border = if (isPremium) null else BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.50f)),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            if (isPremium) {
                Icon(
                    imageVector = Icons.Rounded.WorkspacePremium,
                    contentDescription = null,
                    tint = ObsidianNight,
                    modifier = Modifier.size(11.dp),
                )
            }
            Text(
                text = stringResource(if (isPremium) R.string.badge_premium else R.string.badge_free).uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = if (isPremium) ObsidianNight else GoldBright,
            )
        }
    }
}

/**
 * Displays generated raster cover artwork via Coil AsyncImage when available,
 * or renders a foil-stamped geometric African editorial book jacket for catalog stories.
 */
@Composable
fun StoryCoverArt(
    story: Story,
    modifier: Modifier = Modifier,
    showCompactTitle: Boolean = false,
) {
    val coverRes = story.coverRes
    if (coverRes != null) {
        val previewPainter = if (LocalInspectionMode.current) {
            painterResource(coverRes)
        } else {
            null
        }
        AsyncImage(
            model = coverRes,
            contentDescription = stringResource(R.string.cd_story_cover, story.title),
            placeholder = previewPainter,
            error = previewPainter,
            contentScale = ContentScale.Crop,
            modifier = modifier
                .clip(RoundedCornerShape(14.dp))
                .background(ObsidianDeep),
        )
    } else {
        EditorialGeometricCover(
            story = story,
            modifier = modifier,
            compact = showCompactTitle,
        )
    }
}

@Composable
private fun EditorialGeometricCover(
    story: Story,
    modifier: Modifier = Modifier,
    compact: Boolean,
) {
    val accent = story.category.accent
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        accent.copy(alpha = 0.24f),
                        Color(0xFF17130E),
                        ObsidianNight,
                    ),
                ),
            )
            .border(
                width = 1.dp,
                color = accent.copy(alpha = 0.35f),
                shape = RoundedCornerShape(14.dp),
            ),
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val w = size.width
            val h = size.height
            val cx = w / 2f
            val cy = h * 0.44f
            val strokeColor = accent.copy(alpha = 0.35f)
            when (story.coverMotifIndex % 3) {
                0 -> {
                    // Concentric sun arches inspired by bronze neck rings
                    for (i in 1..4) {
                        val r = w * (0.18f + i * 0.11f)
                        drawCircle(
                            color = strokeColor.copy(alpha = 0.42f - i * 0.06f),
                            radius = r,
                            center = Offset(cx, cy),
                            style = Stroke(width = 1.3.dp.toPx()),
                        )
                    }
                    drawCircle(
                        color = accent.copy(alpha = 0.55f),
                        radius = w * 0.08f,
                        center = Offset(cx, cy),
                    )
                }
                1 -> {
                    // Stacked chevron loom lines
                    for (row in 0..4) {
                        val y = h * (0.18f + row * 0.14f)
                        val path = Path().apply {
                            moveTo(0f, y + h * 0.06f)
                            lineTo(w * 0.25f, y)
                            lineTo(w * 0.5f, y + h * 0.06f)
                            lineTo(w * 0.75f, y)
                            lineTo(w, y + h * 0.06f)
                        }
                        drawPath(
                            path = path,
                            color = strokeColor.copy(alpha = 0.45f - row * 0.05f),
                            style = Stroke(width = 1.4.dp.toPx()),
                        )
                    }
                }
                else -> {
                    // Diamond frame echoing carved mudcloth motifs
                    val inset = w * 0.18f
                    val frame = Path().apply {
                        moveTo(cx, inset)
                        lineTo(w - inset, h * 0.46f)
                        lineTo(cx, h - inset * 1.4f)
                        lineTo(inset, h * 0.46f)
                        close()
                    }
                    drawPath(frame, color = strokeColor, style = Stroke(width = 1.5.dp.toPx()))
                    val inner = Path().apply {
                        moveTo(cx, inset * 1.6f)
                        lineTo(w - inset * 1.4f, h * 0.46f)
                        lineTo(cx, h - inset * 2.0f)
                        lineTo(inset * 1.4f, h * 0.46f)
                        close()
                    }
                    drawPath(inner, color = accent.copy(alpha = 0.28f), style = Stroke(width = 1.dp.toPx()))
                }
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(if (compact) 8.dp else 14.dp),
            verticalArrangement = Arrangement.SpaceBetween,
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = story.category.shortTitle.uppercase(),
                style = MaterialTheme.typography.labelSmall.copy(
                    fontSize = if (compact) 7.sp else 9.sp,
                    letterSpacing = if (compact) 0.5.sp else 1.2.sp,
                ),
                color = accent,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )

            Text(
                text = story.title,
                style = if (compact) {
                    MaterialTheme.typography.labelMedium.copy(
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp,
                        lineHeight = 12.sp,
                    )
                } else {
                    MaterialTheme.typography.titleLarge.copy(
                        fontSize = 17.sp,
                        lineHeight = 21.sp,
                    )
                },
                color = IvoryText,
                textAlign = TextAlign.Center,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis,
            )

            if (!compact) {
                Text(
                    text = story.author.uppercase(),
                    style = MaterialTheme.typography.labelSmall.copy(fontSize = 8.sp, letterSpacing = 1.sp),
                    color = ParchmentText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            } else {
                Spacer(modifier = Modifier.height(2.dp))
            }
        }
    }
}

@Composable
fun CategoryCard(
    category: StoryCategory,
    storyCount: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("category_card_${category.id}")
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = ObsidianCard,
        border = BorderStroke(1.dp, ObsidianOutline),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            category.accent.copy(alpha = 0.12f),
                            Color.Transparent,
                        ),
                    ),
                )
                .padding(14.dp),
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(category.accent.copy(alpha = 0.16f))
                            .border(1.dp, category.accent.copy(alpha = 0.45f), CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(
                            imageVector = category.iconVector(),
                            contentDescription = null,
                            tint = category.accent,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(999.dp),
                        color = ObsidianDeep.copy(alpha = 0.8f),
                    ) {
                        Text(
                            text = if (storyCount == 1) "1 story" else "$storyCount stories",
                            style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 0.3.sp),
                            color = ParchmentText,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                        )
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = category.title,
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = IvoryText,
                            fontWeight = FontWeight.SemiBold,
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = category.tagline,
                        style = MaterialTheme.typography.bodySmall,
                        color = MutedBronzeText,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                        lineHeight = 15.sp,
                    )
                }
            }
        }
    }
}

@Composable
fun FeaturedStoryCard(
    story: Story,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .width(164.dp)
            .testTag("featured_story_${story.id}")
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(3f / 4f),
        ) {
            StoryCoverArt(
                story = story,
                modifier = Modifier
                    .fillMaxSize()
                    .border(1.dp, GoldDeep.copy(alpha = 0.45f), RoundedCornerShape(14.dp)),
            )
            TierBadge(
                tier = story.tier,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp),
            )
        }

        Column(
            modifier = Modifier.padding(horizontal = 2.dp),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = story.category.shortTitle.uppercase(),
                style = MaterialTheme.typography.labelSmall,
                color = story.category.accent,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = story.title,
                style = MaterialTheme.typography.titleSmall.copy(
                    color = IvoryText,
                    fontSize = 14.sp,
                ),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = "${story.author} \u00b7 ${story.region}",
                style = MaterialTheme.typography.bodySmall,
                color = MutedBronzeText,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun StoryRowCard(
    story: Story,
    isBookmarked: Boolean,
    onClick: () -> Unit,
    onToggleBookmark: () -> Unit,
    modifier: Modifier = Modifier,
    rank: Int? = null,
) {
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .testTag("story_row_${story.id}")
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(18.dp),
        color = ObsidianCard,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            if (rank != null) {
                Text(
                    text = String.format("%02d", rank),
                    style = MaterialTheme.typography.headlineSmall.copy(color = GoldPrimary.copy(alpha = 0.85f)),
                    modifier = Modifier.width(28.dp),
                    textAlign = TextAlign.Center,
                )
            }

            StoryCoverArt(
                story = story,
                showCompactTitle = true,
                modifier = Modifier
                    .width(68.dp)
                    .aspectRatio(3f / 4f),
            )

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(
                        text = story.category.shortTitle.uppercase(),
                        style = MaterialTheme.typography.labelSmall,
                        color = story.category.accent,
                        maxLines = 1,
                    )
                    Text(
                        text = "\u2022",
                        style = MaterialTheme.typography.labelSmall,
                        color = MutedBronzeText,
                    )
                    TierBadge(tier = story.tier)
                }

                Text(
                    text = story.title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = IvoryText,
                        fontWeight = FontWeight.SemiBold,
                    ),
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )

                Text(
                    text = story.author,
                    style = MaterialTheme.typography.bodySmall,
                    color = ParchmentText,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = null,
                            tint = GoldBright,
                            modifier = Modifier.size(13.dp),
                        )
                        Text(
                            text = "${story.rating}",
                            style = MaterialTheme.typography.labelSmall,
                            color = ParchmentText,
                        )
                    }
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Schedule,
                            contentDescription = null,
                            tint = MutedBronzeText,
                            modifier = Modifier.size(13.dp),
                        )
                        Text(
                            text = stringResource(R.string.reader_reading_time, story.readMinutes),
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedBronzeText,
                        )
                    }
                }
            }

            IconButton(
                onClick = onToggleBookmark,
                modifier = Modifier.testTag("bookmark_button_${story.id}"),
            ) {
                Icon(
                    imageVector = if (isBookmarked) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                    contentDescription = stringResource(
                        if (isBookmarked) R.string.reader_saved else R.string.reader_save,
                    ),
                    tint = if (isBookmarked) GoldBright else ParchmentText,
                    modifier = Modifier.size(22.dp),
                )
            }
        }
    }
}
