package com.android.learning.pagingmini.repository

import androidx.paging.PagingSource
import com.android.learning.pagingmini.data.ProductDTO
import com.android.learning.pagingmini.db.ProductDao
import com.android.learning.pagingmini.db.ProductEntity
import com.android.learning.pagingmini.network.MainService

class MainRepository constructor(
    private val service: MainService,
    private val productDao: ProductDao
) {

    suspend fun getData(limit:Int,skip:Int): List<ProductDTO> {
         return service.getProducts(limit = limit, skip = skip).products
     }

    suspend fun getProductsFromDb(): PagingSource<Int, ProductEntity> {
        return productDao.getProducts()
    }


}