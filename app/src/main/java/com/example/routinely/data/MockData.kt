package com.example.routinely.data

import com.example.routinely.data.DayStatus.DONE
import com.example.routinely.data.DayStatus.MISSED

/**
 * Sample habits used until the database is added.
 *
 * @author Heba Hijazi
 */
object MockData {

    private val everyDay = HabitOptions.weekDays

    val habits = listOf(
        Habit(
            id = 1,
            name = "Drink 8 glasses of water",
            category = "Health",
            repeatDays = everyDay,
            currentStreak = 5,
            bestStreak = 9,
            completionRate = 78,
            completedToday = true,
            previousDays = listOf(DONE, MISSED, DONE, DONE, DONE, DONE)
        ),
        Habit(
            id = 2,
            name = "Read 10 pages",
            category = "Study",
            repeatDays = everyDay,
            currentStreak = 12,
            bestStreak = 20,
            completionRate = 92,
            completedToday = true,
            note = "Finished chapter 3",
            previousDays = listOf(DONE, DONE, DONE, DONE, DONE, DONE)
        ),
        Habit(
            id = 3,
            name = "Walk 20 minutes",
            category = "Health",
            repeatDays = listOf("Sat", "Mon"),
            currentStreak = 2,
            bestStreak = 6,
            completionRate = 55,
            completedToday = true,
            previousDays = listOf(MISSED, MISSED, DONE, MISSED, MISSED, DONE)
        ),
        Habit(
            id = 4,
            name = "Study English",
            category = "Study",
            repeatDays = listOf("Sun", "Mon", "Tue", "Wed", "Thu"),
            bestStreak = 7,
            completionRate = 30,
            previousDays = listOf(DONE, DONE, MISSED, MISSED, DONE, MISSED)
        ),
        Habit(
            id = 5,
            name = "Take vitamins",
            category = "Health",
            repeatDays = everyDay,
            currentStreak = 3,
            bestStreak = 8,
            completionRate = 64,
            previousDays = listOf(DONE, DONE, MISSED, DONE, DONE, DONE)
        )
    )
}
