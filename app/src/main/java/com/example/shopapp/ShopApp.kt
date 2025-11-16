package com.example.shopapp

import android.app.Application
import androidx.room.Room
import com.example.shopapp.data.local.AppDatabase

class ShopApp : Application() {
    companion object {
        lateinit var database: AppDatabase
            private set
    }

    override fun onCreate() {
        super.onCreate()
        database = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "shop-db"
        ).fallbackToDestructiveMigration().build()
    }
}
