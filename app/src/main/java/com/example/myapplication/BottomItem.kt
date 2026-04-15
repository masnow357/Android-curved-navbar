package com.example.myapplication

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.zIndex

@Composable
fun BottomItem(modifier: Modifier = Modifier.Companion, isActive: Boolean, text: String, icon: ImageVector, onCLick: () -> Unit){
    val notchDepth by animateFloatAsState(
        targetValue = if (isActive) 1f else 0f,
        animationSpec = tween(
            durationMillis = 400
        ),
        label = "notchDepth"
    )
    Column(
        modifier = modifier
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) { onCLick() },
        verticalArrangement = Arrangement.Bottom
    ) {
        Box(
            modifier = Modifier
                .align(Alignment.CenterHorizontally)
                .offset(y = (50-(30*notchDepth)).dp)
                .zIndex(1f)
                .background(
                    Color.LightGray,
                    RoundedCornerShape(50.dp)
                )
                .size(50.dp)
            ,
        ){
            Icon(
                icon,
                contentDescription = null,
                modifier = Modifier.align(Alignment.Center)
            )
        }

        Surface(
            modifier = Modifier.fillMaxWidth().height(90.dp),
            shape = BottomBarShape(
                notchDepth
            )
        ) {
            Column(
                modifier = Modifier
                    .background(Color.LightGray),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text,
                    modifier = Modifier
                        .background(Color.LightGray)
                        .offset(y = (10+(-10*notchDepth)).dp)
                )
            }
        }
    }
}

@Preview
@Composable
fun BottomItem_Preview(){
    CustomBottomBar()
}