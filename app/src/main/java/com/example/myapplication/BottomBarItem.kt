package com.example.myapplication

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.CameraAlt
import androidx.compose.material.icons.filled.Search
import androidx.compose.ui.graphics.vector.ImageVector

enum class BottomBarItem(
    val icon: ImageVector,
    val label: String,
    // this property could be used in navigation
    val route: String
) {

    LIST(
        icon = Icons.AutoMirrored.Filled.List,
        label = "List",
        route = "List"
    ),

    SCAN(
        icon = Icons.Default.CameraAlt,
        label = "Scan",
        route = "Scan"
    ),

    SEARCH(
        icon = Icons.Default.Search,
        label = "Search",
        route = "Search"
    )
}