package com.android.learning.pagingmini.data

data class ProductDTO(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val price: Float,
    val discountPercentage: Float,
    val thumbnail: String
)