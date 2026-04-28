package com.example.inventory_app.db

import android.content.Context
import android.provider.CalendarContract
import android.service.autofill.UserData
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
@Database(entities=[Product::class],version=1,exportSchema=false)
abstract class Inventory_DB: RoomDatabase() {
    abstract  fun productDao(): Product_DAO

    companion object {
        @Volatile
        private var INSTANCE: Inventory_DB? = null

        fun getDatabase(context: Context): Inventory_DB {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    Inventory_DB::class.java,
                    "inventory_db"
                )
                    .fallbackToDestructiveMigration() // tránh crash khi đổi schema
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}