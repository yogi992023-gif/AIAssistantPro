package com.yogi.myapplication.presentation.state

import com.yogi.myapplication.domain.model.PanResponse

sealed class UiState {

    object Idle : UiState()
    object Loading : UiState()
    data class Success(val data: PanResponse) : UiState()
    data class Error(val message: String) : UiState()

}