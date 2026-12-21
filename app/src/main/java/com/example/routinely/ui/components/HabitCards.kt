package com.example.routinely.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.routinely.R
import com.example.routinely.data.Habit

/**
 * Cards that display a single habit.
 *
 * @author Heba Hijazi
 */
private val CardShape = RoundedCornerShape(12.dp)

@Composable
fun HabitCheckCard(
    habit: Habit,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier
) {
    HabitCardSurface(onClick = onToggle, modifier = modifier) {
        CheckCircle(checked = habit.completedToday)
        HabitInfo(
            title = habit.name,
            subtitle = habit.category,
            modifier = Modifier.weight(1f)
        )
        if (habit.completedToday && habit.currentStreak > 0) {
            StreakBadge(days = habit.currentStreak)
        }
    }
}

@Composable
fun HabitListCard(
    habit: Habit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    HabitCardSurface(onClick = onClick, modifier = modifier) {
        HabitInfo(
            title = habit.name,
            subtitle = "${habit.category} · ${scheduleLabel(habit.repeatDays)}",
            modifier = Modifier.weight(1f)
        )
        StreakBadge(days = habit.currentStreak)
    }
}

@Composable
private fun HabitCardSurface(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable RowScope.() -> Unit
) {
    Card(
        onClick = onClick,
        modifier = modifier.fillMaxWidth(),
        shape = CardShape,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            content = content
        )
    }
}

@Composable
private fun HabitInfo(title: String, subtitle: String, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Text(text = title, style = MaterialTheme.typography.titleMedium)
        Text(
            text = subtitle,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun CheckCircle(checked: Boolean) {
    val color = if (checked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline
    Box(
        modifier = Modifier
            .size(24.dp)
            .clip(CircleShape)
            .background(if (checked) color else Color.Transparent)
            .border(2.dp, color, CircleShape),
        contentAlignment = Alignment.Center
    ) {
        if (checked) {
            Icon(
                painter = painterResource(R.drawable.ic_check),
                contentDescription = "Done",
                tint = MaterialTheme.colorScheme.onPrimary,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

private fun scheduleLabel(days: List<String>): String =
    if (days.size == 7) "Every day" else days.joinToString(", ")