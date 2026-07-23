package com.yogi.myapplication.domain.repository

import com.yogi.myapplication.domain.model.HomeMenu

interface HomeRepository {

    suspend fun getMenus(): List<HomeMenu>

}