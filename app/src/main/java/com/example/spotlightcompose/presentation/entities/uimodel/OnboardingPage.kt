package com.example.spotlightcompose.presentation.entities.uimodel

import androidx.compose.ui.graphics.Color

data class OnboardingPage(
    val title: String,
    val description: String,
    val imageRes: Int,
    val screenColor: Color
)