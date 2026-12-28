package com.example.ui

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.WorkspacePremium
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.WorkspacePremium
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.R
import com.example.data.model.AppDestination
import com.example.ui.components.ReadingFlexLogoMark
import com.example.ui.screens.FlexyModeScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LibraryScreen
import com.example.ui.screens.MembershipScreen
import com.example.ui.screens.ReaderPreviewScreen
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.MutedBronzeText
import com.example.ui.theme.ObsidianDeep
import com.example.ui.theme.ObsidianNight
import com.example.ui.theme.ObsidianOutlineSubtle
import com.example.ui.theme.ParchmentText
import com.example.ui.viewmodel.ReadingFlexUiState
import com.example.ui.viewmodel.ReadingFlexViewModel

private data class NavTab(
    val destination: AppDestination,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
)

private val navTabs = listOf(
    NavTab(
        destination = AppDestination.HOME,
        labelRes = R.string.nav_home,
        selectedIcon = Icons.Rounded.Home,
        unselectedIcon = Icons.Outlined.Home,
    ),
    NavTab(
        destination = AppDestination.LIBRARY,
        labelRes = R.string.nav_library,
        selectedIcon = Icons.Rounded.MenuBook,
        unselectedIcon = Icons.Outlined.MenuBook,
    ),
    NavTab(
        destination = AppDestination.FLEXY_MODE,
        labelRes = R.string.nav_flexy,
        selectedIcon = Icons.Rounded.AutoAwesome,
        unselectedIcon = Icons.Outlined.AutoAwesome,
    ),
    NavTab(
        destination = AppDestination.MEMBERSHIP,
        labelRes = R.string.nav_membership,
        selectedIcon = Icons.Rounded.WorkspacePremium,
        unselectedIcon = Icons.Outlined.WorkspacePremium,
    ),
)

@Composable
fun ReadingFlexApp(
    viewModel: ReadingFlexViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    val readerStory = uiState.activeReaderStory
    if (readerStory != null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(ObsidianNight)
                .windowInsetsPadding(WindowInsets.safeDrawing),
        ) {
            ReaderPreviewScreen(
                story = readerStory,
                chapterIndex = uiState.activeChapterIndex,
                fontSizeSp = uiState.readerFontSizeSp,
                useSerifFont = uiState.readerUseSerif,
                surfaceMode = uiState.readerSurfaceMode,
                isBookmarked = readerStory.id in uiState.savedStoryIds,
                onBack = viewModel::closeStoryReader,
                onSelectChapter = viewModel::selectChapter,
                onIncreaseFontSize = viewModel::increaseReaderFontSize,
                onDecreaseFontSize = viewModel::decreaseReaderFontSize,
                onToggleFontFamily = viewModel::toggleReaderFontFamily,
                onSelectSurfaceMode = viewModel::setReaderSurfaceMode,
                onToggleBookmark = { viewModel.toggleBookmark(readerStory.id) },
                onAskFlexyAboutStory = { viewModel.askFlexyAboutStory(readerStory) },
            )
        }
        return
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(ObsidianNight),
    ) {
        val useRail = maxWidth >= 600.dp

        if (useRail) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.safeDrawing),
            ) {
                NavigationRail(
                    containerColor = ObsidianDeep,
                    header = {
                        ReadingFlexLogoMark(
                            size = 32.dp,
                            modifier = Modifier.padding(top = 12.dp, bottom = 16.dp),
                        )
                    },
                    modifier = Modifier.fillMaxHeight(),
                ) {
                    navTabs.forEach { tab ->
                        val selected = uiState.activeDestination == tab.destination
                        NavigationRailItem(
                            selected = selected,
                            onClick = { viewModel.navigateTo(tab.destination) },
                            icon = {
                                Icon(
                                    imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                    contentDescription = stringResource(tab.labelRes),
                                )
                            },
                            label = {
                                Text(
                                    text = stringResource(tab.labelRes),
                                    style = MaterialTheme.typography.labelSmall,
                                )
                            },
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = GoldBright,
                                selectedTextColor = GoldBright,
                                indicatorColor = GoldContainer,
                                unselectedIconColor = MutedBronzeText,
                                unselectedTextColor = ParchmentText,
                            ),
                            modifier = Modifier.testTag("nav_rail_${tab.destination.route}"),
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                }

                VerticalDivider(color = ObsidianOutlineSubtle)

                Box(modifier = Modifier.weight(1f)) {
                    DestinationContent(uiState = uiState, viewModel = viewModel)
                }
            }
        } else {
            Scaffold(
                containerColor = ObsidianNight,
                contentWindowInsets = WindowInsets.safeDrawing,
                bottomBar = {
                    Column(modifier = Modifier.background(ObsidianDeep)) {
                        HorizontalDivider(color = ObsidianOutlineSubtle)
                        NavigationBar(
                            containerColor = ObsidianDeep,
                            windowInsets = WindowInsets.navigationBars,
                        ) {
                            navTabs.forEach { tab ->
                                val selected = uiState.activeDestination == tab.destination
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { viewModel.navigateTo(tab.destination) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = stringResource(tab.labelRes),
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(tab.labelRes),
                                            style = MaterialTheme.typography.labelSmall,
                                            maxLines = 1,
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = GoldBright,
                                        selectedTextColor = GoldBright,
                                        indicatorColor = GoldContainer,
                                        unselectedIconColor = MutedBronzeText,
                                        unselectedTextColor = ParchmentText,
                                    ),
                                    modifier = Modifier.testTag("nav_bar_${tab.destination.route}"),
                                )
                            }
                        }
                    }
                },
            ) { innerPadding ->
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                ) {
                    DestinationContent(uiState = uiState, viewModel = viewModel)
                }
            }
        }
    }
}

