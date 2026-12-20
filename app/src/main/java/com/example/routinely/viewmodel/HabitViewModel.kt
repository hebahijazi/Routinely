package com.example.routinely.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.routinely.data.HabitRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

/**
 * Holds the habits state and handles user actions.
 *
 * @author Heba Hijazi
 */
class HabitViewModel(
    private val repository: HabitRepository = HabitRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(HabitsUiState(repository.habits.value))
    val uiState: StateFlow<HabitsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.habits.collect { habits ->
                _uiState.update { it.copy(habits = habits) }
            }
        }
    }

    fun toggleToday(id: Int) = repository.toggleToday(id)

    fun saveNote(id: Int, note: String) = repository.saveNote(id, note)

    fun deleteHabit(id: Int) = repository.deleteHabit(id)

    fun saveHabit(id: Int?, name: String, category: String, repeatDays: List<String>) =
        repository.saveHabit(id, name, category, repeatDays)
}