package com.android.learning.pagingmini.network

import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import com.android.learning.pagingmini.repository.MainRepository
import com.android.learning.pagingmini.data.ProductDTO
import com.android.learning.pagingmini.db.ProductEntity
import dagger.assisted.AssistedInject

@OptIn(ExperimentalPagingApi::class)
class MainRemoteMediator
    @AssistedInject constructor(
        private val repository: MainRepository
    ): RemoteMediator<Int, ProductEntity>() {
    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, ProductEntity>
    ): MediatorResult {
        TODO("Not yet implemented")
    }
}