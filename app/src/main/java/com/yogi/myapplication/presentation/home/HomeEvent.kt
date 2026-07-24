package com.yogi.myapplication.presentation.home

import com.yogi.myapplication.domain.model.HomeMenu

sealed interface HomeEvent {

    data object LoadMenu : HomeEvent

    data class MenuClicked(

        val menu: HomeMenu

    ) : HomeEvent

}