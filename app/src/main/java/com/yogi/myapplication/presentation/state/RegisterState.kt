package com.yogi.myapplication.presentation.state

data class RegisterState (
    val pan: String = "",
    val day: String = "",
    val month: String = "",
    val year: String = "",

    val panError: String? = null,
    val dobError: String? = null,
    var isLoading: Boolean = false,
    val isButtonEnabled: Boolean = false
)