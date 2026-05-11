package com.android.learning.pagingmini.db.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.android.learning.pagingmini.db.entity.RemoteDTO


@Dao
interface RemoteDao {

    @Insert
    suspend fun insertAll(remoteKeys: List<RemoteDTO>)

    @Query("SELECT * FROM remotedto WHERE id=:id")
    suspend fun getRemoteKeyById(id:Int): RemoteDTO

    @Query("DELETE FROM remotedto")
    suspend fun deleteAll()
}