package com.example.routinely.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.routinely.data.Habit
import com.example.routinely.data.HabitOptions
import com.example.routinely.data.MockData
import com.example.routinely.ui.components.AppTopBar
import com.example.routinely.ui.components.ChipGroup
import com.example.routinely.ui.components.FormSection
import com.example.routinely.ui.components.PrimaryButton
import com.example.routinely.ui.theme.RoutinelyTheme
import com.example.routinely.viewmodel.HabitViewModel

/**
 * Add/Edit Habit screen: one form used to create a new habit or change an existing one.
 *
 * @author Heba Hijazi
 */
private const val NAME_MAX_LENGTH = 40

@Composable
fun AddEditHabitRoute(
    viewModel: HabitViewModel,
    habitId: Int?,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val habit = state.habits.find { it.id == habitId }
    AddEditHabitScreen(
        habit = habit,
        onSave = { name, category, days ->
            viewModel.saveHabit(habit?.id, name, category, days)
            onBack()
        },
        onBack = onBack,
        modifier = modifier
    )
}

@Composable
fun AddEditHabitScreen(
    habit: Habit?,
    onSave: (name: String, category: String, days: List<String>) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    var name by rememberSaveable(habit?.id) { mutableStateOf(habit?.name.orEmpty()) }
    var category by rememberSaveable(habit?.id) { mutableStateOf(habit?.category) }
    var days by rememberSaveable(habit?.id) { mutableStateOf(habit?.repeatDays.orEmpty()) }
    var nameTouched by rememberSaveable { mutableStateOf(false) }

    val canSave = name.isNotBlank() && category != null && days.isNotEmpty()

    Column(modifier = modifier.fillMaxSize().verticalScroll(rememberScrollState())) {
        AppTopBar(
            title = if (habit == null) "Add Habit" else "Edit Habit",
            onBack = onBack
        )
        Column(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Text(
                text = if (habit == null) "What new habit are you building?" else "Update your habit details.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            FormSection(label = "Habit name :") {
                NameField(
                    name = name,
                    onNameChange = {
                        name = it
                        nameTouched = true
                    },
                    showError = nameTouched && name.isBlank()
                )
            }
            FormSection(label = "Category :") {
                ChipGroup(
                    options = HabitOptions.categories,
                    isSelected = { it == category },
                    onSelect = { category = it }
                )
            }
            FormSection(label = "Repeat on :") {
                ChipGroup(
                    options = HabitOptions.weekDays,
                    isSelected = { it in days },
                    onSelect = { day -> days = if (day in days) days - day else days + day }
                )
            }
            PrimaryButton(
                text = "Save habit",
                enabled = canSave,
                onClick = {
                    category?.let { selected ->
                        onSave(name.trim(), selected, HabitOptions.weekDays.filter { it in days })
                    }
                },
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .width(200.dp)
            )
        }
    }
}

@Composable
private fun NameField(
    name: String,
    onNameChange: (String) -> Unit,
    showError: Boolean,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value = name,
        onValueChange = { if (it.length <= NAME_MAX_LENGTH) onNameChange(it) },
        modifier = modifier.fillMaxWidth(),
        placeholder = { Text(text = "Enter a habit name") },
        singleLine = true,
        isError = showError,
        shape = RoundedCornerShape(8.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = MaterialTheme.colorScheme.surface,
            unfocusedContainerColor = MaterialTheme.colorScheme.surface,
            errorContainerColor = MaterialTheme.colorScheme.surface
        ),
        supportingText = {
            Row(modifier = Modifier.fillMaxWidth()) {
                Text(
                    text = if (showError) "Name can't be empty." else "",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.weight(1f)
                )
                Text(
                    text = "${name.length}/$NAME_MAX_LENGTH",
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    )
}

@Preview(showBackground = true, widthDp = 393, heightDp = 852)
@Composable
private fun AddHabitPreview() {
    RoutinelyTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            AddEditHabitScreen(habit = null, onSave = { _, _, _ -> }, onBack = {})
        }
    }
}

@Preview(showBackground = true, widthDp = 393, heightDp = 852)
@Composable
private fun EditHabitPreview() {
    RoutinelyTheme {
        Surface(color = MaterialTheme.colorScheme.background) {
            AddEditHabitScreen(habit = MockData.habits[2], onSave = { _, _, _ -> }, onBack = {})
        }
    }
}