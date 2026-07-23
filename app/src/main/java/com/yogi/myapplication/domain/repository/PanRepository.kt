package com.yogi.myapplication.domain.repository

import com.yogi.myapplication.domain.model.PanResponse

interface PanRepository {

    suspend fun verifyPan(
        pan: String,
        dob: String
    ): Result<PanResponse>
}