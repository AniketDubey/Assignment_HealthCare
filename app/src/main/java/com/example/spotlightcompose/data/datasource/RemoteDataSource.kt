package com.example.spotlightcompose.data.datasource

import com.example.spotlightcompose.data.dto.ScreenItemDTO
import kotlinx.coroutines.flow.Flow

interface RemoteDataSource {
    fun getScreenItemData(): Flow<List<ScreenItemDTO>>
}