package com.android.learning.pagingmini.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Qualifier
import javax.inject.Singleton

@InstallIn(SingletonComponent::class)
@Module
class UtilityModule {

    @Provides
    @Singleton
    @DatabaseName
    fun providesDatabaseName(): String = "PagingDatabase"
}

@Retention(AnnotationRetention.BINARY)
@Qualifier
annotation class DatabaseName
