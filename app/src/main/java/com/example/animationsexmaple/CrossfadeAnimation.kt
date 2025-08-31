package com.example.animationsexmaple

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun CrossfadeAnimation() {

    val currentScreen = remember { mutableStateOf("Home") }


    // Contenedor principal
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {

        Button(
            onClick = {
                currentScreen.value = if (currentScreen.value == "Home") "Profile" else "Home"
            },
            modifier = Modifier.align(Alignment.TopCenter)
        ) {
            Text("Cambiar pantalla")
        }

        Crossfade(
            targetState = currentScreen.value,
            animationSpec = tween(1500),
           // modifier = Modifier.fillMaxSize()
        ) { screen ->

            when (screen) {
                "Home" -> {
                    Box(
                        modifier = Modifier
                            .size(400.dp)
                            .background(Color.Blue),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Pantalla de Inicio", color = Color.White)
                    }
                }
                "Profile" -> {
                    Box(
                        modifier = Modifier
                            .size(400.dp)
                            .background(Color.Green),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Pantalla de Perfil", color = Color.White)
                    }
                }
                else -> {}
            }
        }

    }


}