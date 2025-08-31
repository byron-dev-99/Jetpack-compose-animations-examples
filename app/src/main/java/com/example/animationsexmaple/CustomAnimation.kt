package com.example.animationsexmaple

import androidx.compose.animation.core.AnimationVector2D
import androidx.compose.animation.core.Easing
import androidx.compose.animation.core.FastOutLinearInEasing
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.TwoWayConverter
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateOffsetAsState
import androidx.compose.animation.core.animateValueAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.keyframesWithSpline
import androidx.compose.animation.core.repeatable
import androidx.compose.animation.core.snap
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

@Preview
@Composable
fun CustomAnimation(){

    var enabled by remember { mutableStateOf(false) }
    var sizeC by remember { mutableStateOf(false) }
    var myValue by remember { mutableStateOf(false) }
    var myKf by remember { mutableStateOf(false) }
    val alpha: Float by animateFloatAsState(
        targetValue = if (enabled) 1f else 0.5f,
        // Configure the animation duration and easing.
        animationSpec = tween(durationMillis = 300, easing = FastOutSlowInEasing),
        label = "alpha"
    )

    var myOffset by remember { mutableStateOf(false) }

    // Use the animated value in your UI.
    val wBox by animateDpAsState(
        targetValue = if(sizeC) 300.dp else 200.dp,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioHighBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "spring spec"
    )



    Column(
        modifier = Modifier.fillMaxSize().background(Color.DarkGray),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ){

        Box(
            modifier = Modifier
                .width(wBox)
                .height(100.dp)
                .background(Color.Yellow)
                .clickable(
                    onClick = { sizeC = !sizeC },
                    indication = null,
                    interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
                )
        ){}

        val valueAlpha by animateFloatAsState(
            targetValue = if(myValue) 1f else 0.1f,
            animationSpec = tween(
                durationMillis = 300,
                delayMillis = 50,
                easing = LinearOutSlowInEasing
            ),
            label = "tween delay"
        )

        Box(
            modifier = Modifier
                .width(300.dp)
                .height(100.dp)
                .graphicsLayer{
                    this.alpha = valueAlpha
                }
                .background(Color.Green)
                .clickable(
                    onClick = { myValue = !myValue},
                    indication = null,
                    interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
                )
        ){}

        val kf by animateFloatAsState(
            targetValue = if(myKf) 0f else 1f,
            animationSpec = keyframes {
                durationMillis = 2000
                0.0f at 100 using LinearOutSlowInEasing // for 0-15 ms
                0.2f at 150 using FastOutLinearInEasing // for 15-75 ms
                0.4f at 300 // ms
                0.4f at 350 // ms
            },
            label = "keyframe"
        )
        val offset by animateOffsetAsState(
            targetValue = Offset(300f, 300f),
            animationSpec = keyframesWithSpline {
                durationMillis = 6000
                Offset(0f, 0f) at 0
                Offset(150f, 200f) atFraction 0.5f
                Offset(0f, 100f) atFraction 0.7f
            }
        )
        Button(onClick = {myOffset = !myOffset}) {
            Text("Click Me")
        }
//        Box(
//            modifier = Modifier
//                .width(300.dp)
//                .height(100.dp)
//                .graphicsLayer{
//                    this.alpha = kf
//                    this.translationX = if(myOffset) 0f else offset.x
//                    this.translationY = if(myOffset) 0f else offset.y
//                }
//                .background(Color.Magenta)
//                .clickable(
//                    onClick = { myKf= !myKf},
//                    indication = null,
//                    interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
//                )
//
//        ){}

        var myRepeat by remember { mutableStateOf(false) }
        val valueRepeatable by animateFloatAsState(
            targetValue = if(myRepeat) 0f else 1f,
            animationSpec = repeatable(
                iterations = 3,
                animation = tween(durationMillis = 1000),
                repeatMode = RepeatMode.Reverse
            ),
            label = "repeatable spec"
        )

        Box(
            modifier = Modifier
                .width(300.dp)
                .height(100.dp)
                .graphicsLayer {
                    this.alpha = valueRepeatable
                }
                .background(Color.Cyan)
                .clickable(
                    onClick = { myRepeat = !myRepeat },
                    indication = null,
                    interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
                )
        ){}

        var myInf by remember { mutableStateOf(false) }
        val valueInf by animateFloatAsState(
            targetValue = if(myInf) 0f else 1f,
            animationSpec = infiniteRepeatable(
                animation = tween(durationMillis = 100),
                repeatMode = RepeatMode.Reverse
            ),
            label = "infinite repeatable"
        )
        Box(
            modifier = Modifier
                .width(300.dp)
                .height(100.dp)
                .graphicsLayer {
                    this.alpha = valueInf
                }
                .background(Color.Red)
                .clickable(
                    onClick = { myInf = !myInf },
                    indication = null,
                    interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
                )
        ){}

        var mySnap by remember { mutableStateOf(false) }
        val valueSnap by animateFloatAsState(
            targetValue = if(mySnap) 0.5f else 1f,
            animationSpec = snap(delayMillis = 1000),
            label = "snap spec"
        )
        Box(
            modifier = Modifier
                .width(300.dp)
                .height(100.dp)
                .graphicsLayer {
                    this.alpha = valueSnap
                }
                .background(Color.Blue)
                .clickable(
                    onClick = { mySnap = !mySnap },
                    indication = null,
                    interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
                )
        ){}

    }
}

val CustomEasing = Easing { fraction -> fraction * fraction }

@Preview
@Composable
fun EasingUsage() {
    var myEasing by remember { mutableStateOf(false) }

    val value by animateFloatAsState(
        targetValue = if (myEasing) 1f else 0.5f,
        animationSpec = tween(
            durationMillis = 300,
            easing = CustomEasing
        ),
        label = "custom easing"
    )
    Box(
        modifier = Modifier
            .width(300.dp)
            .height(100.dp)
            .graphicsLayer {
                this.alpha = value
            }
            .background(Color.Magenta)
            .clickable(
                onClick = { myEasing = !myEasing },
                indication = null,
                interactionSource = remember { androidx.compose.foundation.interaction.MutableInteractionSource() }
            )
    ) {
        Text("Custom Easing", color = Color.White)
    }

}

data class MySize(val width: Dp, val height: Dp)

@Composable
fun MyAnimation(targetSize: MySize) {

    var enabled by remember { mutableStateOf(false) }
    
    val animSize: MySize by animateValueAsState(
        targetSize,
        TwoWayConverter(
            convertToVector = { size: MySize ->
                // Extract a float value from each of the `Dp` fields.
                AnimationVector2D(size.width.value, size.height.value)
            },
            convertFromVector = { vector: AnimationVector2D ->
                MySize(vector.v1.dp, vector.v2.dp)
            }
        ),
        label = "size"
    )
}