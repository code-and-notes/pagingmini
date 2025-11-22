package com.android.learning.pagingmini.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Qualifier
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class UtilityModule {

    @DatabaseName
    @Provides
    @Singleton
    fun providesDatabaseName() = "AppDatabase"

    @BaseUrl
    @Provides
    @Singleton
    fun providesBaseUrl() = "https://dummyjson.com"


}

@Retention(AnnotationRetention.BINARY)
@Qualifier
annotation class DatabaseName

@Retention(AnnotationRetention.BINARY)
@Qualifier
annotation class BaseUrl