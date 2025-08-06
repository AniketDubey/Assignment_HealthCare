package com.example.spotlightcompose.presentation.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.spotlightcompose.R
import com.example.spotlightcompose.presentation.viewmodel.OnboardingViewModel

@Composable
fun AnimatedDotsIndicator(viewModel: OnboardingViewModel, modifier: Modifier) {
    val selectedIndex = viewModel.pagerIndexState.collectAsStateWithLifecycle()

    Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
    ) {
        repeat(viewModel.onboardingPages.size) { index ->
            val isSelected = index == selectedIndex.value

            val dotColor by animateColorAsState(
                targetValue = if (isSelected) colorResource(R.color.white) else Color.LightGray,
                animationSpec = tween(durationMillis = 300)
            )

            Box(
                modifier = Modifier
                    .size(width = 8.dp, height = 8.dp)
                    .clip(CircleShape)
                    .background(dotColor)
            )
        }
    }
}
