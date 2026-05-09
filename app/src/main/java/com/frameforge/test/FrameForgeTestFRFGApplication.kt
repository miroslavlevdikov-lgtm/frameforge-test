package com.frameforge.test

import android.app.Application
import com.frameforge.test.di.dataModule
import com.frameforge.test.di.dispatcherModule
import com.frameforge.test.di.viewModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext.startKoin

class FrameForgeTestFRFGApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        val appModules = dataModule + viewModule + dispatcherModule

        startKoin {
            androidLogger()
            androidContext(this@FrameForgeTestFRFGApplication)
            modules(appModules)
        }
    }
}