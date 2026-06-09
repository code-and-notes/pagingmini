package com.android.learning.pagingmini.di

import com.android.learning.pagingmini.repository.MainRepository
import com.android.learning.pagingmini.network.MainService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class UtilityModule {

    @Singleton
    @Provides
    fun providesRepository(service: MainService): MainRepository {
        return MainRepository(service)
    }

}