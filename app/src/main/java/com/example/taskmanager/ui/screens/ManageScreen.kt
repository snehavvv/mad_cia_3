package com.example.taskmanager.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.taskmanager.ui.theme.*
import com.example.taskmanager.viewmodel.TaskViewModel

@Composable
fun ManageScreen(viewModel: TaskViewModel) {
    val tasks by viewModel.allTasks.collectAsState()
    var showDeleteAllDialog by remember { mutableStateOf(false) }

    val completedCount = tasks.count { it.isCompleted }
    val pendingCount = tasks.size - completedCount

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepSpace)
            .padding(16.dp)
    ) {
        Text(
            text = "Manage Tasks",
            style = Typography.displayLarge.copy(fontSize = 24.sp, color = TextPrimary)
        )
        
        Spacer(modifier = Modifier.height(24.dp))

        // Summary Stats
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            StatCard("Total", tasks.size.toString(), Icons.Default.Assignment, ElectricBlue, Modifier.weight(1f))
            StatCard("Done", completedCount.toString(), Icons.Default.CheckCircle, SuccessGreen, Modifier.weight(1f))
            StatCard("Pending", pendingCount.toString(), Icons.Default.Pending, WarnAmber, Modifier.weight(1f))
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "All Tasks",
            style = Typography.titleLarge,
            color = TextPrimary
        )

        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(tasks) { task ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp)
                        .background(CardDark, RoundedCornerShape(12.dp))
                        .border(1.dp, BorderGlow, RoundedCornerShape(12.dp))
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = task.title, style = Typography.bodyLarge, color = TextPrimary)
                        Text(text = "Due: ${task.dueDate}", style = Typography.labelSmall, color = TextSecondary)
                    }
                    IconButton(onClick = { viewModel.deleteTask(task) }) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete", tint = DangerRed)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedButton(
            onClick = { showDeleteAllDialog = true },
            modifier = Modifier.fillMaxWidth().height(56.dp),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = DangerRed),
            border = androidx.compose.foundation.BorderStroke(1.dp, DangerRed),
            shape = RoundedCornerShape(12.dp)
        ) {
            Text("Clear All Tasks", style = Typography.titleLarge.copy(fontSize = 16.sp))
        }
    }

    if (showDeleteAllDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteAllDialog = false },
            title = { Text("Clear All Tasks?") },
            text = { Text("This action cannot be undone. Are you sure you want to delete all tasks?") },
            confirmButton = {
                TextButton(onClick = {
                    tasks.forEach { viewModel.deleteTask(it) }
                    showDeleteAllDialog = false
                }) {
                    Text("Delete All", color = DangerRed)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteAllDialog = false }) {
                    Text("Cancel", color = TextSecondary)
                }
            },
            containerColor = CardDark,
            titleContentColor = TextPrimary,
            textContentColor = TextSecondary
        )
    }
}

@Composable
fun StatCard(label: String, value: String, icon: ImageVector, color: Color, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = CardDark),
        border = androidx.compose.foundation.BorderStroke(1.dp, BorderGlow),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = value, style = Typography.displayLarge.copy(fontSize = 20.sp, color = TextPrimary))
            Text(text = label, style = Typography.labelSmall, color = TextSecondary)
        }
    }
}
