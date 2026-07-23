package com.yogi.greetingsdk

import com.yogi.greetingsdk.detector.RootDetector
import com.yogi.greetingsdk.model.RiskLevel
import com.yogi.greetingsdk.model.RootResult

class SecureDeviceSDK {

    private val detector = RootDetector()

    fun checkRoot(): RootResult {

        val rooted = detector.isDeviceRooted()
        println("Device is root status : $rooted")
        return RootResult(

            isRooted = rooted,

            riskLevel = if (rooted)
                RiskLevel.HIGH
            else
                RiskLevel.LOW,

            message = if (rooted)
                "Device is Rooted"
            else
                "Device is Safe"

        )
    }
}