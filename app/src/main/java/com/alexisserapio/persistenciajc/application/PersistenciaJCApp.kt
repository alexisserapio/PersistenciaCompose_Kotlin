package com.alexisserapio.persistenciajc.application

import android.app.Application
import com.alexisserapio.persistenciajc.sharedPreferences.SpHelper

class PersistenciaJCApp: Application(){
    override fun onCreate() {
        super.onCreate()
        SpHelper.init(this)
    }
}