package com.android.learning.pagingmini.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.android.learning.pagingmini.db.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
class DatabaseModule {

    @Singleton
    @Provides
    fun providesDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context = context,
            AppDatabase::class.java,
            "app_database"
        ).build()
    }

    @Singleton
    @Provides
    fun providesProductDao(database: AppDatabase) = database.productDao()

    @Singleton
    @Provides
    fun providesRemoteDao(database: AppDatabase) = database.remoteDao()



}