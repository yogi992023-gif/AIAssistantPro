package com.yogi.myapplication.presentation.ui

import android.app.Activity
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.yogi.myapplication.presentation.state.RegisterState
import com.yogi.myapplication.presentation.viewmodel.PanViewModel
import kotlinx.coroutines.delay

@Composable
fun PanScreen(
    navController: NavController,
    viewModel: PanViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val state by viewModel.state.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.toastEvent.collect { message ->
            Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
            delay(2000)
                (context as? Activity)?.finish()
        }
    }

    PanContent( 
        state = state,
        onPanChange = { viewModel.onPanChange(it) },
        onDayChange = { viewModel.onDayChange(it) },
        onMonthChange = { viewModel.onMonthChange(it) },
        onYearChange = { viewModel.onYearChange(it) },
        onSubmit = { viewModel.verifyPan() },
        onNoPanClick = { (context as? Activity)?.finish() }
    )
}

@Composable
fun PanContent(
    state: RegisterState,
    onPanChange: (String) -> Unit,
    onDayChange: (String) -> Unit,
    onMonthChange: (String) -> Unit,
    onYearChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onNoPanClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {

        Spacer(modifier = Modifier.height(30.dp))

        Text(
            text = "Jetpack Compose",
            color = Color(0xFF6C43D9),
            fontSize = 40.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "First of the few steps to set you up with a Bank Account",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = "PAN NUMBER",
            fontSize = 12.sp,
            color = Color.Gray
        )

        OutlinedTextField(
            value = state.pan,
            onValueChange = {
                onPanChange(it)
            },
            modifier = Modifier.fillMaxWidth(),
            isError = state.panError != null,
            singleLine = true
        )

        state.panError?.let {
            Text(
                text = it,
                color = Color.Red,
                fontSize = 12.sp
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "BIRTHDATE",
            fontSize = 12.sp,
            color = Color.Gray
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {

            OutlinedTextField(
                value = state.day,
                onValueChange = {
                    if (it.length <= 2)
                        onDayChange(it)
                },
                modifier = Modifier.weight(1f),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )

            OutlinedTextField(
                value = state.month,
                onValueChange = {
                    if (it.length <= 2)
                        onMonthChange(it)
                },
                modifier = Modifier.weight(1f),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )

            OutlinedTextField(
                value = state.year,
                onValueChange = {
                    if (it.length <= 4)
                        onYearChange(it)
                },
                modifier = Modifier.weight(1f),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number
                )
            )
        }

        state.dobError?.let {
            Text(
                text = it,
                color = Color.Red,
                fontSize = 12.sp
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = {
                onSubmit()
            },
            enabled = state.isButtonEnabled && !state.isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .height(55.dp)
        ) {
            if (state.isLoading) {
                CircularProgressIndicator(
                    color = Color.White,
                    modifier = Modifier.size(24.dp),
                    strokeWidth = 2.dp
                )
            } else {
                Text("NEXT")
            }
        }

        TextButton(
            onClick = onNoPanClick,
            modifier = Modifier.fillMaxWidth()
        ) {

            Text("I don't have a PAN")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PanPreview() {
    PanContent(
        state = RegisterState(
            pan = "ABCDE1234F",
            day = "01",
            month = "01",
            year = "1990",
            isButtonEnabled = true
        ),
        onPanChange = {},
        onDayChange = {},
        onMonthChange = {},
        onYearChange = {},
        onSubmit = {},
        onNoPanClick = {}
    )
}
