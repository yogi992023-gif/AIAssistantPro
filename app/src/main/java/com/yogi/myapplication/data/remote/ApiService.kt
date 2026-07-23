package com.yogi.myapplication.data.remote

import com.yogi.myapplication.domain.model.PanRequest
import com.yogi.myapplication.domain.model.PanResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("posts/add")
    suspend fun verifyPan(@Body request: PanRequest): Response<PanResponse>
}