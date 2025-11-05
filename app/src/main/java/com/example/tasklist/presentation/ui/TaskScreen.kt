package com.example.tasklist.presentation.ui

import android.app.TimePickerDialog
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.tasklist.R
import com.example.tasklist.domain.model.Task
import com.example.tasklist.presentation.viewmodel.TaskViewModel
import java.util.Calendar

@Composable
fun TaskScreen(
    viewModel: TaskViewModel,
    onEditText: (Task) -> Unit,
) {
    val taskToDelete by viewModel.taskToDelete.collectAsState()
    var playAnimation by remember { mutableStateOf(false) }

    val frames = listOf(
        R.drawable.anim_delete_0,
        R.drawable.anim_delete_1,
        R.drawable.anim_delete_2,
        R.drawable.anim_delete_3,
        R.drawable.anim_delete_4,
        R.drawable.anim_delete_5,
        R.drawable.anim_delete_6
    )

    var searchQuery by remember { mutableStateOf("") }
    var selectedTime by remember { mutableStateOf("") }
    val context = LocalContext.current

    val gradientBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFFF4E78), // яркий малиновый
            Color(0xFFFFA07A), // персиковый свет заката
            Color(0xFFFFD8B1)  // нежное золото на горизонте
        )
    )

    if (playAnimation) {
        SpriteAnimation(
            frames = frames,
            onAnimationEnd = {
                playAnimation = false
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(gradientBrush)
      ) {
        Spacer(modifier = Modifier.height(12.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
        ) {
            TextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                label = { Text("Добавить задачу", color = Color(0xFF8B1A30)) },
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFFFF8F6), RoundedCornerShape(8.dp)),
                shape = RoundedCornerShape(8.dp),
                textStyle = LocalTextStyle.current.copy(color = Color(0xFF5C1A1A))
            )

            Button(
                onClick = {
                    if (searchQuery.isNotBlank()) {
                        viewModel.insertTask(Task(title = searchQuery, time = selectedTime))
                    }
                    searchQuery = ""
                    selectedTime = ""
                },
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 6.dp, top = 6.dp, bottom = 6.dp),
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFE33353),
                    contentColor = Color.White
                )
            ) {
                Icon(
                    imageVector = Icons.Filled.Add,
                    contentDescription = "Добавить",
                    tint = Color.White
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // ⏰ Кнопка выбора времени
        Button(
            onClick = {
                val calendar = Calendar.getInstance()
                val hour = calendar.get(Calendar.HOUR_OF_DAY)
                val minute = calendar.get(Calendar.MINUTE)

                TimePickerDialog(context, { _, selectedHour, selectedMinute ->
                    selectedTime = String.format("%02d:%02d", selectedHour, selectedMinute)
                }, hour, minute, true).show()
            },
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFFD6D6),
                contentColor = Color(0xFF8B1A30)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .shadow(4.dp, RoundedCornerShape(8.dp))
        ) {
            Text(
                text = if (selectedTime.isEmpty()) "Выберите время" else selectedTime,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        TaskCardScreen(
            viewModel = viewModel,
            onEditText = onEditText,
            onRequestDelete = {
                viewModel.requestDelete(it)
            }
        )

        if (taskToDelete != null) {
            DeleteConfirmationDialog(
                onConfirm = {
                    taskToDelete?.let { viewModel.deleteTask(it) }
                    playAnimation = true // запускаем анимацию удаления
                },
                onDismiss = {
                    viewModel.cancelDelete()
                }
            )
        }
    }
}
