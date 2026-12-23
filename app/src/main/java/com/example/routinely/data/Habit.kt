package com.example.routinely.data

/**
 * A daily habit tracked by the user.
 *
 * @author Heba Hijazi
 */
data class Habit(
    val id: Int,
    val name: String,
    val category: String,
    val repeatDays: List<String>,
    val currentStreak: Int = 0,
    val bestStreak: Int = 0,
    val completionRate: Int = 0,
    val completedToday: Boolean = false,
    val note: String = "",
    val previousDays: List<DayStatus> = List(6) { DayStatus.NONE }
) {
    val lastSevenDays: List<DayStatus>
        get() = previousDays + if (completedToday) DayStatus.DONE else DayStatus.TODAY

    val scheduleText: String
        get() = if (repeatDays.size == HabitOptions.weekDays.size) {
            "Every day"
        } else {
            repeatDays.joinToString(", ")
        }
}