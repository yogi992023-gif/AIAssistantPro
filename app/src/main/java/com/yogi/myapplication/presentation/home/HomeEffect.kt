package com.yogi.myapplication.presentation.home

sealed interface HomeEffect {

    data class Navigate(

        val route: String

    ) : HomeEffect

    data class ShowToast(

        val message: String

    ) : HomeEffect

}