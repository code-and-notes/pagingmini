package com.android.learning.pagingmini.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class RemoteKeyDTO(
    @PrimaryKey
    val id : Int ,
    val nextKey:Int?,
    val prevKey:Int?
)
