package com.android.learning.pagingmini.ui

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.android.learning.pagingmini.MainRepository
import com.android.learning.pagingmini.ProductDTO
import com.android.learning.pagingmini.network.MainPagingSource
import com.android.learning.pagingmini.ui.activities.DataType
import dagger.hilt.android.lifecycle.HiltViewModel

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val repository: MainRepository
): ViewModel() {

    var dataType = mutableStateOf<DataType>(DataType.Paging)
        private set
    fun updateDataTypeToPaging() {
        dataType.value = DataType.Paging
    }
    fun updateDataTypeToRemote() {
        dataType.value = DataType.RemoteMediator
    }

    val products: Flow<PagingData<ProductDTO>> =
        Pager(
            config = PagingConfig(pageSize = 20, initialLoadSize = 40, prefetchDistance = 15),
            pagingSourceFactory = {
                MainPagingSource(repository)}
        ).flow.cachedIn(viewModelScope)

}