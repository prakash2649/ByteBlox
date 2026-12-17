package com.byteblox.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        UserEntity::class,
        LessonProgressEntity::class,
        BadgeEntity::class,
        DailyChallengeEntity::class,
        PlaygroundScriptEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class ByteBloxDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun progressDao(): ProgressDao

    companion object {
        @Volatile
        private var INSTANCE: ByteBloxDatabase? = null

        fun getInstance(context: Context): ByteBloxDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    ByteBloxDatabase::class.java,
                    "byteblox_local.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
