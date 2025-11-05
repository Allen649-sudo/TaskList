package com.example.tasklist.presentation.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.tasklist.presentation.viewmodel.TaskViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditTaskScreen(
    viewModel: TaskViewModel,
    onBack: () -> Unit
) {
    val selectedTask by viewModel.selectedTask.collectAsState()

    var title by remember { mutableStateOf(selectedTask?.title ?: "") }
    var description by remember { mutableStateOf(selectedTask?.description ?: "") }

    val gradientBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFFFF6B81), // Малиново-розовый
            Color(0xFFFFD3A5)  // Тёплый персиковый
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Редактирование",
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp,
                        color = Color(0xFFFAF3F3)
                    )
                },
                navigationIcon = {
                    IconButton(onClick = {
                        selectedTask?.let {
                            val updatedTask = it.copy(title = title, description = description)
                            viewModel.updateTask(updatedTask)
                        }
                        onBack()
                    }) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Назад",
                            tint = Color(0xFFFAF3F3)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFFFF7887), // Ярко-малиновый
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    selectedTask?.let {
                        val updatedTask = it.copy(title = title, description = description)
                        viewModel.updateTask(updatedTask)
                    }
                    onBack()
                },
                containerColor = Color(0xFFFC6D8E), // Нежно-розовый
                contentColor = Color.White
            ) {
                Icon(Icons.Default.Check, contentDescription = "Сохранить")
            }
        },
        modifier = Modifier.background(gradientBrush)
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(gradientBrush)
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // 🔷 Карточка заголовка
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF0EB)),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Название",  color = Color(0xFFFF2A47))},
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    textStyle = LocalTextStyle.current.copy(color = Color(0xFFFF5266)),
                    maxLines = 2
                )
            }

            // 🌙 Карточка описания
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp)
                    .weight(1f),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF0EB)),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
            ) {
                OutlinedTextField(
                    value = description,
                    onValueChange = { description = it },
                    label = { Text("Описание", color = Color(0xFFFF2D44)) },
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp),
                    textStyle = LocalTextStyle.current.copy(color = Color(0xFFFF2E40)),
                    maxLines = 15
                )
            }
        }
    }
}

