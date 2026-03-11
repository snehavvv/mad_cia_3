package com.example.taskmanager.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.taskmanager.ui.screens.AddTaskScreen
import com.example.taskmanager.ui.screens.EditTaskScreen
import com.example.taskmanager.ui.screens.ManageScreen
import com.example.taskmanager.ui.screens.TaskListScreen
import com.example.taskmanager.viewmodel.TaskViewModel

sealed class Screen(val route: String) {
    object Tasks : Screen("tasks")
    object Manage : Screen("manage")
    object AddTask : Screen("add_task")
    object EditTask : Screen("edit_task/{taskId}") {
        fun createRoute(taskId: Int) = "edit_task/$taskId"
    }
}

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: TaskViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Tasks.route
    ) {
        composable(Screen.Tasks.route) {
            TaskListScreen(navController, viewModel)
        }
        composable(Screen.Manage.route) {
            ManageScreen(viewModel)
        }
        composable(Screen.AddTask.route) {
            AddTaskScreen(navController, viewModel)
        }
        composable(
            route = Screen.EditTask.route,
            arguments = listOf(navArgument("taskId") { type = NavType.IntType })
        ) { backStackEntry ->
            val taskId = backStackEntry.arguments?.getInt("taskId") ?: -1
            EditTaskScreen(navController, viewModel, taskId)
        }
    }
}
