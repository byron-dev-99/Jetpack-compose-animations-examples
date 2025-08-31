package com.example.animationsexmaple

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.keyframes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun BouncingButton(){
    var isBouncing by remember { mutableStateOf(false) }
    val offsetY by animateDpAsState(
        targetValue = if(isBouncing) 100.dp else 0.dp,
        animationSpec = keyframes {
            durationMillis = 1000
            0.dp at 0 using FastOutSlowInEasing
            150.dp at 200 // Sube rápido
            50.dp at 400 // Baja un poco
            120.dp at 600 // Sube otra vez, menos
            0.dp at 1000 // Vuelve a la posición inicial
        }

    )
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ){

        Button(
            onClick = { isBouncing = !isBouncing },
            modifier = Modifier
                .offset(y = offsetY)
                .background(Color.Cyan, shape = CircleShape),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.Transparent
            )

        ) {
            Text("¡Rebota!")
        }
    }
}

@Preview
@Composable
fun BeatingHeart() {
    var isBeating by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isBeating) 1.2f else 1f,
        animationSpec = keyframes {
            durationMillis = 1600
            1f at 0 using LinearEasing // Escala inicial
            1.3f at 150 // Crece un poco
            0.9f at 300 // Se encoge ligeramente
            1.2f at 450 // Crece otra vez
            1f at 600 // Vuelve al tamaño original
        }
    )

    Box(
        modifier = Modifier
            .size(100.dp)
            .clickable { isBeating = !isBeating }
    ) {
        Text(
            text = "❤️",
            fontSize = 40.sp,
            modifier = Modifier
                .align(Alignment.Center)
                .graphicsLayer{
                    this.scaleX = scale
                    this.scaleY = scale
                }
        )
    }
}


@Preview
@Composable
fun SpinningEmoji() {
    var isSpinning by remember { mutableStateOf(false) }
    val rotation by animateFloatAsState(
        targetValue = if (isSpinning) 360f else 0f,
        animationSpec = keyframes {
            durationMillis = 1000
            0f at 0 using FastOutSlowInEasing // Inicio
            180f at 300 // Gira a la mitad
            90f at 600 // Retrocede un poco
            360f at 1000 // Completa la vuelta
        }
    )

    Box(
        modifier = Modifier
            .size(80.dp)
            .rotate(rotation)
            .background(Color.Yellow, shape = CircleShape)
            .clickable { isSpinning = !isSpinning }
    ) {
        Text(
            text = "🌀",
            fontSize = 50.sp,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}


@Preview
@Composable
fun EpicSquare() {
    var isAnimating by remember { mutableStateOf(false) }
    val offsetY by animateDpAsState(
        targetValue = if (isAnimating) 100.dp else 0.dp,
        animationSpec = keyframes {
            durationMillis = 1000
            0.dp at 0
            150.dp at 400
            0.dp at 1000
        }
    )
    val scale by animateFloatAsState(
        targetValue = if (isAnimating) 1.5f else 1f,
        animationSpec = keyframes {
            durationMillis = 1000
            1f at 0
            1.8f at 400
            1f at 1000
        }
    )
    val color by animateColorAsState(
        targetValue = if (isAnimating) Color.Magenta else Color.Blue,
        animationSpec = keyframes {
            durationMillis = 1000
            Color.Blue at 0
            Color.Green at 400
            Color.Magenta at 1000
        }
    )

    Box(
        modifier = Modifier
            .offset(y = offsetY)
            .scale(scale)
            .size(100.dp)
            .background(color)
            .clickable { isAnimating = !isAnimating }
    )
}