package com.example.routinely.viewmodel

import com.example.routinely.data.Habit

/**
 * Screen state shared by the habit screens.
 *
 * @author Heba Hijazi
 */
data class HabitsUiState(
    val habits: List<Habit> = emptyList()
) {
    val completedToday: Int
        get() = habits.count { it.completedToday }

    fun statsFor(period: StatsPeriod): StatsSummary {
        val rates = habits
            .map { HabitRate(it.id, it.name, period.sampleRate(it.completionRate)) }
            .sortedByDescending { it.percent }
        return StatsSummary(
            completionRate = if (rates.isEmpty()) 0 else rates.sumOf { it.percent } / rates.size,
            mostConsistent = rates.firstOrNull()?.name.orEmpty(),
            habitsCompleted = rates.sumOf { it.percent * period.days / 100 },
            bestStreak = habits.maxOfOrNull { it.bestStreak } ?: 0,
            perHabit = rates
        )
    }
}