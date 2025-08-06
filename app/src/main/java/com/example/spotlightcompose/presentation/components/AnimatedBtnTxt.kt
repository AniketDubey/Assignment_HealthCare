package com.example.spotlightcompose.presentation.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.spotlightcompose.R
import com.example.spotlightcompose.presentation.viewmodel.OnboardingViewModel

@Composable
fun AnimatedBtnTxt(viewModel: OnboardingViewModel) {
    val pagerState = viewModel.pagerIndexState.collectAsStateWithLifecycle()
    Text(
        text = if (pagerState.value != viewModel.onboardingPages.lastIndex) stringResource(R.string.next) else stringResource(
            R.string.go
        ),
        color = Color.Black,
        fontWeight = FontWeight.Bold,
    )
}