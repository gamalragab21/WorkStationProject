package net.workSation.workstationexampleapp.app

import android.app.Application
import net.workSation.workstationexampleapp.app.di.presentationDIModule
import net.worksation.core.app.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext

class BaseApp : Application() {

    override fun onCreate() {
        super.onCreate()
        if (GlobalContext.getOrNull() == null) {
            initKoin {
                androidLogger()
                androidContext(applicationContext)
                modules(
                    listOf(
                        presentationDIModule
                    )
                )
            }
        }
    }
}