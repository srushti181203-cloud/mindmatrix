package com.budakattu.sante

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import org.osmdroid.config.Configuration

@HiltAndroidApp
class BudakattuApp : Application() {
    override fun onCreate() {
        super.onCreate()
        // OSMDroid configuration
        Configuration.getInstance().userAgentValue = packageName
    }
}
