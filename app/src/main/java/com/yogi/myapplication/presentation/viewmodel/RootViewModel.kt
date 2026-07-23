package com.yogi.myapplication.presentation.viewmodel

import androidx.lifecycle.ViewModel
import com.yogi.greetingsdk.SecureDeviceSDK
import com.yogi.myapplication.presentation.root.RootUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

@HiltViewModel
class RootViewModel @Inject constructor() : ViewModel() {

    private val sdk = SecureDeviceSDK()

    private val _uiState = MutableStateFlow(RootUiState())
    val uiState: StateFlow<RootUiState> = _uiState

    init {
        checkRoot()
    }

    private fun checkRoot() {

        val result = sdk.checkRoot()

        _uiState.value = RootUiState(
            loading = false,
            isRooted = result.isRooted,
            message = result.message
        )
    }
}