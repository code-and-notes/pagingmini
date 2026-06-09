package com.android.learning.pagingmini.ui

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.map
import com.android.learning.pagingmini.repository.MainRepository
import com.android.learning.pagingmini.data.ProductDTO
import com.android.learning.pagingmini.db.toProductDTO
import com.android.learning.pagingmini.network.MainPagingSource
import com.android.learning.pagingmini.network.MainRemoteMediator
import com.android.learning.pagingmini.ui.activities.DataType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import okhttp3.Dispatcher
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: MainRepository,
    private val mainRemoteMediator: MainRemoteMediator,
    private val mainPagingSource: MainPagingSource
): ViewModel() {

    var dataType = mutableStateOf<DataType>(DataType.Paging)
        private set
    fun updateDataTypeToPaging() {
        dataType.value = DataType.Paging
    }
    fun updateDataTypeToRemote() {
        dataType.value = DataType.RemoteMediator
    }

    val productsFromPaging: Flow<PagingData<ProductDTO>> =
        Pager(
            config = PagingConfig(pageSize = 20, initialLoadSize = 40, prefetchDistance = 15),
            pagingSourceFactory = {
                mainPagingSource}
        ).flow.cachedIn(viewModelScope)
    var productsFromRemoteMediator: Flow<PagingData<ProductDTO>> = emptyFlow()
        private set

    @OptIn(ExperimentalPagingApi::class)
    fun getProductsFromRemoteMediator() {
        viewModelScope.launch(Dispatchers.IO) {
            productsFromRemoteMediator = Pager(
                config = PagingConfig(pageSize = 20, initialLoadSize = 40, prefetchDistance = 15),
                remoteMediator = mainRemoteMediator,
                pagingSourceFactory = { viewModelScope.launch(Dispatchers.IO){
                    repository.getProductsFromDb() }}
            ).flow.map{product -> product.map { it.toProductDTO() } }.cachedIn(viewModelScope)
        }

    }


}