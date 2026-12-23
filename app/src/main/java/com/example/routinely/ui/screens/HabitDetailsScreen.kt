package com.example.routinely.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.routinely.R
import com.example.routinely.data.Habit
import com.example.routinely.data.MockData
import com.example.routinely.ui.components.AppTopBar
import com.example.routinely.ui.components.ConfirmDialog
import com.example.routinely.ui.components.DayStatusRow
import com.example.routinely.ui.components.FormSection
import com.example.routinely.ui.components.HighlightCard
import com.example.routinely.ui.components.NoteField
import com.example.routinely.ui.components.OutlinedActionButton
import com.example.routinely.ui.theme.Flame
import com.example.routinely.ui.theme.RoutinelyTheme
import com.example.routinely.viewmodel.HabitViewModel
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

/**
 * Habit Details screen: streaks, the last seven days and a note for today.
 *
 * @author Heba Hijazi
 */
@Composable
fun HabitDetailsRoute(
    viewModel: HabitViewModel,
    habitId: Int,
    onBack: () -> Unit,
    onEdit: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    state.habits.find { it.id == habitId }?.let { habit ->
        HabitDetailsScreen(
            habit = habit,
            onBack = onBack,
            onEdit = { onEdit(habit.id) },
            onDelete = {
                viewModel.deleteHabit(habit.id)
                onBack()
            },
            onSaveNote = { viewModel.saveNote(habit.id, it) },
            modifier = modifier
        )
    }
}

@Composable
fun HabitDetailsScreen(
    habit: Habit,
    onBack: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
    onSaveNote: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var showDeleteDialog by rememberSaveable { mutableStateOf(false) }
    val dayLabels = remember { lastSevenDayLabels() }

    Column(modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        AppTopBar(
            title = habit.name,
            subtitle = "${habit.category} · ${habit.scheduleText}",
            onBack = onBack
        )
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            HighlightCard(
                iconRes = R.drawable.ic_fire,
                iconTint = Flame,
                title = if (habit.currentStreak > 0) {
                    "${dayCount(habit.currentStreak)} in a row"
                } else {
                    "Start your streak today"
                },
                subtitle = if (habit.currentStreak > 0) {
                    "Your current streak. Keep it going!"
                } else {
                    "Complete this habit to begin."
                },
                containerColor = MaterialTheme.colorScheme.secondaryContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            )
            HighlightCard(
                iconRes = R.drawable.ic_trophy,
                iconTint = MaterialTheme.colorScheme.primary,
                title = if (habit.bestStreak > 0) dayCount(habit.bestStreak) else "No best streak yet",
                subtitle = if (habit.bestStreak > 0) {
                    "Your best streak ever"
                } else {
                    "Your first one is on its way!"
                },
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer
            )
            FormSection(label = "Last 7 days :") {
                DayStatusRow(days = habit.lastSevenDays, labels = dayLabels)
            }
            FormSection(label = "Note for today :") {
                NoteField(savedNote = habit.note, onSave = onSaveNote)
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedActionButton(
                    text = "Delete",
                    color = MaterialTheme.colorScheme.error,
                    onClick = { showDeleteDialog = true },
                    modifier = Modifier.weight(1f)
                )
                OutlinedActionButton(
                    text = "Edit",
                    color = MaterialTheme.colorScheme.primary,
                    onClick = onEdit,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }

    if (showDeleteDialog) {
        ConfirmDialog(
            title = "Delete this habit?",
            message = "\"${habit.name}\" and all its history will be deleted. This can't be undone.",
            confirmText = "Delete",
            onConfirm = {
                showDeleteDialog = false
                onDelete()
            },
            onDismiss = { showDeleteDialog = false }
        )
    }
}

private fun dayCount(days: Int): String = if (days == 1) "1 day" else "$days days"

private fun lastSevenDayLabels(): List<String> {
    val formatter = SimpleDateFormat("EEE", Locale.ENGLISH)
    return (6 downTo 0).map { daysAgo ->
        val calendar = Calendar.getInstance().apply { add(Calendar.DAY_OF_YEAR, -daysAgo) }
        formatter.format(calendar.time)
    }
}

@Preview(showBackground = true, widthDp = 393, heightDp = 852)
@Composable
private fun HabitDetailsPreview() {
    RoutinelyTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            HabitDetailsScreen(
                habit = MockData.habits[0],
                onBack = {},
                onEdit = {},
                onDelete = {},
                onSaveNote = {}
            )
        }
    }
}