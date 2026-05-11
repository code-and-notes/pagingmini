package com.android.learning.pagingmini.pagining

import android.util.Log
import android.util.Log.e
import androidx.paging.ExperimentalPagingApi
import androidx.paging.LoadType
import androidx.paging.PagingState
import androidx.paging.RemoteMediator
import androidx.room.withTransaction
import com.android.learning.pagingmini.db.AppDatabase
import com.android.learning.pagingmini.db.entity.ProductDTO
import com.android.learning.pagingmini.db.entity.RemoteDTO
import com.android.learning.pagingmini.network.ProductService
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import java.lang.Exception


@OptIn(ExperimentalPagingApi::class)
class ProductRemoteMediator
    @AssistedInject constructor(
        @Assisted val pageSize :Int = 10,
        val database: AppDatabase,
        val productService: ProductService
    ): RemoteMediator<Int, ProductDTO>() {

    override suspend fun load(
        loadType: LoadType,
        state: PagingState<Int, ProductDTO>
    ): MediatorResult {
        try{
            Log.w("ProductRemoteMediator","$loadType")
            val offset =
                when(loadType){
                    LoadType.REFRESH->{
                        Log.w("ProductRemoteMediator","$loadType")
                        val key = getRemoteKeyClosestPosition(state)
                        key?.nextKey?.minus(pageSize) ?: 0
                    }

                    LoadType.APPEND->{
                        val key = getRemoteKeyForLast(state)
                        key?.nextKey ?: return MediatorResult.Success(true)
                    }

                    LoadType.PREPEND ->{
                        val key = getRemoteKeyForFirst(state)
                        key?.prevKey ?: return MediatorResult.Success(true)
                    }
                }
            val products = productService.getProducts(skip =  offset).products
            Log.w("ProductRemoteMediator","Products size ${products.size}")
            val endOfPagination = products.isEmpty()
            val remoteKeys = products.map {
                RemoteDTO(
                    it.id,
                    if(offset == 0)null else offset-pageSize,
                    if(endOfPagination)null else offset+pageSize
                    )
            }
            database.withTransaction {
                if(loadType == LoadType.REFRESH){
                    database.providesRemoteDAO().deleteAll()
                    database.providesProductDAO().deletedAll()
                }
                database.providesRemoteDAO().insertAll(remoteKeys)
                database.providesProductDAO().insertAll(products)
            }
            return MediatorResult.Success(endOfPagination)
        }
        catch(e: Exception){
            Log.w("ProductRemoteMediator","${e.message}")
            return MediatorResult.Error(e)
        }
    }

    private suspend fun getRemoteKeyClosestPosition(state: PagingState<Int, ProductDTO>): RemoteDTO? {
        val anchor = state.anchorPosition ?: return null
        val item = state.closestItemToPosition(anchor) ?: return null
        return database.providesRemoteDAO().getRemoteKeyById(item.id)
    }

    private suspend fun getRemoteKeyForFirst(state: PagingState<Int, ProductDTO>): RemoteDTO? {
        val item = state.firstItemOrNull() ?: return null
        return database.providesRemoteDAO().getRemoteKeyById(item.id)
    }


    private suspend fun getRemoteKeyForLast(state: PagingState<Int, ProductDTO>): RemoteDTO? {
        val item = state.lastItemOrNull() ?: return null
        Log.w("ProductRemoteMediator","item ${item.id}")
        return database.providesRemoteDAO().getRemoteKeyById(item.id)
    }

}
@AssistedFactory
interface ProductRemoteMediatorFactory {
    fun create(pageSize:Int = 10): ProductRemoteMediator
}