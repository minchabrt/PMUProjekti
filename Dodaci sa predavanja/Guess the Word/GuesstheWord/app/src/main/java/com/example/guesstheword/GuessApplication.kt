package com.example.guesstheword

import android.app.Application
import timber.log.Timber

class GuessApplication:Application() {
    override fun onCreate() {
        super.onCreate()
        Timber.plant(Timber.DebugTree())
    }
}