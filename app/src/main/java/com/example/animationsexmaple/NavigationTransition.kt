package com.example.animationsexmaple

import androidx.compose.animation.AnimatedContentScope
import androidx.compose.animation.ExperimentalSharedTransitionApi
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.animation.SharedTransitionScope
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.animationsexmaple.utils.Data.snacks
import com.example.animationsexmaple.utils.Snack

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun NavigationTransition() {
    SharedTransitionLayout {
        val navController = rememberNavController()
        NavHost(
            navController = navController,
            startDestination = "Home"
        ) {
            composable("Home") {
                HomeScreen(
                    this@SharedTransitionLayout,
                    this@composable
                ) {
                    navController.navigate("Detail/${it}")
                }
            }
            composable(
                "Detail/{item}", arguments = listOf(
                    navArgument("item") { type = NavType.IntType }
                )) { navBackStackEntry ->
                val item = navBackStackEntry.arguments?.getInt("item") ?: 0
                val snack = snacks[item]
                DetailScreen(
                    item,
                    snack,
                    this@SharedTransitionLayout,
                    this@composable

                ) {
                    navController.navigate("Home")
                }
            }

        }
    }
}


@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun HomeScreen(
    sharedTransitionScope: SharedTransitionScope,
    animatedContentScope: AnimatedContentScope,
    onNavigate: (Int) -> Unit
) {

    with(sharedTransitionScope) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            itemsIndexed(snacks) { index, snack ->
                Row(
                    modifier = Modifier.clickable {
                        onNavigate(index)
                    }
                ) {

                    Spacer(modifier = Modifier.width(8.dp))
                    with(animatedContentScope) {
                        Image(
                            painter = painterResource(snack.image),
                            contentDescription = "",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .sharedElement(
                                    sharedContentState = sharedTransitionScope.rememberSharedContentState(
                                        key = "image-${snack.name}"
                                    ),
                                    animatedVisibilityScope = animatedContentScope
                                )
                                .size(200.dp)
                                .aspectRatio(1f)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text(
                            text = snack.name,
                            fontSize = 22.sp,
                            modifier = Modifier.sharedElement(
                                sharedTransitionScope.rememberSharedContentState(key = "text-${snack.name}"),
                                animatedVisibilityScope = animatedContentScope,
                            )
                        )
                    }
                }

            }
        }
    }
}

@OptIn(ExperimentalSharedTransitionApi::class)
@Composable
fun DetailScreen(
    item: Int,
    snack: Snack,
    sharedTransitionScope: SharedTransitionScope,
    animatedContentScope: AnimatedContentScope,
    onBackPressed: () -> Unit

) {


    with(sharedTransitionScope) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .clickable(onClick = { onBackPressed() })
        ) {

            Image(
                painterResource(id = snack.image),
                contentDescription = "image",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .sharedElement(
                        sharedTransitionScope.rememberSharedContentState(key = "image-${snack.name}"),
                        animatedVisibilityScope = animatedContentScope,
                    )
                    .aspectRatio(1f)
                    .fillMaxWidth()
            )
            Text(
                snack.name, fontSize = 18.sp,
                modifier =
                    Modifier
                        .sharedElement(
                            sharedTransitionScope.rememberSharedContentState(key = "text-${snack.name}"),
                            animatedVisibilityScope = animatedContentScope
                        )
                        .fillMaxWidth()
            )
        }
    }
}