package com.example.routinely.navigation

import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.routinely.R
import com.example.routinely.ui.components.AppBottomBar
import com.example.routinely.ui.components.BottomBarItem
import com.example.routinely.ui.screens.AddEditHabitRoute
import com.example.routinely.ui.screens.HabitDetailsRoute
import com.example.routinely.ui.screens.HabitsRoute
import com.example.routinely.ui.screens.StatsRoute
import com.example.routinely.ui.screens.TodayRoute
import com.example.routinely.viewmodel.HabitViewModel

/**
 * App root: bottom bar for the three main tabs and the navigation graph of the five screens.
 *
 * @author Heba Hijazi
 */
private val bottomBarItems = listOf(
    BottomBarItem("Today", R.drawable.ic_today),
    BottomBarItem("Habits", R.drawable.ic_habits),
    BottomBarItem("Stats", R.drawable.ic_stats)
)

@Composable
fun RoutinelyApp(viewModel: HabitViewModel = viewModel()) {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val destination = backStackEntry?.destination

    val selectedTab = when {
        destination?.hasRoute<TodayDestination>() == true -> 0
        destination?.hasRoute<HabitsDestination>() == true -> 1
        destination?.hasRoute<StatsDestination>() == true -> 2
        else -> null
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (selectedTab != null) {
                AppBottomBar(
                    items = bottomBarItems,
                    selectedIndex = selectedTab,
                    onItemSelected = { navController.navigateToTab(it) },
                    modifier = Modifier.navigationBarsPadding()
                )
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = TodayDestination,
            modifier = Modifier.padding(padding)
        ) {
            composable<TodayDestination> {
                TodayRoute(
                    viewModel = viewModel,
                    onAddHabit = { navController.navigate(AddEditDestination()) }
                )
            }
            composable<HabitsDestination> {
                HabitsRoute(
                    viewModel = viewModel,
                    onHabitClick = { navController.navigate(DetailsDestination(it)) },
                    onAddHabit = { navController.navigate(AddEditDestination()) }
                )
            }
            composable<StatsDestination> {
                StatsRoute(viewModel = viewModel)
            }
            composable<AddEditDestination> { entry ->
                AddEditHabitRoute(
                    viewModel = viewModel,
                    habitId = entry.toRoute<AddEditDestination>().habitId,
                    onBack = { navController.popBackStack() }
                )
            }
            composable<DetailsDestination> { entry ->
                HabitDetailsRoute(
                    viewModel = viewModel,
                    habitId = entry.toRoute<DetailsDestination>().habitId,
                    onBack = { navController.popBackStack() },
                    onEdit = { navController.navigate(AddEditDestination(it)) }
                )
            }
        }
    }
}

private fun NavController.navigateToTab(index: Int) {
    val target: Any = when (index) {
        0 -> TodayDestination
        1 -> HabitsDestination
        else -> StatsDestination
    }
    navigate(target) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}