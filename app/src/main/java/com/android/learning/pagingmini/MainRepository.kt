package com.android.learning.pagingmini

import com.android.learning.pagingmini.network.MainService

class MainRepository constructor(
    private val service: MainService
) {

    suspend fun getData(limit:Int,skip:Int): List<ProductDTO> {
         return service.getProducts(limit = limit, skip = skip).products
     }
}