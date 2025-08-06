package com.example.spotlightcompose.presentation.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.spotlightcompose.R
import com.example.spotlightcompose.presentation.viewmodel.OnboardingViewModel

@Composable
fun EnlargedImage(viewModel: OnboardingViewModel) {
    val infiniteTransition = rememberInfiniteTransition()
    val angle by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        )
    )
    Box {
        val pagerState = viewModel.pagerIndexState.collectAsStateWithLifecycle()
        if (pagerState.value > 0) {
            Image(
                painter = painterResource(R.drawable.image_bg),
                contentDescription = null,
                modifier = Modifier
                    .size(310.dp)
                    .graphicsLayer {
                        rotationZ = angle
                    },
                contentScale = ContentScale.Crop
            )
        }
        CircularImageSwitcher(
            currentIndex = pagerState.value,
            images = viewModel.onboardingPages.map { it.imageRes },
            modifier = Modifier.size(310.dp)
        )
    }
}