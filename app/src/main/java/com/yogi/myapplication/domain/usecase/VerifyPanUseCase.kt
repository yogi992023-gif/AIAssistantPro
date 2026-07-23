package com.yogi.myapplication.domain.usecase

import com.yogi.myapplication.domain.repository.PanRepository

class VerifyPanUseCase(private val repository: PanRepository) {

    suspend operator fun invoke(pan: String, dob: String) = repository.verifyPan(pan, dob)
}