package com.example.spotlightcompose.presentation.entities.clickevent

sealed class ClickEvent {
    data object OnForwardButtonClick: ClickEvent()
    data object OnBackwardButtonClick: ClickEvent()
}