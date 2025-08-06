package com.example.spotlightcompose.domain.usecase

import com.example.spotlightcompose.data.dto.toDomain
import com.example.spotlightcompose.domain.repository.ScreenItemRepository
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class ScreenItemDataUseCase @Inject constructor(
    private val screenItemRepository: ScreenItemRepository
) {
    fun getScreenItemData() = flow {
        screenItemRepository.getScreenItemData().collect { screenItemResponse ->
            val screenItemData = screenItemResponse.map { it.toDomain() }
            emit(screenItemData)
        }
    }
}