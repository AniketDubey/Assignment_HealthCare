package com.example.spotlightcompose.data.datasource

import com.example.spotlightcompose.data.ApiService
import com.example.spotlightcompose.data.dto.ScreenItemDTO
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class RemoteDataSourceImpl @Inject constructor(private val api: ApiService) : RemoteDataSource {
    override fun getScreenItemData(): Flow<List<ScreenItemDTO>> {
        return flow {
            //api.getScreenItemData()
            delay(3000)
            listOf(
                ScreenItemDTO(
                    title = "Step Up and Score",
                    description = "Join the Race, Lace Up, and Embrace Health!",
                    imageRes = "R.drawable.drawable_1",
                    screenColor = "Color(0xFF4A2DB6)"
                ),
                ScreenItemDTO(
                    title = "Claim the Throne",
                    description = "Compete with your colleagues for Top Ranks",
                    imageRes = "R.drawable.drawable_2",
                    screenColor = "Color(0xFF4694EF)"
                ),
                ScreenItemDTO(
                    title = "Score Big!!",
                    description = "Victory Unlocks Spectacular Vouchers, Cashbacks, and Beyond",
                    imageRes = "R.drawable.drawable_3",
                    screenColor = "Color(0xFFE54663)"
                )
            )
        }
    }
}