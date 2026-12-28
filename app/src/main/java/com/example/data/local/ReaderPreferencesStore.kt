package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

private val Context.readingFlexDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "reading_flex_prefs",
)

enum class ReaderSurfaceMode(val label: String) {
    OBSIDIAN("Obsidian"),
    SEPIA("Sepia"),
    IVORY("Ivory"),
}

data class ReaderPreferences(
    val savedStoryIds: Set<String> = emptySet(),
    val chapterProgress: Map<String, Int> = emptyMap(),
    val lastReadStoryId: String? = null,
    val fontSizeSp: Int = 18,
    val useSerifFont: Boolean = true,
    val surfaceMode: ReaderSurfaceMode = ReaderSurfaceMode.OBSIDIAN,
    val activePlanId: String = "free",
)

class ReaderPreferencesStore(
    private val context: Context,
) {
    private object Keys {
        val SAVED_IDS = stringSetPreferencesKey("saved_story_ids")
        val CHAPTER_PROGRESS = stringPreferencesKey("chapter_progress_map")
        val LAST_READ_STORY_ID = stringPreferencesKey("last_read_story_id")
        val FONT_SIZE_SP = intPreferencesKey("reader_font_size_sp")
        val USE_SERIF = booleanPreferencesKey("reader_use_serif")
        val SURFACE_MODE = stringPreferencesKey("reader_surface_mode")
        val ACTIVE_PLAN_ID = stringPreferencesKey("active_plan_id")
    }

    val preferencesFlow: Flow<ReaderPreferences> = context.readingFlexDataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(androidx.datastore.preferences.core.emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { prefs ->
            val rawMode = prefs[Keys.SURFACE_MODE]
            val surfaceMode = ReaderSurfaceMode.entries.firstOrNull { it.name == rawMode }
                ?: ReaderSurfaceMode.OBSIDIAN

            ReaderPreferences(
                savedStoryIds = prefs[Keys.SAVED_IDS] ?: emptySet(),
                chapterProgress = decodeProgressMap(prefs[Keys.CHAPTER_PROGRESS].orEmpty()),
                lastReadStoryId = prefs[Keys.LAST_READ_STORY_ID]?.takeIf { it.isNotBlank() },
                fontSizeSp = (prefs[Keys.FONT_SIZE_SP] ?: 18).coerceIn(14, 24),
                useSerifFont = prefs[Keys.USE_SERIF] ?: true,
                surfaceMode = surfaceMode,
                activePlanId = prefs[Keys.ACTIVE_PLAN_ID] ?: "free",
            )
        }

    suspend fun toggleBookmark(storyId: String) {
        context.readingFlexDataStore.edit { prefs ->
            val current = prefs[Keys.SAVED_IDS] ?: emptySet()
            prefs[Keys.SAVED_IDS] = if (storyId in current) current - storyId else current + storyId
        }
    }

    suspend fun saveChapterProgress(storyId: String, chapterIndex: Int) {
        context.readingFlexDataStore.edit { prefs ->
            val currentMap = decodeProgressMap(prefs[Keys.CHAPTER_PROGRESS].orEmpty()).toMutableMap()
            currentMap[storyId] = chapterIndex.coerceAtLeast(0)
            prefs[Keys.CHAPTER_PROGRESS] = encodeProgressMap(currentMap)
            prefs[Keys.LAST_READ_STORY_ID] = storyId
        }
    }

    suspend fun setFontSize(sizeSp: Int) {
        context.readingFlexDataStore.edit { prefs ->
            prefs[Keys.FONT_SIZE_SP] = sizeSp.coerceIn(14, 24)
        }
    }

    suspend fun setUseSerif(useSerif: Boolean) {
        context.readingFlexDataStore.edit { prefs ->
            prefs[Keys.USE_SERIF] = useSerif
        }
    }

    suspend fun setSurfaceMode(mode: ReaderSurfaceMode) {
        context.readingFlexDataStore.edit { prefs ->
            prefs[Keys.SURFACE_MODE] = mode.name
        }
    }

    suspend fun setActivePlanId(planId: String) {
        context.readingFlexDataStore.edit { prefs ->
            prefs[Keys.ACTIVE_PLAN_ID] = planId
        }
    }

    private fun encodeProgressMap(map: Map<String, Int>): String =
        map.entries.joinToString(separator = ";") { (k, v) -> "$k:$v" }

    private fun decodeProgressMap(raw: String): Map<String, Int> {
        if (raw.isBlank()) return emptyMap()
        return buildMap {
            raw.split(";").forEach { entry ->
                val parts = entry.split(":")
                if (parts.size == 2) {
                    val key = parts[0]
                    val idx = parts[1].toIntOrNull()
                    if (key.isNotBlank() && idx != null && idx >= 0) {
                        put(key, idx)
                    }
                }
            }
        }
    }
}
