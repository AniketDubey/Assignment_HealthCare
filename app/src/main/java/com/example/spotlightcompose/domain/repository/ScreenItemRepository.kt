package com.example.spotlightcompose.domain.repository

import com.example.spotlightcompose.data.dto.ScreenItemDTO
import kotlinx.coroutines.flow.Flow

interface ScreenItemRepository {
    fun getScreenItemData(): Flow<List<ScreenItemDTO>>
}