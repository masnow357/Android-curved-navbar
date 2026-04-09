package com.example.myapplication

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun CustomBottomBar() {
    var selectedItem by remember { mutableStateOf(BottomBarItem.LIST) }
    Box{
        Row(
            modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.Bottom
        ) {
            BottomBarItem.entries.forEach { item ->
                BottomItem(
                    modifier = Modifier.weight(0.3f),
                    isActive = item == selectedItem,
                    text = item.label,
                    icon = item.icon,
                    onCLick = {
                        selectedItem = item
                    }
                )
            }
        }
    }

}