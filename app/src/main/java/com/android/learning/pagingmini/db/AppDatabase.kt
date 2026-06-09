package com.android.learning.pagingmini.db

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [ProductEntity::class, RemoteEntity::class], version = 1)
abstract class AppDatabase: RoomDatabase() {

    abstract fun productDao(): ProductDao

    abstract fun remoteDao(): RemoteDao
}