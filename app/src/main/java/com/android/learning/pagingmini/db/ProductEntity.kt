package com.android.learning.pagingmini.db

import androidx.room.Entity
import com.android.learning.pagingmini.data.ProductDTO

@Entity(tableName = "ProductEntity")
class ProductEntity {
    var id: Int = 0
    var title: String? = null
    var description: String? = null
    var category: String? = null
    var price: Float = 0f
    var discountPercentage: Float = 0f
    var thumbnail: String? = null
}

fun ProductEntity.toProductDTO(): ProductDTO {
    return ProductDTO(
        id = this.id,
        title = this.title ?: "",
        description = this.description ?: "",
        category = this.category ?: "",
        price = this.price,
        discountPercentage = this.discountPercentage,
        thumbnail = this.thumbnail ?: ""
    )
}

fun ProductDTO.toProductEntity(): ProductEntity {
    val entity = ProductEntity()
    entity.id = this.id
    entity.title = this.title
    entity.description = this.description
    entity.category = this.category
    entity.price = this.price
    entity.discountPercentage = this.discountPercentage
    entity.thumbnail = this.thumbnail
    return entity
}