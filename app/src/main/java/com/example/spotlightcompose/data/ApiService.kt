package com.example.spotlightcompose.data

import com.example.spotlightcompose.data.dto.ScreenItemDTO
import com.example.spotlightcompose.utils.APIConstants
import com.example.spotlightcompose.utils.NetworkConstants
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {

    @GET(APIConstants.GETALLITEMS)
    suspend fun getScreenItemData(): Response<List<ScreenItemDTO>>
}