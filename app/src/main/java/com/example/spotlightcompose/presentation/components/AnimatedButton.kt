package com.example.spotlightcompose.presentation.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.airbnb.lottie.compose.LottieCompositionSpec
import com.airbnb.lottie.compose.rememberLottieComposition
import com.example.spotlightcompose.R
import com.example.spotlightcompose.presentation.entities.clickevent.ClickEvent
import com.example.spotlightcompose.presentation.viewmodel.OnboardingViewModel

@Composable
fun AnimatedButton(viewModel: OnboardingViewModel) {
    var playAnimation by remember { mutableStateOf(false) }

    val composition by rememberLottieComposition(
        spec = LottieCompositionSpec.RawRes(R.raw.btn_animation)
    )
    Button(
        onClick = {
            playAnimation = true
            viewModel.onClickEvent(ClickEvent.OnForwardButtonClick)
        },
        modifier = Modifier
            .padding(24.dp)
            .fillMaxWidth()
            .height(50.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(containerColor = Color.White)
    ) {
        Box {
            /*LottieAnimation(
                composition = composition,
                progress = { progress },
                modifier = Modifier.align(Alignment.Center)
            )*/
            AnimatedBtnTxt(viewModel)
        }
    }
}