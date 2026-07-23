package com.yogi.myapplication.presentation.root

data class RootUiState(
    val loading: Boolean = true,
    val isRooted: Boolean = false,
    val message: String = ""
)
