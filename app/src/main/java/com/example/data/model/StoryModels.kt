package com.example.data.model

import androidx.annotation.DrawableRes
import androidx.compose.ui.graphics.Color
import com.example.ui.theme.AfrofuturismAccent
import com.example.ui.theme.FolkloreAccent
import com.example.ui.theme.HistoricalAccent
import com.example.ui.theme.MysteryAccent
import com.example.ui.theme.RomanceAccent
import com.example.ui.theme.UrbanAccent

enum class AppDestination(val route: String) {
    HOME("home"),
    LIBRARY("library"),
    FLEXY_MODE("flexy_mode"),
    MEMBERSHIP("membership"),
}

enum class StoryTier {
    FREE,
    PREMIUM,
}

enum class StoryCategory(
    val id: String,
    val title: String,
    val shortTitle: String,
    val tagline: String,
    val accent: Color,
) {
    FOLKLORE(
        id = "folklore",
        title = "Folklore & Myths",
        shortTitle = "Folklore",
        tagline = "Ancestral fables, tricksters & sacred legends",
        accent = FolkloreAccent,
    ),
    HISTORICAL(
        id = "historical",
        title = "Historical Epics",
        shortTitle = "Historical",
        tagline = "Empires, queens & pivotal eras across Africa",
        accent = HistoricalAccent,
    ),
    AFROFUTURISM(
        id = "afrofuturism",
        title = "Afrofuturism",
        shortTitle = "Sci-Fi",
        tagline = "Visionary futures rooted in African heritage",
        accent = AfrofuturismAccent,
    ),
    URBAN(
        id = "urban",
        title = "Urban Contemporary",
        shortTitle = "Urban",
        tagline = "Modern life in Lagos, Nairobi, Accra & Cape Town",
        accent = UrbanAccent,
    ),
    ROMANCE(
        id = "romance",
        title = "Romance & Drama",
        shortTitle = "Romance",
        tagline = "Heartfelt journeys of love, family & duty",
        accent = RomanceAccent,
    ),
    MYSTERY(
        id = "mystery",
        title = "Mystery & Thrillers",
        shortTitle = "Mystery",
        tagline = "Secrets, suspense & intrigue under African skies",
        accent = MysteryAccent,
    ),
}

data class StoryChapter(
    val number: Int,
    val title: String,
    val paragraphs: List<String>,
)

data class Story(
    val id: String,
    val title: String,
    val subtitle: String,
    val author: String,
    val region: String,
    val category: StoryCategory,
    val tier: StoryTier,
    val readMinutes: Int,
    val rating: Float,
    val synopsis: String,
    val chapters: List<StoryChapter>,
    @DrawableRes val coverRes: Int? = null,
    val isFeatured: Boolean = false,
    val trendingRank: Int? = null,
    val coverMotifIndex: Int = 0,
) {
    val totalChapters: Int
        get() = chapters.size
}

data class MembershipPlan(
    val id: String,
    val name: String,
    val price: String,
    val cadence: String,
    val badge: String,
    val isHighlighted: Boolean,
    val description: String,
    val features: List<String>,
)
