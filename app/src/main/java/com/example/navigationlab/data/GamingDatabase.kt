package com.example.navigationlab.data
import android.content.Context
import androidx.room3.*
import androidx.sqlite.driver.AndroidSQLiteDriver
@Database(entities = [GameEntity::class, PlayerEntity::class], version = 1)
abstract class GamingDatabase : RoomDatabase() {
    abstract fun dao(): GamingDao
    companion object {
        @Volatile private var instance: GamingDatabase? = null
        fun get(context: Context): GamingDatabase = instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder<GamingDatabase>(context.applicationContext, "gaming.db")
                .setDriver(AndroidSQLiteDriver()).build().also { instance = it }
        }
    }
}
