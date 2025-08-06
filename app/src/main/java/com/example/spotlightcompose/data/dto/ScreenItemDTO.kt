package com.example.spotlightcompose.data.dto

import com.example.spotlightcompose.presentation.entities.uimodel.ScreenItem

data class ScreenItemDTO(
    val title: String?,
    val description: String?,
    val imageRes: String?,
    val screenColor: String?,
)

fun ScreenItemDTO.toDomain() = ScreenItem(
    title = this.title ?: "",
    description = this.description ?: "",
    imageRes = this.imageRes ?: "",
    screenColor = this.screenColor ?: ""
)
