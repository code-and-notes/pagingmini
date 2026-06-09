package com.android.learning.pagingmini.network

import androidx.compose.ui.res.painterResource
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.android.learning.pagingmini.repository.MainRepository
import com.android.learning.pagingmini.data.ProductDTO
import javax.inject.Inject

class MainPagingSource @Inject constructor(private val repository: MainRepository): PagingSource<Int, ProductDTO>() {
    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, ProductDTO> {
        val offset = params.key?:0
        try{
            val response =repository.getData(limit = 20, skip = offset)
            return LoadResult.Page(
                data = response,
                prevKey = if (offset == 0) null else offset - params.loadSize,
                nextKey = if (response.isEmpty()) null else offset + params.loadSize
            )
        }catch (e: Exception) {
            return LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, ProductDTO>): Int? {
        val anchor = state.anchorPosition?: return null
        val offset = state.closestPageToPosition(anchor)
        return offset?.nextKey?.minus(20) ?: offset?.prevKey?.plus(20)
    }
}