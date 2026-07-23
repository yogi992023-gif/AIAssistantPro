package com.yogi.myapplication.data.repository

import com.yogi.myapplication.domain.model.PanRequest
import com.yogi.myapplication.domain.model.PanResponse
import com.yogi.myapplication.data.remote.ApiService
import com.yogi.myapplication.domain.repository.PanRepository

class PanRepositoryImpl(
    private val apiService: ApiService
) : PanRepository {

    override suspend fun verifyPan(
        pan: String,
        dob: String
    ): Result<PanResponse> {

        return try {

            val response = apiService.verifyPan(
                PanRequest(pan = pan, dob = dob))

            if (response.isSuccessful) {
                Result.success(response.body()!!)
            } else {
                Result.failure(Exception("API Error"))
            }

        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}