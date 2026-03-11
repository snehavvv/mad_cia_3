package com.example.taskmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.navigation.compose.rememberNavController
import com.example.taskmanager.ui.components.MainScaffold
import com.example.taskmanager.ui.theme.TaskManagerTheme
import com.example.taskmanager.viewmodel.TaskViewModel
import com.example.taskmanager.viewmodel.TaskViewModelFactory

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        val viewModel: TaskViewModel by viewModels {
            TaskViewModelFactory(application)
        }
        
        enableEdgeToEdge()
        
        setContent {
            TaskManagerTheme {
                val navController = rememberNavController()
                MainScaffold(
                    navController = navController,
                    viewModel = viewModel
                )
            }
        }
    }
}
