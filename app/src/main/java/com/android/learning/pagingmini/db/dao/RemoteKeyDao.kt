package com.android.learning.pagingmini.db.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.android.learning.pagingmini.db.entity.RemoteKeyDTO

@Dao
interface RemoteKeyDao {

    @Insert
    suspend fun insertRemoteKeys(remoteKeys:List<RemoteKeyDTO>)

    @Query("SELECT * FROM remotekeydto WHERE id=:id")
    suspend fun getRemoteKeyById(id:Int): RemoteKeyDTO

    @Query("DELETE FROM remotekeydto")
    suspend fun deleteAll()

}