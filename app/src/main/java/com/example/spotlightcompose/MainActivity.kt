package com.example.spotlightcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.spotlightcompose.presentation.screen.InitialScreen
import com.example.spotlightcompose.presentation.viewmodel.OnboardingViewModel
import com.example.spotlightcompose.ui.theme.SpotlightComposeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SpotlightComposeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val viewModel = hiltViewModel<OnboardingViewModel>()
                    InitialScreen(viewModel, modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
