package com.example.spotlightcompose.presentation.viewmodel

import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.spotlightcompose.R
import com.example.spotlightcompose.domain.usecase.ScreenItemDataUseCase
import com.example.spotlightcompose.presentation.entities.clickevent.ClickEvent
import com.example.spotlightcompose.presentation.entities.uimodel.OnboardingPage
import com.example.spotlightcompose.presentation.entities.uimodel.ScreenItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class OnboardingViewModel @Inject constructor(
    private val screenItemDataUseCase: ScreenItemDataUseCase
) : ViewModel() {

    private val _screenItemListFlow = MutableStateFlow<List<ScreenItem>>(emptyList())
    val screenItemListFlow = _screenItemListFlow.asStateFlow()

    private val _pageIndexState = MutableStateFlow(0)
    val pagerIndexState = _pageIndexState.asStateFlow()

    fun getScreenItemData() {
        viewModelScope.launch {
            withContext(Dispatchers.IO) {
                screenItemDataUseCase.getScreenItemData().collect {
                    _screenItemListFlow.value = it
                }
            }
        }
    }

    fun onClickEvent(onClick: ClickEvent) {
        when (onClick) {
            ClickEvent.OnForwardButtonClick -> {
                updatePageIndex(true)
            }

            ClickEvent.OnBackwardButtonClick -> {
                updatePageIndex()
            }
        }
    }

    private fun updatePageIndex(incrementIndex: Boolean = false) {
        val newIndex = _pageIndexState.value + if (incrementIndex) 1 else -1
        _pageIndexState.value = newIndex.coerceIn(0, onboardingPages.lastIndex)
    }

    val onboardingPages = listOf(
        OnboardingPage(
            title = "Step Up and Score",
            description = "Join the Race, Lace Up, and Embrace Health!",
            imageRes = R.drawable.drawable_1,
            screenColor = Color(0xFF4A2DB6)
        ),
        OnboardingPage(
            title = "Claim the Throne",
            description = "Compete with your colleagues for Top Ranks",
            imageRes = R.drawable.drawable_2,
            screenColor = Color(0xFF4694EF)
        ),
        OnboardingPage(
            title = "Score Big!!",
            description = "Victory Unlocks Spectacular Vouchers, Cashbacks, and Beyond",
            imageRes = R.drawable.drawable_3,
            screenColor = Color(0xFFE54663)
        )
    )
}
