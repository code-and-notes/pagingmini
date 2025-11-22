package com.android.learning.pagingmini.pagining

import androidx.paging.PagingSource
import androidx.paging.PagingState
import androidx.room.Insert
import com.android.learning.pagingmini.db.entity.ProductDTO
import com.android.learning.pagingmini.network.ProductService
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import javax.inject.Inject

class ProductPagingSource @Inject constructor(
    val productService: ProductService

): PagingSource<Int, ProductDTO>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, ProductDTO> {
        val offset = params.key ?: 0
        val products = productService.getProducts(skip = offset+params.loadSize).products
        return LoadResult.Page(
            data = products ,
            prevKey = if(offset == 0) null else offset-params.loadSize,
            nextKey = if(products.size < params.loadSize) null else offset + params.loadSize
        )
    }

    override fun getRefreshKey(state: PagingState<Int, ProductDTO>): Int? {
        val anchor = state.anchorPosition ?: return null
        val offset = state.closestPageToPosition(anchor)
        return offset?.prevKey?.plus(10) ?: offset?.nextKey?.minus(10)

    }
}