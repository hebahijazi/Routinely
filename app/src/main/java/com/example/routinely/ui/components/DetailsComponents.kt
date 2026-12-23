package com.example.routinely.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.routinely.R
import com.example.routinely.data.DayStatus

/**
 * Building blocks of the Habit Details screen.
 *
 * @author Heba Hijazi
 */
private const val NOTE_MAX_LENGTH = 1000

@Composable
fun DayStatusRow(
    days: List<DayStatus>,
    labels: List<String>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            days.zip(labels).forEach { (status, label) ->
                DayCircle(label = label, status = status)
            }
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            listOf("Green = done", "Red = missed", "Outlined = today").forEach { legend ->
                Text(
                    text = legend,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun DayCircle(label: String, status: DayStatus) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(CircleShape)
                .background(status.containerColor())
                .then(
                    if (status == DayStatus.TODAY) {
                        Modifier.border(2.dp, MaterialTheme.colorScheme.primary, CircleShape)
                    } else {
                        Modifier
                    }
                ),
            contentAlignment = Alignment.Center
        ) {
            when (status) {
                DayStatus.DONE -> StatusIcon(R.drawable.ic_check, "Done", MaterialTheme.colorScheme.onPrimary)
                DayStatus.MISSED -> StatusIcon(R.drawable.ic_close, "Missed", MaterialTheme.colorScheme.onErrorContainer)
                else -> Unit
            }
        }
    }
}

@Composable
private fun StatusIcon(iconRes: Int, description: String, tint: Color) {
    Icon(
        painter = painterResource(iconRes),
        contentDescription = description,
        tint = tint,
        modifier = Modifier.size(18.dp)
    )
}

@Composable
private fun DayStatus.containerColor(): Color = when (this) {
    DayStatus.DONE -> MaterialTheme.colorScheme.primary
    DayStatus.MISSED -> MaterialTheme.colorScheme.errorContainer
    DayStatus.NONE -> MaterialTheme.colorScheme.surfaceVariant
    DayStatus.TODAY -> Color.Transparent
}

@Composable
fun NoteField(
    savedNote: String,
    onSave: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var note by rememberSaveable(savedNote) { mutableStateOf(savedNote) }
    var focused by rememberSaveable { mutableStateOf(false) }
    val shape = RoundedCornerShape(8.dp)
    val borderColor = if (focused) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline

    Box(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 120.dp)
            .clip(shape)
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, borderColor, shape)
            .padding(12.dp)
    ) {
        BasicTextField(
            value = note,
            onValueChange = { if (it.length <= NOTE_MAX_LENGTH) note = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(end = 36.dp, bottom = 24.dp)
                .onFocusChanged { focused = it.isFocused },
            textStyle = MaterialTheme.typography.bodyMedium.copy(color = MaterialTheme.colorScheme.onSurface),
            cursorBrush = SolidColor(MaterialTheme.colorScheme.primary),
            decorationBox = { innerTextField ->
                if (note.isEmpty()) {
                    Text(
                        text = "Add a note for today",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                innerTextField()
            }
        )
        if (note != savedNote) {
            AppIconButton(
                iconRes = R.drawable.ic_check,
                contentDescription = "Save note",
                onClick = { onSave(note.trim()) },
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(32.dp)
            )
        }
        Text(
            text = "${note.length}/$NOTE_MAX_LENGTH",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.align(Alignment.BottomEnd)
        )
    }
}

@Composable
fun OutlinedActionButton(
    text: String,
    color: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedButton(
        onClick = onClick,
        modifier = modifier,
        shape = RoundedCornerShape(8.dp),
        border = BorderStroke(1.dp, color),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = color)
    ) {
        Text(text = text, style = MaterialTheme.typography.labelLarge)
    }
}