package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.Story
import com.example.data.model.StoryCategory
import com.example.ui.components.StoryRowCard
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.IvoryText
import com.example.ui.theme.MutedBronzeText
import com.example.ui.theme.ObsidianCard
import com.example.ui.theme.ObsidianNight
import com.example.ui.theme.ObsidianOutline
import com.example.ui.theme.ParchmentText

@Composable
fun LibraryScreen(
    stories: List<Story>,
    selectedCategory: StoryCategory?,
    savedOnlyFilter: Boolean,
    searchQuery: String,
    savedStoryIds: Set<String>,
    onSelectCategory: (StoryCategory?) -> Unit,
    onToggleSavedFilter: () -> Unit,
    onSearchQueryChange: (String) -> Unit,
    onReadStory: (Story) -> Unit,
    onToggleBookmark: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianNight),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 920.dp)
                .align(Alignment.TopCenter),
        ) {
            Column(
                modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = stringResource(R.string.library_title),
                        style = MaterialTheme.typography.headlineLarge,
                        color = IvoryText,
                    )
                    Text(
                        text = stringResource(R.string.library_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MutedBronzeText,
                    )
                }

                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = onSearchQueryChange,
                    placeholder = {
                        Text(
                            text = stringResource(R.string.library_search_hint),
                            color = MutedBronzeText,
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Search,
                            contentDescription = stringResource(R.string.cd_search_icon),
                            tint = GoldPrimary,
                        )
                    },
                    trailingIcon = if (searchQuery.isNotEmpty()) {
                        {
                            IconButton(
                                onClick = { onSearchQueryChange("") },
                                modifier = Modifier.testTag("library_clear_search"),
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.Close,
                                    contentDescription = stringResource(R.string.clear_search),
                                    tint = ParchmentText,
                                )
                            }
                        }
                    } else {
                        null
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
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
                        .fillMaxWidth()
                        .testTag("library_search_input"),
                )
            }

            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.padding(bottom = 12.dp),
            ) {
                item(key = "filter_all") {
                    val isAllSelected = selectedCategory == null && !savedOnlyFilter
                    FilterChip(
                        selected = isAllSelected,
                        onClick = { onSelectCategory(null) },
                        label = {
                            Text(
                                text = stringResource(R.string.library_filter_all),
                                style = MaterialTheme.typography.labelLarge,
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = GoldContainer,
                            selectedLabelColor = GoldBright,
                            containerColor = ObsidianCard,
                            labelColor = ParchmentText,
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = isAllSelected,
                            borderColor = ObsidianOutline,
                            selectedBorderColor = GoldPrimary,
                        ),
                        modifier = Modifier.testTag("filter_chip_all"),
                    )
                }

                item(key = "filter_saved") {
                    FilterChip(
                        selected = savedOnlyFilter,
                        onClick = onToggleSavedFilter,
                        leadingIcon = {
                            Icon(
                                imageVector = if (savedOnlyFilter) Icons.Rounded.Bookmark else Icons.Outlined.BookmarkBorder,
                                contentDescription = null,
                                tint = if (savedOnlyFilter) GoldBright else ParchmentText,
                                modifier = Modifier.size(16.dp),
                            )
                        },
                        label = {
                            Text(
                                text = stringResource(R.string.library_filter_saved, savedStoryIds.size),
                                style = MaterialTheme.typography.labelLarge,
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = GoldContainer,
                            selectedLabelColor = GoldBright,
                            containerColor = ObsidianCard,
                            labelColor = ParchmentText,
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = savedOnlyFilter,
                            borderColor = ObsidianOutline,
                            selectedBorderColor = GoldPrimary,
                        ),
                        modifier = Modifier.testTag("filter_chip_saved"),
                    )
                }

                items(StoryCategory.entries, key = { it.id }) { category ->
                    val isSelected = selectedCategory == category && !savedOnlyFilter
                    FilterChip(
                        selected = isSelected,
                        onClick = { onSelectCategory(category) },
                        label = {
                            Text(
                                text = category.shortTitle,
                                style = MaterialTheme.typography.labelLarge,
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = GoldContainer,
                            selectedLabelColor = GoldBright,
                            containerColor = ObsidianCard,
                            labelColor = ParchmentText,
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = isSelected,
                            borderColor = ObsidianOutline,
                            selectedBorderColor = category.accent,
                        ),
                        modifier = Modifier.testTag("filter_chip_${category.id}"),
                    )
                }
            }

            if (stories.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Icon(
                            imageVector = if (savedOnlyFilter) Icons.Outlined.BookmarkBorder else Icons.Outlined.MenuBook,
                            contentDescription = null,
                            tint = GoldPrimary.copy(alpha = 0.65f),
                            modifier = Modifier.size(48.dp),
                        )
                        Text(
                            text = stringResource(
                                if (savedOnlyFilter) R.string.library_saved_empty_title else R.string.library_empty_title,
                            ),
                            style = MaterialTheme.typography.headlineSmall,
                            color = IvoryText,
                        )
                        Text(
                            text = stringResource(
                                if (savedOnlyFilter) R.string.library_saved_empty_desc else R.string.library_empty_desc,
                            ),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MutedBronzeText,
                            textAlign = TextAlign.Center,
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(start = 20.dp, end = 20.dp, bottom = 28.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    items(stories, key = { it.id }) { story ->
                        StoryRowCard(
                            story = story,
                            isBookmarked = story.id in savedStoryIds,
                            onClick = { onReadStory(story) },
                            onToggleBookmark = { onToggleBookmark(story.id) },
                        )
                    }
                    item(key = "library_bottom_space") {
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                }
            }
        }
    }
}
