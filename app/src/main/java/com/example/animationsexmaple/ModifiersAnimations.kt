package com.example.animationsexmaple

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterExitState
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.MutableTransitionState
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.core.tween
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.sizeIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.datasource.LoremIpsum
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp

@Preview
@Composable
fun ModifierAnimations() {

    var visible by remember { mutableStateOf(true) }
    val density = LocalDensity.current

    Column(modifier = Modifier.fillMaxSize()) {

        Button(onClick = { visible = !visible }) {
            Text(if (visible) "hidden" else "show")
        }
        AnimatedVisibility(
            visible,
            enter = scaleIn(

            ),
            exit = scaleOut(),


            ) {

            Text(
                "Hello",
                Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .background(Color.Yellow)
            )
        }

        // Create a MutableTransitionState<Boolean> for the AnimatedVisibility.
        val state = remember {
            MutableTransitionState(false).apply {
                // Start the animation immediately.
                targetState = true
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        AnimatedVisibility(visibleState = state) {
            Text(text = "Hello, world!")
        }

        // Use the MutableTransitionState to know the current animation state
        // of the AnimatedVisibility.
        Text(
            text = when {
                state.isIdle && state.currentState -> "Visible"
                !state.isIdle && state.currentState -> "Disappearing"
                state.isIdle && !state.currentState -> "Invisible"
                else -> "Appearing"
            },
            color = Color.Blue
        )
    }


}

@Preview
@Composable
fun ElementsSecondaryAnimation() {
    var visible by remember { mutableStateOf(true) }

    Column(modifier = Modifier.fillMaxSize()) {
        Button(onClick = { visible = !visible }) {
            Text(if (visible) "Hidden " else "Show")
        }

        AnimatedVisibility(
            visible = visible,
            enter = slideInHorizontally(),
            exit = slideOutHorizontally()
        ) {
            // Fade in/out the background and the foreground.
            Box(
                Modifier
                    .size(400.dp)
                    .background(Color.DarkGray)
            ) {
                Box(
                    Modifier
                        .align(Alignment.Center)
                        .animateEnterExit(
                            // Slide in/out the inner box.
                            enter = scaleIn(),
                            exit = scaleOut()
                        )

                        .sizeIn(minWidth = 256.dp, minHeight = 64.dp)
                        .background(Color.Red)
                ) {
                    // Content of the notification…
                }
            }
        }

        var visible2 by remember { mutableStateOf(true) }
        Button(onClick = { visible2 = !visible2 }) {
            Text("Animation")
        }
        AnimatedVisibility(
            visible = visible2,
            enter = fadeIn(),
            exit = fadeOut()
        ) { // this: AnimatedVisibilityScope
            // Use AnimatedVisibilityScope#transition to add a custom animation
            // to the AnimatedVisibility.
            val background by transition.animateColor(label = "color") { state ->
                if (state == EnterExitState.Visible) Color.Blue else Color.Gray
            }
            Box(
                modifier = Modifier
                    .size(128.dp)
                    .background(background)
            )
        }
    }
}

@Preview
@Composable
fun AnimatedContentS() {

    Row {
        var count by remember { mutableIntStateOf(0) }
        Button(onClick = { count++ }) {
            Text("Add")
        }
        AnimatedContent(
            targetState = count,
            transitionSpec = {
                // Compare the incoming number with the previous number.
                if (targetState > initialState) {
                    // If the target number is larger, it slides up and fades in
                    // while the initial (smaller) number slides up and fades out.
                    slideInVertically { height -> height } + fadeIn() togetherWith
                            slideOutVertically { height -> -height } + fadeOut()
                } else {
                    // If the target number is smaller, it slides down and fades in
                    // while the initial number slides down and fades out.
                    slideInVertically { height -> -height } + fadeIn() togetherWith
                            slideOutVertically { height -> height } + fadeOut()
                }.using(
                    // Disable clipping since the faded slide-in/out should
                    // be displayed out of bounds.
                    SizeTransform(clip = false)
                )
            },
            label = "animated content"
        ) { targetCount ->
            // Make sure to use `targetCount`, not `count`.
            Text(text = "Count: $targetCount", color = Color.White)
        }
    }

}


@Preview
@Composable
fun SizeTransformAnimation() {

    var expanded by remember { mutableStateOf(false) }
    Surface(
        color = Color.Gray,
        onClick = { expanded = !expanded }
    ) {
        AnimatedContent(expanded, label = "", transitionSpec = {
            fadeIn(animationSpec = tween(150, 150)) togetherWith
                    fadeOut(animationSpec = tween(150)) using
                    SizeTransform { initialSize, targetSize ->
                        if (targetState) {
                            keyframes {
                                // Expand horizontally first.
                                IntSize(targetSize.width, initialSize.height) at 150
                                durationMillis = 300
                            }
                        } else {
                            keyframes {
                                // Shrink vertically first.
                                IntSize(initialSize.width, targetSize.height) at 150
                                durationMillis = 300
                            }
                        }
                    }
        }) {ex ->
            if(ex) {
                ExpandedText()
            }
            else {
                ContentIcon()
            }
        }
    }
}


@Preview
@Composable
fun ExpandedText() {

    Text(text = "ohfjsbjfbskjfbskjfbskbfksbfkjsbfjksbfkjsbfkjsbfjksbfkjsbfkjsbfkjsbfksjfbskjfbjksbfkjsbfjksbfkjsbfjksbfkjsbfkjsbfkjsbfkjsbfsbfkjsbfskjs", color = Color.Blue)
}


@Composable
fun ContentIcon() {
    Icon(imageVector = Icons.Filled.Close, contentDescription = "")
}