package com.yogi.myapplication

import android.annotation.SuppressLint
import android.app.Activity
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import kotlinx.coroutines.delay
import com.yogi.myapplication.presentation.viewmodel.RootViewModel
import kotlin.system.exitProcess

@SuppressLint("ContextCastToActivity")
@Composable
fun SplashScreen(
    navController: NavController,
    viewModel: RootViewModel = hiltViewModel()
) {

    val state by viewModel.uiState.collectAsState()
    val activity = LocalContext.current as Activity
    var showDialog by remember { mutableStateOf(false) }
    var isTimerFinished by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        delay(4000) // 5 seconds splash
        isTimerFinished = true
    }

    LaunchedEffect(isTimerFinished, state.loading) {
        if (isTimerFinished && !state.loading) {
            if (state.isRooted) {
                showDialog = true
            } else {
                navController.navigate("Collaborate_Screen") {
                    popUpTo("Splash_Screen") { inclusive = true }
                }
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.applogo),
                contentDescription = "",
                modifier = Modifier
                    .height(250.dp)
                    .width(350.dp)
            )
            Text(
                text = "AI Assistant Pro Loading...",
                modifier = Modifier.padding(top = 15.dp)
            )
        }
    }
    /*Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        if (state.loading || !isTimerFinished) {
            CircularProgressIndicator(
                color = Color(0xFF6C43D9)
            )
        }
    }*/

    if (showDialog) {
        AlertDialog(
            onDismissRequest = {},
            title = { Text("Security Alert") },
            text = { Text(state.message) },
            confirmButton = {
                Button(
                    onClick = {
                        activity.finishAffinity()
                        exitProcess(0)
                    }
                ) {
                    Text("Exit")
                }
            }
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    SplashScreen(navController = rememberNavController())
}
