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

    val averageCompletion: Int
        get() = if (habits.isEmpty()) 0 else habits.sumOf { it.completionRate } / habits.size

    val mostConsistent: Habit?
        get() = habits.maxByOrNull { it.completionRate }

    val bestStreak: Int
        get() = habits.maxOfOrNull { it.bestStreak } ?: 0
}

