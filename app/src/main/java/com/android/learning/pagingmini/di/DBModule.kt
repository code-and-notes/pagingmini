package com.android.learning.pagingmini.di

import android.content.Context
import androidx.room.Room
import com.android.learning.pagingmini.db.PagingDatabase
import com.android.learning.pagingmini.db.dao.ProductDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DBModule {

    @Provides
    @Singleton
    fun providesDatabase(@ApplicationContext context: Context,@DatabaseName databaseName: String): PagingDatabase {

        return Room.databaseBuilder(
            context,
            PagingDatabase::class.java,
            "PagingDatabase",
        ).build()
    }

    @Provides
    @Singleton
    fun providesProductDao(database: PagingDatabase): ProductDao{
        return database.providesProductDao()
    }
}