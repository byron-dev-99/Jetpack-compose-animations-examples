package com.example.animationsexmaple

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.ContentTransform
import androidx.compose.animation.SizeTransform
import androidx.compose.animation.animateColor
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.TweenSpec
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntOffsetAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextMotion
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.animationsexmaple.ui.theme.AnimationsExmapleTheme
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AnimationsExmapleTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        // AnimationVisibilityExample()
                        //  CustomAnimation()
                        // SharedTransition()
                        //  SharedAnimateVis()
                        //SH()
                        //CustomSharedElements()
                        // NavigationTransition()
                       // CrossfadeAnimation()
                        BouncingButton()
                    }
                }
            }
        }
    }
}


@Preview
@Composable
fun AnimationVisibilityExample() {

    // This example shows how to use AnimatedVisibility to show and hide a composable with an animation.
    var visible by remember { mutableStateOf(false) }
    //
    var visibleAlpha by remember { mutableStateOf(true) }
    val animatedAlpha by animateFloatAsState(
        if (visibleAlpha) 1f else 0f,
        label = "animatedAlpha"

    )

    var animateBackgroundColor by remember { mutableStateOf(false) }
    val animatedColor by animateColorAsState(
        if (animateBackgroundColor) Color.Green else Color.Yellow,
        label = "color"
    )

    Column(
        modifier = Modifier.scrollable(
            orientation = Orientation.Vertical,
            state = rememberScrollState()
        )
    ) {
        Button(onClick = { visible = !visible }) {
            Text(text = if (visible) "Hide" else "Show")
        }
        AnimatedVisibility(
            visible,


            ) {
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .background(Color.Yellow),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Hello, World!",
                    modifier = Modifier.padding(16.dp)
                )
            }
        }

        //
        // This example shows how to use graphicsLayer to animate the alpha of a composable.
        Button(onClick = { visibleAlpha = !visibleAlpha }) {
            Text(text = if (visibleAlpha) "Hide Alpha" else "Show Alpha")
        }
        Box(
            modifier = Modifier
                .size(200.dp)

                .graphicsLayer {
                    alpha = animatedAlpha
                }
                .clip(RoundedCornerShape(8.dp))
                .background(Color.Magenta)
                .padding(16.dp)
        ) {
            Text("hello ")
        }

        Spacer(modifier = Modifier.height(16.dp))
        Column(
            modifier = Modifier
                .clickable(onClick = { animateBackgroundColor = !animateBackgroundColor })
                .drawBehind {
                    drawRect(
                        color = animatedColor,

                        )
                }
                .size(200.dp)
        ) {
            Text("This background is changed")
        }

        var expanded by remember { mutableStateOf(false) }
        Box(
            modifier = Modifier
                .background(Color.Blue)
                .animateContentSize()
                .height(if (expanded) 400.dp else 200.dp)
                .fillMaxWidth()
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) {
                    expanded = !expanded
                }

        ) {
        }

        //
        var toggled by remember {
            mutableStateOf(false)
        }
        val interactionSource = remember {
            MutableInteractionSource()
        }
        Column(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxSize()
                .clickable(indication = null, interactionSource = interactionSource) {
                    toggled = !toggled
                }
        ) {
            val offsetTarget = if (toggled) {
                IntOffset(150, 150)
            } else {
                IntOffset.Zero
            }
            val offset = animateIntOffsetAsState(
                targetValue = offsetTarget, label = "offset"
            )
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(Color.Cyan)
            )
            Box(
                modifier = Modifier
                    .layout { measurable, constraints ->
                        val offsetValue = if (isLookingAhead) offsetTarget else offset.value
                        val placeable = measurable.measure(constraints)
                        layout(placeable.width + offsetValue.x, placeable.height + offsetValue.y) {
                            placeable.placeRelative(offsetValue)
                        }
                    }
                    .size(100.dp)
                    .background(Color.Green)
            )
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .background(Color.Cyan)
            )
        }
    }
}


@Preview
@Composable
fun AnimatedDp() {
    var toggled by remember { mutableStateOf(false) }

    val animatedPadding by animateDpAsState(
        targetValue = if (toggled) 0.dp else 20.dp,
        label = "animatedPadding"
    )
    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .fillMaxSize()
            .padding(animatedPadding)
            .background(Color(0xff53D9A1))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                toggled = !toggled
            }
    )
}