@Composable
private fun DestinationContent(
    uiState: ReadingFlexUiState,
    viewModel: ReadingFlexViewModel,
) {
    AnimatedContent(
        targetState = uiState.activeDestination,
        transitionSpec = { fadeIn() togetherWith fadeOut() },
        label = "destination_transition",
    ) { destination ->
        when (destination) {
            AppDestination.HOME -> HomeScreen(
                savedStoryIds = uiState.savedStoryIds,
                lastReadStory = uiState.lastReadStory,
                lastReadChapterIndex = uiState.lastReadStoryId?.let { uiState.chapterProgress[it] } ?: 0,
                isGoldPreviewActive = uiState.isGoldPreviewActive,
                onReadStory = { story -> viewModel.openStory(story) },
                onToggleBookmark = viewModel::toggleBookmark,
                onCategoryClick = viewModel::openCategoryInLibrary,
                onOpenLibrary = { viewModel.navigateTo(AppDestination.LIBRARY) },
                onOpenFlexyMode = { viewModel.navigateTo(AppDestination.FLEXY_MODE) },
                onOpenMembership = { viewModel.navigateTo(AppDestination.MEMBERSHIP) },
            )
            AppDestination.LIBRARY -> LibraryScreen(
                stories = uiState.filteredLibraryStories,
                selectedCategory = uiState.selectedCategory,
                savedOnlyFilter = uiState.savedOnlyFilter,
                searchQuery = uiState.searchQuery,
                savedStoryIds = uiState.savedStoryIds,
                onSelectCategory = viewModel::selectCategoryFilter,
                onToggleSavedFilter = viewModel::toggleSavedFilter,
                onSearchQueryChange = viewModel::updateSearchQuery,
                onReadStory = { story -> viewModel.openStory(story) },
                onToggleBookmark = viewModel::toggleBookmark,
            )
            AppDestination.FLEXY_MODE -> FlexyModeScreen(
                messages = uiState.flexyMessages,
                contextStory = uiState.flexyContextStory,
                isGenerating = uiState.flexyIsGenerating,
                errorMessage = uiState.flexyError,
                onSendMessage = { prompt -> viewModel.sendFlexyMessage(prompt) },
                onRetry = viewModel::retryLastFlexyMessage,
                onClearConversation = viewModel::clearFlexyConversation,
                onClearContextStory = viewModel::clearFlexyStoryContext,
            )
            AppDestination.MEMBERSHIP -> MembershipScreen(
                activePlanId = uiState.activePlanId,
                onSelectPlanPreview = viewModel::setActivePlanPreview,
            )
        }
    }
}
