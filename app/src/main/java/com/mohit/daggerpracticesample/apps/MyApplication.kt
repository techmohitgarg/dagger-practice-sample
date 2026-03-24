package com.mohit.daggerpracticesample.apps

import android.app.Application

/**
 * @author Mohit Garg <mohit.garg@lenskart.in>
 * @version 1.0.0 , 23/03/26
 * @since 1.0.0
 */

class MyApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        // Dagger%COMPONENT_NAME%
        val appComponent = DaggerApplicationComponent.create()
    }
}