@Preview
@Composable
fun AnimatedElevation() {
    val mutableInteractionSource = remember {
        MutableInteractionSource()
    }
    val pressed = mutableInteractionSource.collectIsPressedAsState()
    val elevation = animateDpAsState(
        targetValue = if (pressed.value) {
            32.dp
        } else {
            8.dp
        },
        label = "elevation"
    )
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        Box(
            modifier = Modifier
                .size(100.dp)

                .graphicsLayer {
                    this.shadowElevation = elevation.value.toPx()
                }
                .clickable(interactionSource = mutableInteractionSource, indication = null) {
                }
                .background(Color.Green)
        ) {
        }
    }
}


@Preview
@Composable
fun TextAnimatedScale() {

    val infiniteTransition = rememberInfiniteTransition(label = "")

    val scale = infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 8f,
        animationSpec = infiniteRepeatable(tween(1000), repeatMode = RepeatMode.Reverse),
    )
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Text(
            "Hello ",
            fontSize = 22.sp,
            modifier = Modifier.graphicsLayer {
                scaleX = scale.value
                scaleY = scale.value
                transformOrigin = TransformOrigin.Center
            },
            style = LocalTextStyle.current.copy(
                textMotion = TextMotion.Animated
            )
        )
    }
}

@Preview
@Composable
fun AnimatedTextColor() {
    val infiniteTransition = rememberInfiniteTransition()
    val color by infiniteTransition.animateColor(
        initialValue = Color.Red,
        targetValue = Color.Blue,
        animationSpec = infiniteRepeatable(
            animation = tween(1000),
            repeatMode = RepeatMode.Reverse
        ),
        label = "textColor"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        BasicText(
            text = "Hello World!",
            color = {
                color
            }
        )
    }
}


@Preview
@Composable
fun AnimatedContentScreen() {
    var state by remember {
        mutableStateOf<UiState>(UiState.Loading)
    }


    AnimatedContent(
        targetState = state,
        transitionSpec = {
//            fadeIn(
//                animationSpec = tween(3000)
//            ) togetherWith fadeOut(animationSpec = tween(3000))
            ContentTransform(
                targetContentEnter = fadeIn(animationSpec = tween(3000)),
                initialContentExit = fadeOut(animationSpec = tween(3000)),
                sizeTransform = SizeTransform(clip = true)
            )
        },
        modifier = Modifier.clickable(
            interactionSource = remember { MutableInteractionSource() },
            indication = null
        ) {
            state = when (state) {
                UiState.Loading -> UiState.Loaded
                UiState.Loaded -> UiState.Error
                UiState.Error -> UiState.Loading

            }
        },

        ) { targetState ->
        when (targetState) {
            UiState.Loading -> {
                LoadingScreen()
            }

            UiState.Loaded -> {
                LoadedScreen()
            }

            UiState.Error -> {
                ErrorScreen()
            }
        }
    }
}

@Composable
fun ErrorScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Red),
        contentAlignment = Alignment.Center
    ) {
        Text(text = "Error occurred", color = Color.White)
    }

}

@Composable
fun LoadedScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.laptop),
            contentScale = ContentScale.Crop,
            contentDescription = "",
        )
    }
}

@Composable
fun LoadingScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}


sealed class UiState {
    object Loading : UiState()
    object Loaded : UiState()
    object Error : UiState()
}

@Preview
@Composable
fun AnimatableContent() {
    val alphaAnimation = remember {
        Animatable(0f)
    }
    val yAnimation = remember { Animatable(0f) }

    LaunchedEffect(Unit) {

        // animations sequentially
        alphaAnimation.animateTo(1f)
        yAnimation.animateTo(100f)
        yAnimation.animateTo(500f, animationSpec = tween(100))

        // animations simultaneously using launch
        launch {
            alphaAnimation.animateTo(1f)
        }
        launch {
            yAnimation.animateTo(100f)
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .graphicsLayer {
                alpha = alphaAnimation.value

            }
    )

}