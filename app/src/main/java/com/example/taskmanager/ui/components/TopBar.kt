package com.example.taskmanager.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.taskmanager.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar() {
    Column {
        CenterAlignedTopAppBar(
            title = {
                Text(
                    text = "Task Manager",
                    style = Typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = NeonCyan
                    ),
                    modifier = Modifier.shadow(
                        elevation = 8.dp,
                        ambientColor = NeonCyan,
                        spotColor = NeonCyan
                    )
                )
            },
            navigationIcon = {
                IconButton(onClick = { /* Menu */ }) {
                    Icon(Icons.Default.Menu, contentDescription = "Menu", tint = ElectricBlue)
                }
            },
            actions = {
                IconButton(onClick = { /* Settings */ }) {
                    Icon(Icons.Default.Settings, contentDescription = "Settings", tint = ElectricBlue)
                }
            },
            colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                containerColor = Color.Transparent
            ),
            modifier = Modifier.background(
                Brush.verticalGradient(
                    colors = listOf(DeepSpace, SpaceNavy)
                )
            )
        )
        // Bottom border glow
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .background(ElectricBlue.copy(alpha = 0.3f))
        )
    }
}
