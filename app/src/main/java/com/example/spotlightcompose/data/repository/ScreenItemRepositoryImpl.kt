package com.example.spotlightcompose.data.repository

import com.example.spotlightcompose.data.datasource.RemoteDataSource
import com.example.spotlightcompose.data.dto.ScreenItemDTO
import com.example.spotlightcompose.domain.repository.ScreenItemRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ScreenItemRepositoryImpl @Inject constructor(
    private val remoteDataSource: RemoteDataSource,
) : ScreenItemRepository {
    override fun getScreenItemData(): Flow<List<ScreenItemDTO>> {
        return remoteDataSource.getScreenItemData()
    }
}