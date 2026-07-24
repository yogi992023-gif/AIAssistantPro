package com.yogi.myapplication.data.repository

import com.yogi.myapplication.domain.model.HomeMenu
import com.yogi.myapplication.domain.repository.HomeRepository

class HomeRepositoryImpl : HomeRepository {

    override suspend fun getMenus(): List<HomeMenu> {

        return listOf(

            HomeMenu(
                1,
                "Chat AI",
                "chat"
            ),

            HomeMenu(
                2,
                "Camera AI",
                "camera"
            ),

            HomeMenu(
                3,
                "OCR Scanner",
                "ocr"
            ),

            HomeMenu(
                4,
                "PDF Summary",
                "pdf"
            ),

            HomeMenu(
                5,
                "Voice Assistant",
                "voice"
            ),

            HomeMenu(
                6,
                "History",
                "history"
            ),

            HomeMenu(
                7,
                "Settings",
                "settings"
            )

        )
    }
}