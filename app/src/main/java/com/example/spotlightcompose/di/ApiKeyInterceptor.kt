package com.example.spotlightcompose.di

import com.example.spotlightcompose.utils.NetworkConstants
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response

class ApiKeyInterceptor : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val accessToken = "" // ACCESS TOKEN

        val request: Request = chain.request()
            .newBuilder()
            .addHeader(
                NetworkConstants.AUTHORIAZTION,
                NetworkConstants.BASIC_AUTHORIAZTION + accessToken
            )
            .build()

        return chain.proceed(request)
    }
}