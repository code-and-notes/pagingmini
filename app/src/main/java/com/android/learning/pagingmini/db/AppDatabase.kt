package com.android.learning.pagingmini.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.android.learning.pagingmini.db.dao.ProductDao
import com.android.learning.pagingmini.db.dao.RemoteDao
import com.android.learning.pagingmini.db.entity.ProductDTO
import com.android.learning.pagingmini.db.entity.RemoteDTO

@Database(entities = [ProductDTO::class, RemoteDTO::class], version = 1)
abstract class AppDatabase: RoomDatabase() {

    abstract fun providesProductDAO(): ProductDao
    abstract fun providesRemoteDAO(): RemoteDao
}