package com.android.learning.pagingmini.network.paging

import android.util.Log
import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import com.android.learning.pagingmini.db.PagingDatabase
import com.android.learning.pagingmini.db.entity.ProductDTO
import com.android.learning.pagingmini.db.entity.RemoteKeyDTO
import com.android.learning.pagingmini.network.ProductService
import java.time.temporal.TemporalAdjusters.next
import javax.inject.Inject

@OptIn(ExperimentalPagingApi::class)
class ProductRemoteMediator(
    val database: PagingDatabase,
    val productService: ProductService,
    val pageSize:Int = 10): RemoteMediator<Int, ProductDTO>() {

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, ProductDTO>
    ): MediatorResult {
        Log.w("ProductRemoteMediator","Entered ProductRemediator")
        Log.w("ProductRemoteMediator","load type is $loadType")
        try {
            val offset: Int =
                when (loadType) {
                    LoadType.REFRESH -> {
                        val remoteKey = getRemoteKeyForClosestPosition(state)
                        Log.w("ProductRemoteMediator","IN refresh ${remoteKey?.nextKey}")
                        remoteKey?.nextKey?.minus(pageSize) ?: 0
                    }

                    LoadType.APPEND -> {
                        val remoteKey = getLastItemRemoteKey(state)
                        Log.w("ProductRemoteMediator","IN append ${remoteKey?.prevKey}")
                        remoteKey?.nextKey ?: return MediatorResult.Success(true)
                    }

                    LoadType.PREPEND -> {
                        val remoteKey = getFistItemRemoteKey(state)
                        Log.w("ProductRemoteMediator","IN prepend ${remoteKey?.nextKey}")
                        remoteKey?.prevKey ?: return MediatorResult.Success(true)
                    }
                }
            Log.w("ProductRemoteMediator","offset is $offset")
            val products = productService.getProducts(limit = 10,skip = offset).products
            val endOfPagination = products.isEmpty()
            Log.w("ProductRemoteMediator","products size is ${products.size}")
            database.withTransaction {
                if(loadType== LoadType.REFRESH){
                    database.providesRemoteKeyDao().deleteAll()
                    database.providesProductDao().deleteAllProducts()
                }
                val remoteKeys = products.map {
                    RemoteKeyDTO(
                        it.id,
                        if(endOfPagination) null else offset+pageSize,
                        if (offset == 0 ) null else offset-pageSize
                        )
                }
                database.providesRemoteKeyDao().insertRemoteKeys(remoteKeys)
                database.providesProductDao().insertProducts(products)
            }
            Log.w("ProductRemoteMediator","Saved products to DB")
            return MediatorResult.Success(endOfPagination)

        }
        catch (e: Exception) {
            Log.w("ProductRemoteMediator","exception occurred ${e.message}")
            return MediatorResult.Error(e)
        }
    }

    private suspend fun getRemoteKeyForClosestPosition(state: PagingState<Int, ProductDTO>): RemoteKeyDTO? {
        val anchor = state.anchorPosition ?: return null
        val item = state.closestItemToPosition(anchor) ?: return null
        return database.providesRemoteKeyDao().getRemoteKeyById(item.id)
    }

    private suspend fun getFistItemRemoteKey(state: PagingState<Int, ProductDTO>): RemoteKeyDTO?{
        val item = state.firstItemOrNull() ?: return null
        return database.providesRemoteKeyDao().getRemoteKeyById(item.id)
    }

    private suspend fun getLastItemRemoteKey(state: PagingState<Int, ProductDTO>): RemoteKeyDTO?{
        val item = state.lastItemOrNull()?:return null
        return database.providesRemoteKeyDao().getRemoteKeyById(item.id)
    }

}