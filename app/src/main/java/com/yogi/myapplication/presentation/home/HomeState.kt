package com.yogi.myapplication.presentation.home

import com.yogi.myapplication.domain.model.HomeMenu

data class HomeState(

    val isLoading: Boolean = false,

    val menus: List<HomeMenu> = emptyList(),

    val error: String? = null
)