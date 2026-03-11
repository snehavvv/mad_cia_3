package com.example.taskmanager.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.taskmanager.navigation.Screen
import com.example.taskmanager.ui.components.TaskCard
import com.example.taskmanager.ui.theme.*
import com.example.taskmanager.viewmodel.TaskViewModel

@Composable
fun TaskListScreen(
    navController: NavHostController,
    viewModel: TaskViewModel
) {
    val tasks by viewModel.allTasks.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepSpace)
            .padding(horizontal = 16.dp)
    ) {
        Spacer(modifier = Modifier.height(24.dp))
        
        // Header Section
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Your Tasks",
                style = Typography.displayLarge.copy(
                    fontSize = 24.sp,
                    color = TextPrimary
                )
            )
            
            Surface(
                color = CardDark,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, ElectricBlue)
            ) {
                Text(
                    text = "${tasks.size} tasks",
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                    style = Typography.labelSmall,
                    color = ElectricBlue
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        if (tasks.isEmpty()) {
            EmptyState()
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                items(
                    items = tasks,
                    key = { it.taskId }
                ) { task ->
                    AnimatedVisibility(
                        visible = true,
                        enter = fadeIn(animationSpec = tween(500)) + slideInVertically(
                            initialOffsetY = { 50 },
                            animationSpec = tween(500)
                        )
                    ) {
                        TaskCard(
                            task = task,
                            onEdit = { 
                                navController.navigate(Screen.EditTask.createRoute(task.taskId)) 
                            },
                            onDelete = { viewModel.deleteTask(task) },
                            onToggleComplete = { isCompleted ->
                                viewModel.updateTask(task.copy(isCompleted = isCompleted))
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun EmptyState() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Icon(
                Icons.Default.Assignment,
                contentDescription = null,
                tint = SoftLavender,
                modifier = Modifier.size(80.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "No tasks yet. Tap + to get started!",
                style = Typography.bodyLarge,
                color = TextSecondary
            )
        }
    }
}
