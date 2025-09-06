package com.example.spaceexplorer.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface FavoriteMissionDao {
    @Insert
    suspend fun insert(mission: FavoriteMission)

    @Query("SELECT * FROM favorite_missions")
    suspend fun getAll(): List<FavoriteMission>
}