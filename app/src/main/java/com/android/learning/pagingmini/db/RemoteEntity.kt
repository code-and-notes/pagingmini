package com.android.learning.pagingmini.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "remote")
class RemoteEntity {
    @PrimaryKey
    val id: Int = 0
    val prevKey: Int? = null
    val nextKey: Int? = null
}