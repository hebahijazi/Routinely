package com.example.routinely.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.routinely.R
import com.example.routinely.data.MockData
import com.example.routinely.ui.components.EmptyState
import com.example.routinely.ui.components.HabitCheckCard
import com.example.routinely.ui.theme.RoutinelyTheme
import com.example.routinely.viewmodel.HabitViewModel
import com.example.routinely.viewmodel.HabitsUiState
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

/**
 * Today screen: greeting, daily progress and the habits to check off.
 *
 * @author Heba Hijazi
 */
@Composable
fun TodayRoute(
    viewModel: HabitViewModel,
    onAddHabit: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    TodayScreen(
        state = state,
        onToggle = viewModel::toggleToday,
        onAddHabit = onAddHabit,
        modifier = modifier
    )
}

@Composable
fun TodayScreen(
    state: HabitsUiState,
    onToggle: (Int) -> Unit,
    onAddHabit: () -> Unit,
    modifier: Modifier = Modifier
) {
    val date = remember { currentDateLabel() }
    val greeting = remember { currentGreeting() }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Column(modifier = Modifier.padding(bottom = 4.dp)) {
                Text(
                    text = date,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Text(
                    text = greeting,
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }
        if (state.habits.isEmpty()) {
            item { WelcomeCard(onAddHabit = onAddHabit) }
            item {
                EmptyState(
                    iconRes = R.drawable.ic_today,
                    title = "Nothing for today",
                    message = "Your habits for today will show up here."
                )
            }
        } else {
            item { ProgressCard(done = state.completedToday, total = state.habits.size) }
            item {
                Text(
                    text = "Your habits",
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(top = 8.dp)
                )
            }
            items(state.habits, key = { it.id }) { habit ->
                HabitCheckCard(habit = habit, onToggle = { onToggle(habit.id) })
            }
        }
    }
}

@Composable
private fun ProgressCard(done: Int, total: Int) {
    val message = when (done) {
        0 -> "Let's start!"
        total -> "All done, great job!"
        else -> "Almost there, keep going!"
    }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "Today's progress",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimary
            )
            Text(
                text = "$done of $total done",
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onPrimary
            )
            Spacer(modifier = Modifier.height(8.dp))
            ProgressBar(progress = done.toFloat() / total)
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onPrimary
            )
        }
    }
}

@Composable
private fun ProgressBar(progress: Float, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(8.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(Color.White.copy(alpha = 0.3f))
    ) {
        Box(
            modifier = Modifier
                .fillMaxHeight()
                .fillMaxWidth(progress)
                .background(MaterialTheme.colorScheme.primaryContainer)
        )
    }
}

@Composable
private fun WelcomeCard(onAddHabit: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = "Welcome to Routinely",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onPrimary
            )
            Text(
                text = "You have no habits yet. Add your first one and start building your streak.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimary
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = onAddHabit,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    contentColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(text = "Add a habit", style = MaterialTheme.typography.labelLarge)
            }
        }
    }
}

private fun currentDateLabel(): String =
    SimpleDateFormat("EEEE, d MMMM", Locale.ENGLISH).format(Date())

private fun currentGreeting(): String {
    val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
    return when {
        hour < 12 -> "Good morning!"
        hour < 18 -> "Good afternoon!"
        else -> "Good evening!"
    }
}

@Preview(showBackground = true, widthDp = 393, heightDp = 852)
@Composable
private fun TodayScreenPreview() {
    RoutinelyTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            TodayScreen(state = HabitsUiState(MockData.habits), onToggle = {}, onAddHabit = {})
        }
    }
}

@Preview(showBackground = true, widthDp = 393, heightDp = 852)
@Composable
private fun TodayScreenEmptyPreview() {
    RoutinelyTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            TodayScreen(state = HabitsUiState(), onToggle = {}, onAddHabit = {})
        }
    }
}