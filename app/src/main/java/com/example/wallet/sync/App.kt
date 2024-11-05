package com.example.wallet.sync

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("wallet-offline-queue", "engine ready=$ok ($message)") }
    }
}
