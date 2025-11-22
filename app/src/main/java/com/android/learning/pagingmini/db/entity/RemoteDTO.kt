package com.android.learning.pagingmini.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class RemoteDTO(
    @PrimaryKey
    val id: Int,
    val prevKey:Int?,
    val nextKey:Int?
)