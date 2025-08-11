package com.example.sampleappsflyer

import android.app.Application
import com.appsflyer.AFLogger
import com.appsflyer.AppsFlyerLib
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MainApplication : Application() {

    companion object {

        var appsFlyerInstance: AppsFlyerLib? = null
    }

    override fun onCreate() {
        super.onCreate()

        GlobalScope.launch {
            delay(2000) // simulate the network delay of fetching of SourceConfig
            appsFlyerInstance = AppsFlyerLib.getInstance()
            appsFlyerInstance?.setDebugLog(true)
            appsFlyerInstance?.init("<YOUR_DEV_KEY>", null, this@MainApplication)
            appsFlyerInstance?.setLogLevel(AFLogger.LogLevel.VERBOSE)
            appsFlyerInstance?.start(this@MainApplication)
        }
    }
}
