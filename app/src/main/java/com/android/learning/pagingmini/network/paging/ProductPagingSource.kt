package com.android.learning.pagingmini.network.paging

import android.util.Log
import android.util.Log.e
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.android.learning.pagingmini.db.entity.ProductDTO
import com.android.learning.pagingmini.network.ProductService
import kotlin.time.Duration.Companion.minutes

class ProductPagingSource(val productService: ProductService): PagingSource<Int, ProductDTO>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, ProductDTO> {
        val offset = params.key?:0
        try {
            val products = productService.getProducts(limit = 10,skip = offset).products
            val nextKey = if(products.isEmpty()){
                0
            }
            else{
                offset + params.loadSize
            }
            return LoadResult.Page(data = products,
                prevKey = if(offset == 0)null else offset-params.loadSize,
                nextKey = nextKey)
        }
        catch (e: Exception){
            Log.w("ProductPagingSource","Exception is ${e.message}")
            return LoadResult.Error(e)
        }

    }

    override fun getRefreshKey(state: PagingState<Int, ProductDTO>): Int? {
        val anchor = state.anchorPosition ?: return null
        val page = state.closestPageToPosition(anchor)
        return page?.nextKey?.minus(10) ?: page?.prevKey?.plus(10)
    }
}