package com.app.tiktokcompose

import android.app.Application
import com.app.daggervisualizer.di.DaggerKinoComponent
import com.app.daggervisualizer.di.KinoComponent

class TikTokApplication : Application() {

    lateinit var kinoComponent: KinoComponent
        private set

    override fun onCreate() {
        super.onCreate()
        instance = this

        kinoComponent = DaggerKinoComponent.builder().build()
    }

    companion object {
        lateinit var instance: TikTokApplication
            private set
    }
}
