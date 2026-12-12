/**
 * NaBeat
 * Licensed under GPL-3.0 | See git history for contributors
 */

package id.nabeat.music.music.ui.menu

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import id.nabeat.music.music.R
import id.nabeat.music.music.ui.component.ListDialog
import id.nabeat.music.music.ui.component.ListItem

/** Durations offered in the quick picker. -1 means "stop at end of current song". */
private val SLEEP_PRESETS = listOf(10, 20, 45, 60, 90, -1)

/**
 * One-tap sleep timer for the player menu.
 *
 * The full scheduler lives in Settings → Sleep timer; this is the quick path
 * people actually reach for while lying in bed.
 */
@Composable
fun QuickSleepTimerDialog(
    onDismiss: () -> Unit,
    onStart: (minutes: Int) -> Unit,
    onCancelTimer: () -> Unit,
    isTimerActive: Boolean,
) {
    var showCustom by remember { mutableStateOf(false) }

    if (showCustom) {
        CustomMinutesDialog(
            onDismiss = {
                showCustom = false
                onDismiss()
            },
            onConfirm = { minutes ->
                showCustom = false
                onStart(minutes)
                onDismiss()
            },
        )
        return
    }

    ListDialog(onDismiss = onDismiss) {
        item {
            Column(modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp)) {
                Text(
                    text = "Sleep timer",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = if (isTimerActive) "Timer is running" else "Stop playback after…",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
        }

        if (isTimerActive) {
            item {
                ListItem(
                    title = "Cancel timer",
                    subtitle = "Keep playing without a timer",
                    thumbnailContent = {
                        Icon(
                            painter = painterResource(R.drawable.close),
                            contentDescription = null,
                            modifier = Modifier.size(22.dp),
                        )
                    },
                    modifier =
                        Modifier.clickable {
                            onCancelTimer()
                            onDismiss()
                        },
                )
            }
        }

        item {
            Row(
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 12.dp),
            ) {
                listOf(15, 30, 60).forEach { minutes ->
                    PresetChip(
                        label = "$minutes min",
                        modifier = Modifier.weight(1f),
                        onClick = {
                            onStart(minutes)
                            onDismiss()
                        },
                    )
                }
            }
        }

        items(SLEEP_PRESETS.filter { it !in listOf(15, 30, 60) }) { minutes ->
            ListItem(
                title = if (minutes == -1) "End of current song" else "$minutes minutes",
                subtitle = if (minutes == -1) "Pause when this track finishes" else null,
                thumbnailContent = {
                    Icon(
                        painter = painterResource(R.drawable.bedtime),
                        contentDescription = null,
                        modifier = Modifier.size(22.dp),
                    )
                },
                modifier =
                    Modifier.clickable {
                        onStart(minutes)
                        onDismiss()
                    },
            )
        }

        item {
            ListItem(
                title = "Custom…",
                subtitle = "Pick your own duration",
                thumbnailContent = {
                    Icon(
                        painter = painterResource(R.drawable.edit),
                        contentDescription = null,
                        modifier = Modifier.size(22.dp),
                    )
                },
                modifier =
                    Modifier.clickable {
                        showCustom = true
                    },
            )
        }
    }
}

@Composable
private fun PresetChip(
    label: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
) {
    Surface(
        color = MaterialTheme.colorScheme.primary,
        contentColor = MaterialTheme.colorScheme.onPrimary,
        shape = RoundedCornerShape(12.dp),
        modifier = modifier.clickable(onClick = onClick),
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier =
                Modifier
                    .fillMaxWidth()
                    .height(44.dp),
        ) {
            Text(text = label, fontSize = 15.sp, fontWeight = FontWeight.SemiBold)
        }
    }
}

@Composable
private fun CustomMinutesDialog(
    onDismiss: () -> Unit,
    onConfirm: (Int) -> Unit,
) {
    var text by remember { mutableStateOf("") }
    val minutes = text.toIntOrNull()
    val valid = minutes != null && minutes in 1..600

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = MaterialTheme.colorScheme.surfaceContainerHigh,
        ) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(
                    text = "Custom sleep timer",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = "Minutes (1–600)",
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(top = 6.dp, bottom = 12.dp),
                )
                OutlinedTextField(
                    value = text,
                    onValueChange = { new -> text = new.filter { it.isDigit() }.take(3) },
                    singleLine = true,
                    isError = text.isNotEmpty() && !valid,
                    modifier = Modifier.fillMaxWidth(),
                )
                Row(
                    horizontalArrangement = Arrangement.End,
                    modifier =
                        Modifier
                            .fillMaxWidth()
                            .padding(top = 16.dp),
                ) {
                    TextButton(onClick = onDismiss) { Text("Cancel") }
                    TextButton(
                        onClick = { if (valid) onConfirm(minutes) },
                        enabled = valid,
                    ) { Text("Start") }
                }
            }
        }
    }
}
