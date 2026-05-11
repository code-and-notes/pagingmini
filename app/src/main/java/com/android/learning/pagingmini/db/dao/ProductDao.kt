package com.android.learning.pagingmini.db.dao

import androidx.paging.PagingSource
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.android.learning.pagingmini.db.entity.ProductDTO

@Dao
interface ProductDao {

    @Insert
    suspend fun insertAll(products:List<ProductDTO>)

    @Query("SELECT * FROM productdto ORDER BY id ASC")
    fun getAll(): PagingSource<Int, ProductDTO>

    @Query("DELETE FROM ProductDTO")
    suspend fun deletedAll()


}