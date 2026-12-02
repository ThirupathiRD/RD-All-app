package com.example.ui

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.rounded.Home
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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.R
import com.example.model.AppRoutes
import com.example.model.StudioSection
import com.example.ui.components.filledIcon
import com.example.ui.components.outlinedIcon
import com.example.ui.screens.DeveloperHubScreen
import com.example.ui.screens.GamingHubScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MediaStudioScreen
import com.example.ui.screens.VoiceStudioScreen

private data class NavDestinationItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
    val usesBlueAccent: Boolean,
)

@Composable
fun RdLynxApp(
    viewModel: RdLynxViewModel = viewModel(),
    navController: NavHostController = rememberNavController(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    val homeLabel = stringResource(R.string.nav_home)
    val destinations = listOf(
        NavDestinationItem(
            route = AppRoutes.ROUTE_HOME,
            label = homeLabel,
            selectedIcon = Icons.Rounded.Home,
            unselectedIcon = Icons.Outlined.Home,
            testTag = "nav_home",
            usesBlueAccent = false,
        ),
    ) + StudioSection.entries.map { section ->
        NavDestinationItem(
            route = section.route,
            label = section.shortLabel,
            selectedIcon = section.filledIcon(),
            unselectedIcon = section.outlinedIcon(),
            testTag = section.navTestTag,
            usesBlueAccent = section.usesBlueAccent,
        )
    }

    val navigateToRoute: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    val navigateHome: () -> Unit = {
        val popped = navController.popBackStack(AppRoutes.ROUTE_HOME, inclusive = false)
        if (!popped) {
            navigateToRoute(AppRoutes.ROUTE_HOME)
        }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
    ) {
        val useNavigationRail = maxWidth >= 640.dp

        if (useNavigationRail) {
            Row(modifier = Modifier.fillMaxSize()) {
                NavigationRail(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.windowInsetsPadding(
                        WindowInsets.safeDrawing.only(
                            WindowInsetsSides.Top + WindowInsetsSides.Start + WindowInsetsSides.Bottom,
                        ),
                    ),
                ) {
                    Spacer(modifier = Modifier.weight(1f))
                    destinations.forEach { item ->
                        val selected = currentDestination?.hierarchy?.any { it.route == item.route } == true
                        val accentColor = if (item.usesBlueAccent) {
                            MaterialTheme.colorScheme.secondary
                        } else {
                            MaterialTheme.colorScheme.primary
                        }
                        NavigationRailItem(
                            selected = selected,
                            onClick = { navigateToRoute(item.route) },
                            icon = {
                                Icon(
                                    imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                                    contentDescription = item.label,
                                )
                            },
                            label = {
                                Text(
                                    text = item.label,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            },
                            modifier = Modifier.testTag(item.testTag),
                            colors = NavigationRailItemDefaults.colors(
                                selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                                selectedTextColor = MaterialTheme.colorScheme.onBackground,
                                indicatorColor = accentColor,
                                unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            ),
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = MaterialTheme.colorScheme.background,
                    contentWindowInsets = WindowInsets.safeDrawing.only(
                        WindowInsetsSides.Top + WindowInsetsSides.End + WindowInsetsSides.Bottom,
                    ),
                ) { innerPadding ->
                    RdLynxNavHost(
                        navController = navController,
                        uiState = uiState,
                        viewModel = viewModel,
                        onNavigateToSection = { section -> navigateToRoute(section.route) },
                        onNavigateHome = navigateHome,
                        modifier = Modifier.padding(innerPadding),
                    )
                }
            }
        } else {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets.safeDrawing.only(
                    WindowInsetsSides.Top + WindowInsetsSides.Horizontal,
                ),
                bottomBar = {
                    RdLynxBottomNavigationBar(
                        destinations = destinations,
                        isSelected = { route ->
                            currentDestination?.hierarchy?.any { it.route == route } == true
                        },
                        onSelectRoute = navigateToRoute,
                    )
                },
            ) { innerPadding ->
                RdLynxNavHost(
                    navController = navController,
                    uiState = uiState,
                    viewModel = viewModel,
                    onNavigateToSection = { section -> navigateToRoute(section.route) },
                    onNavigateHome = navigateHome,
                    modifier = Modifier.padding(innerPadding),
                )
            }
        }
    }
}

@Composable
private fun RdLynxBottomNavigationBar(
    destinations: List<NavDestinationItem>,
    isSelected: (String) -> Boolean,
    onSelectRoute: (String) -> Unit,
) {
    androidx.compose.foundation.layout.Column {
        HorizontalDivider(
            thickness = 1.dp,
            color = MaterialTheme.colorScheme.outline,
        )
        NavigationBar(
            containerColor = MaterialTheme.colorScheme.surface,
            contentColor = MaterialTheme.colorScheme.onSurface,
        ) {
            destinations.forEach { item ->
                val selected = isSelected(item.route)
                val accentColor = if (item.usesBlueAccent) {
                    MaterialTheme.colorScheme.secondary
                } else {
                    MaterialTheme.colorScheme.primary
                }
                NavigationBarItem(
                    selected = selected,
                    onClick = { onSelectRoute(item.route) },
                    icon = {
                        Icon(
                            imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                            contentDescription = item.label,
                        )
                    },
                    label = {
                        Text(
                            text = item.label,
                            style = MaterialTheme.typography.labelSmall,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    },
                    modifier = Modifier.testTag(item.testTag),
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.onPrimary,
                        selectedTextColor = MaterialTheme.colorScheme.onBackground,
                        indicatorColor = accentColor,
                        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                        unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    ),
                )
            }
        }
    }
}

@Composable
private fun RdLynxNavHost(
    navController: NavHostController,
    uiState: RdLynxUiState,
    viewModel: RdLynxViewModel,
    onNavigateToSection: (StudioSection) -> Unit,
    onNavigateHome: () -> Unit,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = AppRoutes.ROUTE_HOME,
        modifier = modifier.fillMaxSize(),
        enterTransition = { fadeIn(animationSpec = tween(200)) },
        exitTransition = { fadeOut(animationSpec = tween(160)) },
    ) {
        composable(AppRoutes.ROUTE_HOME) {
            HomeScreen(onOpenSection = onNavigateToSection)
        }
        composable(AppRoutes.ROUTE_VOICE_STUDIO) {
            VoiceStudioScreen(
                uiState = uiState,
                onSelectPreset = viewModel::selectVoicePreset,
                onTogglePreview = viewModel::toggleVoicePreview,
                onBack = onNavigateHome,
            )
        }
        composable(AppRoutes.ROUTE_GAMING_HUB) {
            GamingHubScreen(
                uiState = uiState,
                onSelectMode = viewModel::selectGamingMode,
                onBack = onNavigateHome,
            )
        }
        composable(AppRoutes.ROUTE_MEDIA_STUDIO) {
            MediaStudioScreen(
                uiState = uiState,
                onSelectCategory = viewModel::selectMediaCategory,
                onBack = onNavigateHome,
            )
        }
        composable(AppRoutes.ROUTE_DEVELOPER_HUB) {
            DeveloperHubScreen(
                uiState = uiState,
                onSelectSnippet = viewModel::selectDevSnippet,
                onBack = onNavigateHome,
            )
        }
    }
}
