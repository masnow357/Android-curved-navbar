package com.example.myapplication

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex

@Composable
fun BottomItem(modifier: Modifier = Modifier.Companion, isActive: Boolean, text: String, icon: ImageVector, onCLick: () -> Unit){
    Column(
        modifier = modifier
            .clickable {
                onCLick()
            },
        verticalArrangement = Arrangement.Bottom
    ) {
        if (isActive) {
            FloatingActionButton(
                onClick = { },
                modifier = Modifier.Companion
                    .align(Alignment.Companion.CenterHorizontally)
                    .offset(y = (20).dp)
                    .zIndex(1f),
                containerColor = Color.Companion.LightGray,
                shape = RoundedCornerShape(50.dp)
            ) {
                Icon(icon, contentDescription = null)
            }
        }

        Surface(
            modifier = Modifier.Companion.fillMaxWidth().height(90.dp),
            shape = BottomBarShape(
                isActive = isActive
            )
        ) {
            Column(
                modifier = Modifier.Companion.background(Color.Companion.LightGray),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.Companion.CenterHorizontally
            ) {
                if (!isActive) {
                    Icon(icon, contentDescription = null)
                }
                Text(text)
            }
        }
    }
}