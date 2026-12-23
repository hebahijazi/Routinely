package com.example.routinely.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.routinely.R
import com.example.routinely.data.MockData
import com.example.routinely.ui.components.EmptyState
import com.example.routinely.ui.components.ProgressBar
import com.example.routinely.ui.components.ScreenHeader
import com.example.routinely.ui.components.SelectableChip
import com.example.routinely.ui.components.StatCard
import com.example.routinely.ui.theme.RoutinelyTheme
import com.example.routinely.viewmodel.HabitRate
import com.example.routinely.viewmodel.HabitViewModel
import com.example.routinely.viewmodel.HabitsUiState
import com.example.routinely.viewmodel.StatsPeriod
import com.example.routinely.viewmodel.StatsSummary

/**
 * Statistics screen: completion figures for a week or a month.
 *
 * @author Heba Hijazi
 */
@Composable
fun StatsRoute(
    viewModel: HabitViewModel,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    StatsScreen(state = state, modifier = modifier)
}

@Composable
fun StatsScreen(
    state: HabitsUiState,
    modifier: Modifier = Modifier
) {
    if (state.habits.isEmpty()) {
        StatsEmpty(modifier = modifier)
    } else {
        StatsContent(state = state, modifier = modifier)
    }
}

@Composable
private fun StatsEmpty(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        ScreenHeader(title = "Statistics", subtitle = "Your progress")
        Box(
            modifier = Modifier.weight(1f).fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            EmptyState(
                iconRes = R.drawable.ic_stats,
                title = "No data yet",
                message = "Complete your first habit to see your progress here."
            )
        }
    }
}

@Composable
private fun StatsContent(state: HabitsUiState, modifier: Modifier = Modifier) {
    var period by rememberSaveable { mutableStateOf(StatsPeriod.WEEK) }
    val summary = state.statsFor(period)

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { ScreenHeader(title = "Statistics", subtitle = "Your progress") }
        item { InsightCard(habitName = summary.mostConsistent) }
        item { PeriodSelector(selected = period, onSelect = { period = it }) }
        item { StatsGrid(summary = summary) }
        item {
            Text(
                text = "By habit",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        items(summary.perHabit, key = { it.id }) { rate ->
            HabitRateCard(rate = rate)
        }
    }
}

@Composable
private fun InsightCard(habitName: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Icon(
                painter = painterResource(R.drawable.ic_trophy),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(28.dp)
            )
            Text(
                text = buildAnnotatedString {
                    append("You're most consistent with ")
                    withStyle(SpanStyle(fontWeight = FontWeight.Bold)) { append(habitName) }
                    append(". Great job!")
                },
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}

@Composable
private fun PeriodSelector(selected: StatsPeriod, onSelect: (StatsPeriod) -> Unit) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        StatsPeriod.entries.forEach { period ->
            SelectableChip(
                label = period.label,
                selected = period == selected,
                onClick = { onSelect(period) }
            )
        }
    }
}

@Composable
private fun StatsGrid(summary: StatsSummary) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatCard(
                value = "${summary.completionRate}%",
                label = "Completion rate",
                modifier = Modifier.weight(1f)
            )
            StatCard(
                value = summary.mostConsistent.substringBefore(" "),
                label = "Most consistent",
                modifier = Modifier.weight(1f)
            )
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            StatCard(
                value = summary.habitsCompleted.toString(),
                label = "Habits completed",
                modifier = Modifier.weight(1f)
            )
            StatCard(
                value = summary.bestStreak.toString(),
                label = "Best streak",
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun HabitRateCard(rate: HabitRate) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = rate.name, style = MaterialTheme.typography.bodyMedium)
                Text(text = "${rate.percent}%", style = MaterialTheme.typography.bodyMedium)
            }
            ProgressBar(
                progress = rate.percent / 100f,
                fillColor = MaterialTheme.colorScheme.onPrimaryContainer,
                trackColor = MaterialTheme.colorScheme.primaryContainer
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 393, heightDp = 852)
@Composable
private fun StatsScreenPreview() {
    RoutinelyTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            StatsScreen(state = HabitsUiState(MockData.habits))
        }
    }
}

@Preview(showBackground = true, widthDp = 393, heightDp = 852)
@Composable
private fun StatsScreenEmptyPreview() {
    RoutinelyTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            StatsScreen(state = HabitsUiState())
        }
    }
}