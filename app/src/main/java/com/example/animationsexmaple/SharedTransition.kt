package com.example.animationsexmaple

import android.widget.Space
import androidx.annotation.DrawableRes
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.AnimatedVisibilityScope
import androidx.compose.animation.BoundsTransform
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.animation.core.ArcMode
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.keyframes
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.animationsexmaple.utils.Data.snacks
import com.example.animationsexmaple.utils.Snack

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SharedTransition() {
    var showDetail by remember { mutableStateOf(false) }

    SharedTransitionLayout {

        AnimatedContent(
            targetState = showDetail
        ) { state ->
            if (!state) {
                MainContent(
                    animateVisibilityScope = this@AnimatedContent,
                    sharedTransitionScope = this@SharedTransitionLayout,
                    onDetailClick = {
                        showDetail = true
                    }
                )

            } else {
                DetailContent(
                    animateVisibilityScope = this@AnimatedContent,
                    sharedTransitionScope = this@SharedTransitionLayout,
                    onBackClick = {
                        showDetail = false
                    }
                )
            }
        }
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun MainContent(
    onDetailClick: () -> Unit,
    sharedTransitionScope: SharedTransitionScope,
    animateVisibilityScope: AnimatedVisibilityScope,
    modifier: Modifier = Modifier

) {

    val textBoundsTransform = BoundsTransform { initialBounds, targetBounds ->
        keyframes {
            val boundsAnimationDurationMillis = 1000
            durationMillis = boundsAnimationDurationMillis
            initialBounds at 0 using ArcMode.ArcBelow using FastOutSlowInEasing
            targetBounds at boundsAnimationDurationMillis
        }
    }
    with(sharedTransitionScope) {
        Row(
            verticalAlignment = Alignment.Top,
            modifier = modifier
                .fillMaxWidth()
                .heightIn(min = 150.dp, max = 200.dp)
                .background(Color.LightGray)
                .sharedBounds(
                    sharedContentState = rememberSharedContentState(key = "bounds"),
                    animatedVisibilityScope = animateVisibilityScope,
                    enter = fadeIn(),
                    exit = fadeOut(),
                    resizeMode = SharedTransitionScope.ResizeMode.ScaleToBounds(),
                    placeHolderSize = SharedTransitionScope.PlaceHolderSize.animatedSize
                )
                .clickable(onClick = {
                    onDetailClick()
                })
        ) {
            with(sharedTransitionScope) {
                Image(
                    painter = painterResource(R.drawable.laptop),
                    modifier = Modifier
                        .size(200.dp)
                        .sharedElement(
                            sharedContentState = rememberSharedContentState(key = "image"),
                            animatedVisibilityScope = animateVisibilityScope
                        )
                        .clip(RoundedCornerShape(16.dp))
                    ,
                    contentScale = ContentScale.Crop,
                    contentDescription = ""

                )
                Column {
                    Text(
                        text = "Laptop Xiaomi",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.sharedElement(
                            sharedContentState = rememberSharedContentState(key = "text"),
                            animatedVisibilityScope = animateVisibilityScope,
                            boundsTransform = textBoundsTransform,

                        )
                    )
                    Text(

                        text = "At vero eos et accusamus et iusto odio dignissimos ducimus qui blanditiis praesentium voluptatum deleniti atque corrupti quos dolores et quas molestias excepturi sint occaecati cupiditate non provident, similique sunt in culpa qui officia deserunt mollitia animi, id est laborum et dolorum fuga. Et harum quidem rerum facilis est et expedita distinctio. Nam libero tempore, cum soluta nobis est eligendi optio cumque nihil impedit quo minus id quod maxime placeat facere possimus, omnis voluptas assumenda est, omnis dolor repellendus.",
                      //  modifier = Modifier.skipToLookaheadSize()

                    )
                }
            }
        }

    }

}


@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun DetailContent(
    onBackClick: () -> Unit,
    sharedTransitionScope: SharedTransitionScope,
    animateVisibilityScope: AnimatedVisibilityScope,
    modifier: Modifier = Modifier

) {




    with(sharedTransitionScope) {
        Column(
            modifier = modifier
                .padding(16.dp)
                .background(Color.Green)
                .sharedBounds(
                    sharedContentState = rememberSharedContentState(key = "bounds"),
                    animatedVisibilityScope = animateVisibilityScope,
                    enter = fadeIn(),
                    exit = fadeOut(),
                    resizeMode = SharedTransitionScope.ResizeMode.ScaleToBounds(),
                    placeHolderSize = SharedTransitionScope.PlaceHolderSize.animatedSize
                ),
            horizontalAlignment = Alignment.CenterHorizontally

        ) {
            with(sharedTransitionScope) {
                Image(
                    painter = painterResource(R.drawable.laptop),
                    modifier = Modifier
                        .sharedElement(
                            sharedContentState = rememberSharedContentState(key = "image"),
                            animatedVisibilityScope = animateVisibilityScope,

                            )
                        .size(200.dp),
                    contentScale = ContentScale.Crop,
                    contentDescription = ""
                )

                Text(
                    text = "Laptop Xiaomi",
                    modifier = Modifier.sharedElement(
                        sharedContentState = rememberSharedContentState(key = "text"),
                        animatedVisibilityScope = animateVisibilityScope,
                        //boundsTransform = textBoundsTransform
                    ),
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "At vero eos et accusamus et iusto odio dignissimos ducimus qui blanditiis praesentium voluptatum deleniti atque corrupti quos dolores et quas molestias excepturi sint occaecati cupiditate non provident, similique sunt in culpa qui officia deserunt mollitia animi, id est laborum et dolorum fuga. Et harum quidem rerum facilis est et expedita distinctio. Nam libero tempore, cum soluta nobis est eligendi optio cumque nihil impedit quo minus id quod maxime placeat facere possimus, omnis voluptas assumenda est, omnis dolor repellendus.",


                )
            }

            Spacer(modifier = Modifier.height(24.dp))
            FloatingActionButton(
                onClick = { onBackClick() },
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = ""

                )
            }
        }
    }
}

val LocalNavAnimatedVisibilityScope = compositionLocalOf<AnimatedVisibilityScope?> { null }

@OptIn(ExperimentalSharedTransitionApi::class)
val LocalSharedTransitionScope = compositionLocalOf<SharedTransitionScope?> { null }

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
private fun SharedElementScope_CompositionLocal() {
    // An example of how to use composition locals to pass around the shared transition scope, far down your UI tree.
    // ...
    var state by remember { mutableStateOf(false) }
    SharedTransitionLayout {
        CompositionLocalProvider(
            LocalSharedTransitionScope provides this
        ) {
            // This could also be your top-level NavHost as this provides an AnimatedContentScope
            AnimatedContent(state, label = "Top level AnimatedContent") { targetState ->
                CompositionLocalProvider(LocalNavAnimatedVisibilityScope provides this) {
                    // Now we can access the scopes in any nested composables as follows:
                    val sharedTransitionScope = LocalSharedTransitionScope.current
                        ?: throw IllegalStateException("No SharedElementScope found")
                    val animatedVisibilityScope = LocalNavAnimatedVisibilityScope.current
                        ?: throw IllegalStateException("No AnimatedVisibility found")

                    if (targetState) {
                    } else {
                    }
                }
                // ...
            }
        }
    }
}




val shapeForSharedElement = RoundedCornerShape(16.dp)

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SharedAnimateVis() {
    var selectedSnack by remember { mutableStateOf<Snack?>(null) }

    SharedTransitionLayout(
        modifier = Modifier.fillMaxSize()
    ) {
        LazyColumn {
            items(snacks) { snack ->
                AnimatedVisibility(
                    visible = selectedSnack != snack,
                    enter = fadeIn() + scaleIn(),
                    exit = fadeOut() + scaleOut(),
                    modifier = Modifier.animateItem()
                ) {
                    Box(
                        modifier = Modifier
                            .sharedBounds(
                                sharedContentState = rememberSharedContentState(key = "${snack.name}-bounds"),
                                animatedVisibilityScope = this,
                                clipInOverlayDuringTransition = OverlayClip(shapeForSharedElement)
                            )

                    ) {
                        SnackContents(
                            snack,
                            modifier = Modifier.sharedElement(
                                sharedContentState = rememberSharedContentState(key = snack.name),
                                animatedVisibilityScope = this@AnimatedVisibility
                            )
                        ) {
                            selectedSnack = snack
                        }
                    }
                }
            }
        }

        SnackEditDetails(
            snack = selectedSnack
        ) {
            selectedSnack = null
        }
    }
}

@Composable
fun SnackContents(
    snack: Snack,
    modifier: Modifier = Modifier,
    onSelectedSnack: () -> Unit
) {
    Column(
        modifier
            .fillMaxWidth()
            .clickable(
                onClick = {onSelectedSnack()}
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(snack.image),
            modifier = Modifier.size(200.dp),
            contentScale = ContentScale.Crop,
            contentDescription = ""
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(snack.name, fontSize = 22.sp)
    }

}


@Composable
fun SnackEditDetails(
    snack: Snack?,
    onConfirmClick: () -> Unit
) {
    if (snack != null) {
        Dialog(onDismissRequest = { onConfirmClick() }) {
            Column {
                Image(
                    painter = painterResource(snack.image),
                    modifier = Modifier.size(200.dp),
                    contentScale = ContentScale.Crop,
                    contentDescription = ""
                )
                Spacer(modifier = Modifier.height(16.dp))
                Text(snack.name, fontSize = 22.sp, color = Color.White)
            }
        }
    }
}


@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun SH() {
    var selectFirst by remember { mutableStateOf(true) }
    val key = remember { Any() }
    SharedTransitionLayout(
        Modifier
            .fillMaxSize()
            .padding(10.dp)
            .clickable {
                selectFirst = !selectFirst
            }
    ) {
        AnimatedContent(targetState = selectFirst, label = "AnimatedContent") { targetState ->
            if (targetState) {
                Box(
                    Modifier
                        .padding(12.dp)
                        .sharedBounds(
                            rememberSharedContentState(key = key),
                            animatedVisibilityScope = this@AnimatedContent
                        )
                        .border(2.dp, Color.Red)
                ) {
                    Text(
                        "Hello",
                        fontSize = 20.sp
                    )
                }
            } else {
                Box(
                    Modifier
                        .offset(180.dp, 180.dp)
                        .sharedBounds(
                            rememberSharedContentState(
                                key = key,
                            ),
                            animatedVisibilityScope = this@AnimatedContent
                        )
                        .border(2.dp, Color.Red)
                        // This padding is placed after sharedBounds, but it doesn't match the
                        // other shared elements modifier order, resulting in visual jumps
                        .padding(12.dp)

                ) {
                    Text(
                        "Hello",
                        fontSize = 36.sp
                    )
                }
            }
        }
    }
}


@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun CustomSharedElements() {
    var selectFirst by remember { mutableStateOf(true) }
    val key = remember { Any() }

    SharedTransitionLayout(
        Modifier
            .fillMaxSize()
            .padding(10.dp)
            .clickable {
                selectFirst = !selectFirst
            }
    ) {
        Box(
            Modifier
                .sharedElementWithCallerManagedVisibility(
                    rememberSharedContentState(key = key),
                    !selectFirst
                )
                .background(Color.Red)
                .size(100.dp)
        ) {
            Text(if (!selectFirst) "false" else "true", color = Color.White)
        }
        Box(
            Modifier
                .offset(180.dp, 180.dp)
                .sharedElementWithCallerManagedVisibility(
                    rememberSharedContentState(
                        key = key,
                    ),
                    selectFirst
                )
                .alpha(0.5f)
                .background(Color.Blue)
                .size(180.dp)
        ) {
            Text(if (selectFirst) "false" else "true", color = Color.White)
        }
    }
}