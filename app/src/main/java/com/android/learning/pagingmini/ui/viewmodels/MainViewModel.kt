package com.android.learning.pagingmini.ui.viewmodels

import android.util.Log
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.input.key.Key.Companion.D
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.ExperimentalPagingApi
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.PagingSource
import androidx.paging.cachedIn
import com.android.learning.pagingmini.db.PagingDatabase
import com.android.learning.pagingmini.db.dao.ProductDao
import com.android.learning.pagingmini.db.entity.ProductDTO
import com.android.learning.pagingmini.network.ProductService
import com.android.learning.pagingmini.network.paging.ProductRemoteMediator
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import okhttp3.Dispatcher
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val productService: ProductService,
    private val productDao: ProductDao,
    private val database: PagingDatabase
): ViewModel() {


    @OptIn(ExperimentalPagingApi::class)
    fun getProductsByRemoteMediator(): Flow<PagingData<ProductDTO>> {
        return Pager(
            config = PagingConfig(10,1,false),
            remoteMediator = ProductRemoteMediator(
                database,
                productService
            ),
            pagingSourceFactory = { productDao.getPagingSource() }
        )
            .flow.cachedIn(viewModelScope)
    }
    private var _products : MutableStateFlow<List<ProductDTO>> = MutableStateFlow(listOf())

    val products : StateFlow<List<ProductDTO>> = _products

    fun getAndSaveProducts(){
        viewModelScope.launch(Dispatchers.IO) {
            Log.w("MainViewModel","Calling the products api")
            val productsFromAPI =  productService.getProducts().products
            Log.w("MainViewModel","${productsFromAPI.size} is the size")
            productDao.insertProducts(productsFromAPI)
            _products.value = productsFromAPI
            Log.w("MainViewModel","Calling the products api Finished")
        }
    }




}