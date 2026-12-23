package com.example.routinely.viewmodel

/**
 * Models used by the Statistics screen.
 *
 * @author Heba Hijazi
 */
enum class StatsPeriod(val label: String, val days: Int, private val sampleOffset: Int) {
    WEEK("Week", 7, 0),
    MONTH("Month", 30, 8);

    /** Placeholder until rates are calculated from the stored daily records. */
    fun sampleRate(rate: Int): Int = (rate - sampleOffset).coerceAtLeast(0)
}

data class HabitRate(
    val id: Int,
    val name: String,
    val percent: Int
)

data class StatsSummary(
    val completionRate: Int,
    val mostConsistent: String,
    val habitsCompleted: Int,
    val bestStreak: Int,
    val perHabit: List<HabitRate>
)