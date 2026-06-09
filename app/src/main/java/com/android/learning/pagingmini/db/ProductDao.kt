package com.android.learning.pagingmini.db

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface ProductDao {

    @Insert
    suspend fun insertProducts(products: List<ProductEntity>)

    @Query("SELECT * FROM ProductEntity ORDER BY id ASC")
    fun getProducts(): PagingSource<Int, ProductEntity>

    @Delete
    suspend fun deleteProducts(products: List<ProductEntity>)

}