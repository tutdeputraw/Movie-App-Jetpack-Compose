package com.example.moviesapp

import android.app.Application
import android.util.Log
import dagger.hilt.android.HiltAndroidApp
import kotlin.system.exitProcess

@HiltAndroidApp
class MovieApplication : Application(), Thread.UncaughtExceptionHandler {

    override fun onCreate() {
        super.onCreate()
        // Set this class as the default handler for uncaught exceptions
        Thread.setDefaultUncaughtExceptionHandler(this)
    }

    override fun uncaughtException(t: Thread, e: Throwable) {
        Log.e("AppCrash", "Unhandled exception: ", e)
        exitProcess(1)
    }
}