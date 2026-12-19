package com.example.routinely.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Single access point for habit data. It uses sample data for now.
 *
 * @author Heba Hijazi
 */
class HabitRepository {

    private val _habits = MutableStateFlow(MockData.habits)
    val habits: StateFlow<List<Habit>> = _habits.asStateFlow()

    fun toggleToday(id: Int) = updateHabit(id) { it.copy(completedToday = !it.completedToday) }

    fun saveNote(id: Int, note: String) = updateHabit(id) { it.copy(note = note) }

    fun deleteHabit(id: Int) {
        _habits.update { list -> list.filterNot { it.id == id } }
    }

    fun saveHabit(id: Int?, name: String, category: String, repeatDays: List<String>) {
        if (id == null) {
            addHabit(name, category, repeatDays)
        } else {
            updateHabit(id) { it.copy(name = name, category = category, repeatDays = repeatDays) }
        }
    }

    private fun addHabit(name: String, category: String, repeatDays: List<String>) {
        _habits.update { list ->
            val newId = (list.maxOfOrNull { it.id } ?: 0) + 1
            list + Habit(id = newId, name = name, category = category, repeatDays = repeatDays)
        }
    }

    private fun updateHabit(id: Int, transform: (Habit) -> Habit) {
        _habits.update { list -> list.map { if (it.id == id) transform(it) else it } }
    }
}

