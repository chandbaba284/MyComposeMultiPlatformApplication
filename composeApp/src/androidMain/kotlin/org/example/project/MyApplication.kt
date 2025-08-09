package org.example.project

import android.app.Application
import org.example.project.di.KoinHelper
import org.example.project.expect.appContext


class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        appContext = this
        KoinHelper.initKoin()
    }
}