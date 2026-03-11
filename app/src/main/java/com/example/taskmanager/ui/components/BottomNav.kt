package com.example.taskmanager.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.taskmanager.navigation.Screen
import com.example.taskmanager.ui.theme.*

@Composable
fun BottomNav(navController: NavHostController) {
    val items = listOf(
        NavigationItem("Tasks", Screen.Tasks.route, Icons.Default.CheckCircle),
        NavigationItem("Manage", Screen.Manage.route, Icons.Default.Build)
    )

    Column {
        // Top border glow
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(ElectricBlue.copy(alpha = 0.3f))
        )
        
        NavigationBar(
            containerColor = SpaceNavy,
            tonalElevation = 8.dp
        ) {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route

            items.forEach { item ->
                val selected = currentRoute == item.route
                val animatedIconColor by animateColorAsState(
                    targetValue = if (selected) NeonCyan else TextSecondary,
                    label = "iconColor"
                )

                NavigationBarItem(
                    icon = { 
                        Icon(
                            item.icon, 
                            contentDescription = item.title,
                            tint = animatedIconColor
                        ) 
                    },
                    label = { 
                        Text(
                            item.title, 
                            fontFamily = FontFamily.SansSerif,
                            fontSize = 12.sp,
                            color = if (selected) NeonCyan else TextSecondary
                        ) 
                    },
                    selected = selected,
                    onClick = {
                        if (currentRoute != item.route) {
                            navController.navigate(item.route) {
                                popUpTo(navController.graph.startDestinationId) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    },
                    colors = NavigationBarItemDefaults.colors(
                        indicatorColor = ElectricBlue.copy(alpha = 0.2f)
                    )
                )
            }
        }
    }
}

private data class NavigationItem(
    val title: String, 
    val route: String, 
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)
