package com.app.tiktokcompose

import android.app.Application
import app.rive.runtime.kotlin.core.Rive
import com.app.tiktokcompose.di.DaggerKinoComponent
import com.app.tiktokcompose.di.KinoComponent

class TikTokApplication : Application() {

    lateinit var kinoComponent: KinoComponent
        private set

    override fun onCreate() {
        super.onCreate()
        instance = this
        Rive.init(this)

        kinoComponent = DaggerKinoComponent.builder().build()
    }

    companion object {
        lateinit var instance: TikTokApplication
            private set
    }
}
