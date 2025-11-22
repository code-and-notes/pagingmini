package com.android.learning.pagingmini.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.android.learning.pagingmini.db.dao.ProductDao
import com.android.learning.pagingmini.db.entity.ProductDTO
import com.android.learning.pagingmini.network.ProductService
import com.android.learning.pagingmini.pagining.ProductPagingSource
import com.android.learning.pagingmini.pagining.ProductRemoteMediator
import com.android.learning.pagingmini.pagining.ProductRemoteMediatorFactory
import com.android.learning.pagingmini.ui.FetchType
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import retrofit2.Retrofit
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    val productRemoteMediatorFactory: ProductRemoteMediatorFactory,
    val productService: ProductService,
    val productDao: ProductDao
): ViewModel() {

    private var fetchTypeInternal: MutableStateFlow<FetchType> = MutableStateFlow(FetchType.PAGING_SOURCE)

    val fetchType: StateFlow<FetchType> = fetchTypeInternal

    fun toggleFetchType(){
        if(fetchTypeInternal.value == FetchType.PAGING_SOURCE){
            fetchTypeInternal.value = FetchType.REMOTE_MEDIATOR
            return
        }
        fetchTypeInternal.value = FetchType.PAGING_SOURCE
    }

    @OptIn(ExperimentalPagingApi::class)
    fun getProductsFromRemoteMediator(): Flow<PagingData<ProductDTO>> {
        return Pager(
            config = PagingConfig(10, 1),
            remoteMediator = productRemoteMediatorFactory.create(),
            pagingSourceFactory = { productDao.getAll() },
        )
            .flow.cachedIn(viewModelScope)}

    fun getProductsFromPagingSource(): Flow<PagingData<ProductDTO>>{
        return Pager(
            config = PagingConfig(10,1),
            pagingSourceFactory = { ProductPagingSource(productService)}
        ).flow.cachedIn(viewModelScope)
    }
}