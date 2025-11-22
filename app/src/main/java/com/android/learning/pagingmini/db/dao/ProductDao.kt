package com.android.learning.pagingmini.db.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.android.learning.pagingmini.db.entity.ProductDTO

@Dao
interface ProductDao {

    @Insert
    suspend fun insertProduct(product: ProductDTO)

    @Insert
    suspend fun insertProducts(products:List<ProductDTO>)

    @Query("SELECT * FROM ProductDTO")
    suspend fun getAllProducts(): List<ProductDTO>

    @Query("SELECT * FROM ProductDTO ORDER BY productId ASC")
    fun getPagingSource(): PagingSource<Int, ProductDTO>

    @Query("DELETE FROM productdto")
    fun deleteAllProducts()

}