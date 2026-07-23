package com.yogi.myapplication.presentation.viewmodel

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.yogi.myapplication.domain.usecase.VerifyPanUseCase
import com.yogi.myapplication.presentation.state.RegisterState
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.time.LocalDate

@HiltViewModel
class PanViewModel @Inject constructor(
    private val verifyPanUseCase: VerifyPanUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(RegisterState())
    val state = _uiState.asStateFlow()

    private val _toastEvent = MutableSharedFlow<String>()
    val toastEvent = _toastEvent.asSharedFlow()

    private val panRegex = Regex("[A-Z]{5}[0-9]{4}[A-Z]")

    fun onPanChange(value: String) {

        _uiState.update {
            it.copy(
                pan = value.uppercase()
            )
        }

        validate()
    }

    fun onDayChange(value: String) {
        _uiState.update { it.copy(day = value) }
        validate()
    }

    fun onMonthChange(value: String) {
        _uiState.update { it.copy(month = value) }
        validate()
    }

    fun onYearChange(value: String) {
        _uiState.update { it.copy(year = value) }
        validate()
    }

    private fun validate() {

        val state = _uiState.value

        val isPanValid =
            panRegex.matches(state.pan)

        val isDobValid = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            validateDob(
                state.day,
                state.month,
                state.year
            )
        } else {
            // Simple fallback for older APIs if needed, or just return true/false based on format
            state.day.length == 2 && state.month.length == 2 && state.year.length == 4
        }

        _uiState.update {

            it.copy(
                panError =
                    if (!isPanValid && state.pan.isNotEmpty())
                        "Please enter valid PAN number"
                    else null,

                dobError =
                    if (!isDobValid &&
                        (state.day.isNotEmpty()
                                || state.month.isNotEmpty()
                                || state.year.isNotEmpty())
                    )
                        "Please enter valid birthdate"
                    else null,

                isButtonEnabled =
                    isPanValid && isDobValid
            )
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    private fun validateDob(
        day: String,
        month: String,
        year: String
    ): Boolean {

        return try {

            if (day.length != 2 ||
                month.length != 2 ||
                year.length != 4
            ) return false

            LocalDate.of(
                year.toInt(),
                month.toInt(),
                day.toInt()
            )

            true

        } catch (e: Exception) {
            false
        }
    }

    fun verifyPan() {
        val currentState = _uiState.value
        val dob = "${currentState.day}-${currentState.month}-${currentState.year}"

        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            try {
                val result = verifyPanUseCase(currentState.pan, dob)
                result.onSuccess {
                    _toastEvent.emit("Details Submitted Successfully")
                }.onFailure {
                    _toastEvent.emit(it.message ?: "Verification Failed")
                }
            } catch (e: Exception) {
                _toastEvent.emit(e.message ?: "An error occurred")
            } finally {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }
}