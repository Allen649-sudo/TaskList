package com.example.tasklist.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.tasklist.presentation.ui.EditTaskScreen
import com.example.tasklist.presentation.ui.TaskScreen
import com.example.tasklist.presentation.viewmodel.TaskViewModel

@Composable
fun TaskNavigation(navController: NavHostController) {
    val viewModel = hiltViewModel<TaskViewModel>()

    NavHost(navController = navController, startDestination = "task_screen") {
        composable("task_screen") {
            TaskScreen(
                viewModel = viewModel,
                onEditText = {
                    viewModel.showEditText(it)
                    navController.navigate("edit_task")
                }
            )
        }
        composable("edit_task") {
            EditTaskScreen(
                viewModel = viewModel,
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}