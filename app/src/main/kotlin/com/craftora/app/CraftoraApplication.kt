package com.craftora.app

import android.app.Application
import com.craftora.app.data.CraftoraAppContainer

/**
 * Application entry point for Craftora hosting the Room database and repositories.
 */
class CraftoraApplication : Application() {
    lateinit var container: CraftoraAppContainer
        private set

    override fun onCreate() {
        super.onCreate()
        container = CraftoraAppContainer(this)
    }
}
