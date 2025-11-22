package com.android.learning.pagingmini.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.android.learning.pagingmini.db.dao.ProductDao
import com.android.learning.pagingmini.db.dao.RemoteKeyDao
import com.android.learning.pagingmini.db.entity.ProductDTO
import com.android.learning.pagingmini.db.entity.RemoteKeyDTO

@Database(entities = [ProductDTO::class, RemoteKeyDTO::class], version = 1, exportSchema = true)
abstract class PagingDatabase: RoomDatabase() {

    abstract fun providesProductDao(): ProductDao

    abstract fun providesRemoteKeyDao(): RemoteKeyDao
}