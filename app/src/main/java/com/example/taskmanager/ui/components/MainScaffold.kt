package com.example.taskmanager.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.taskmanager.navigation.NavGraph
import com.example.taskmanager.navigation.Screen
import com.example.taskmanager.ui.theme.ElectricBlue
import com.example.taskmanager.ui.theme.NeonCyan
import com.example.taskmanager.viewmodel.TaskViewModel

@Composable
fun MainScaffold(
    navController: NavHostController,
    viewModel: TaskViewModel
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        topBar = { TopBar() },
        bottomBar = { BottomNav(navController) },
        floatingActionButton = {
            AnimatedVisibility(
                visible = currentRoute == Screen.Tasks.route,
                enter = fadeIn() + slideInVertically(initialOffsetY = { it }),
                exit = fadeOut() + slideOutVertically(targetOffsetY = { it })
            ) {
                ExtendedFloatingActionButton(
                    onClick = { navController.navigate(Screen.AddTask.route) },
                    containerColor = Color.Transparent,
                    contentColor = Color.White,
                    shape = CircleShape,
                    modifier = Modifier
                        .padding(bottom = 16.dp, end = 8.dp)
                        .background(
                            brush = Brush.linearGradient(
                                colors = listOf(ElectricBlue, NeonCyan)
                            ),
                            shape = CircleShape
                        )
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add Task")
                    Text(
                        text = "New Task",
                        fontFamily = FontFamily.SansSerif,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }
        },
        floatingActionButtonPosition = FabPosition.End
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            NavGraph(navController = navController, viewModel = viewModel)
        }
    }
}
