package com.android.learning.pagingmini.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import com.android.learning.pagingmini.db.AppDatabase
import com.android.learning.pagingmini.db.dao.ProductDao
import com.android.learning.pagingmini.db.dao.RemoteDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.android.scopes.ActivityScoped
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DatabaseModule {

    @Provides
    @Singleton
    fun providesDatabase(@ApplicationContext context : Context,@DatabaseName name:String): AppDatabase =
        Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            name
        ).build()

    @Provides
    @Singleton
    fun providesProductDAO(database: AppDatabase): ProductDao = database.providesProductDAO()

    @Provides
    @Singleton
    fun providesRemoteDao(database: AppDatabase): RemoteDao = database.providesRemoteDAO()

}