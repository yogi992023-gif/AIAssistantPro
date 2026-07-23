package com.yogi.greetingsdk.detector

import android.os.Build
import java.io.File

class RootDetector {

    fun isDeviceRooted(): Boolean {

        return checkBuildTags() ||
                checkRootFiles() ||
                checkSuBinary()
    }

    /**
     * Check Test Keys
     */
    private fun checkBuildTags(): Boolean {

        return Build.TAGS?.contains("test-keys") == true
    }

    /**
     * Check Common Root Files
     */
    private fun checkRootFiles(): Boolean {

        val paths = arrayOf(

            "/system/app/Superuser.apk",

            "/system/xbin/su",

            "/system/bin/su",

            "/sbin/su",

            "/system/sd/xbin/su",

            "/system/bin/failsafe/su",

            "/data/local/su",

            "/data/local/bin/su",

            "/data/local/xbin/su",

            "/su/bin/su",

            "/system/etc/init.d/99SuperSUDaemon",

            "/system/usr/we-need-root/su",

            "/cache/su",

            "/data/su"

        )

        return paths.any { File(it).exists() }
    }

    /**
     * Execute "which su"
     */
    private fun checkSuBinary(): Boolean {

        return try {

            val process = Runtime.getRuntime()
                .exec(arrayOf("/system/xbin/which", "su"))

            process.inputStream.bufferedReader()
                .readLine() != null

        } catch (e: Exception) {

            false
        }
    }
}