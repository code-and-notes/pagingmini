package com.android.learning.pagingmini.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class ProductDTO(
    @PrimaryKey(autoGenerate = true)
    val productId:Int,
    val id:Int,
    val title: String,
    val description:String,
    val category: String,
    val price : Float,
    val discountPercentage: Float,
    val thumbnail: String
)
