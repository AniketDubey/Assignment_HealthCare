package com.example.spotlightcompose.presentation.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.spotlightcompose.R

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun CircularImageSwitcher(
    currentIndex: Int,
    images: List<Int>,
    modifier: Modifier = Modifier,
    imageSize: Dp = 120.dp
) {
    AnimatedContent(
        targetState = currentIndex,
        transitionSpec = {
            (fadeIn(animationSpec = tween(300)) +
                            scaleIn(initialScale = 0.8f, animationSpec = tween(300))).togetherWith(
                fadeOut(animationSpec = tween(300)) +
                                    scaleOut(targetScale = 0.8f, animationSpec = tween(300))
            )

        },
        modifier = modifier
    ) { index ->
        Image(
            painter = painterResource(images[index]),
            contentDescription = stringResource(R.string.screen_image),
            contentScale = ContentScale.Crop,
            modifier = Modifier
                .size(imageSize)
                .clip(CircleShape)
        )
    }
}