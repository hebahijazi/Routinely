package com.example.routinely.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.routinely.R
import com.example.routinely.data.MockData
import com.example.routinely.ui.components.EmptyState
import com.example.routinely.ui.components.HabitListCard
import com.example.routinely.ui.components.ScreenHeader
import com.example.routinely.ui.theme.RoutinelyTheme
import com.example.routinely.viewmodel.HabitViewModel
import com.example.routinely.viewmodel.HabitsUiState

/**
 * My Habits screen: the list of all habits with their streaks.
 *
 * @author Heba Hijazi
 */
private val ScreenPadding = PaddingValues(16.dp)

@Composable
fun HabitsRoute(
    viewModel: HabitViewModel,
    onHabitClick: (Int) -> Unit,
    onAddHabit: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    HabitsScreen(
        state = state,
        onHabitClick = onHabitClick,
        onAddHabit = onAddHabit,
        modifier = modifier
    )
}

@Composable
fun HabitsScreen(
    state: HabitsUiState,
    onHabitClick: (Int) -> Unit,
    onAddHabit: () -> Unit,
    modifier: Modifier = Modifier
) {
    val count = state.habits.size
    val subtitle = if (count == 1) "1 habit" else "$count habits"

    if (state.habits.isEmpty()) {
        Column(modifier = modifier.fillMaxSize().padding(ScreenPadding)) {
            ScreenHeader(title = "My Habits", subtitle = subtitle)
            Box(
                modifier = Modifier.weight(1f).fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                EmptyState(
                    iconRes = R.drawable.ic_habits,
                    title = "No habits yet",
                    message = "Start with one small habit, like drinking water.",
                    actionText = "Add your first habit",
                    onAction = onAddHabit
                )
            }
        }
    } else {
        LazyColumn(
            modifier = modifier.fillMaxSize(),
            contentPadding = ScreenPadding,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item { ScreenHeader(title = "My Habits", subtitle = subtitle) }
            items(state.habits, key = { it.id }) { habit ->
                HabitListCard(habit = habit, onClick = { onHabitClick(habit.id) })
            }
            item { AddHabitButton(onClick = onAddHabit) }
        }
    }
}

@Composable
private fun AddHabitButton(onClick: () -> Unit) {
    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
        FloatingActionButton(
            onClick = onClick,
            shape = CircleShape,
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_add),
                contentDescription = "Add habit",
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 393, heightDp = 852)
@Composable
private fun HabitsScreenPreview() {
    RoutinelyTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            HabitsScreen(state = HabitsUiState(MockData.habits), onHabitClick = {}, onAddHabit = {})
        }
    }
}

@Preview(showBackground = true, widthDp = 393, heightDp = 852)
@Composable
private fun HabitsScreenEmptyPreview() {
    RoutinelyTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            HabitsScreen(state = HabitsUiState(), onHabitClick = {}, onAddHabit = {})
        }
    }
}