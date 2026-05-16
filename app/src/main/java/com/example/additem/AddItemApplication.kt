package com.example.additem

import android.app.Application
import com.example.additem.data.AppContainer
import com.example.additem.data.AppDataContainer

class AddItemApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = AppDataContainer(this)
    }
}
