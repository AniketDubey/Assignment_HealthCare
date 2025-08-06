package com.example.spotlightcompose.presentation.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.spotlightcompose.R
import com.example.spotlightcompose.presentation.components.AnimatedButton
import com.example.spotlightcompose.presentation.components.AnimatedDotsIndicator
import com.example.spotlightcompose.presentation.components.CircularImageSwitcher
import com.example.spotlightcompose.presentation.components.CurvedTextItem
import com.example.spotlightcompose.presentation.components.EnlargedImage
import com.example.spotlightcompose.presentation.entities.clickevent.ClickEvent
import com.example.spotlightcompose.presentation.viewmodel.OnboardingViewModel

@Composable
fun InitialScreen(viewModel: OnboardingViewModel, modifier: Modifier) {
    val pagerState = viewModel.pagerIndexState.collectAsStateWithLifecycle()
    Box {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(
                    viewModel.onboardingPages[pagerState.value].screenColor
                ),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.padding(24.dp)
            ) {
                EnlargedImage(viewModel)
                Spacer(modifier = Modifier.height(24.dp))
                Text(
                    viewModel.onboardingPages[pagerState.value].title,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    viewModel.onboardingPages[pagerState.value].description,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        color = Color.White
                    ),
                    textAlign = TextAlign.Center
                )
            }
        }
        Image(
            painter = painterResource(R.drawable.ic_btn_back),
            contentDescription = stringResource(R.string.back_button),
            modifier = Modifier
                .size(40.dp)
                .align(Alignment.TopStart)
                .padding(top = 13.dp, start = 13.dp)
                .clickable {
                    viewModel.onClickEvent(ClickEvent.OnBackwardButtonClick)
                }
        )
        CurvedTextItem()
        if (pagerState.value < viewModel.onboardingPages.lastIndex) {
            CircularImageSwitcher(
                currentIndex = pagerState.value + 1,
                images = viewModel.onboardingPages.map { it.imageRes },
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 18.dp, bottom = 350.dp)
                    .size(80.dp)
            )
        }
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
        ) {
            AnimatedDotsIndicator(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp),
                viewModel = viewModel
            )
            AnimatedButton(viewModel)
        }
    }
}