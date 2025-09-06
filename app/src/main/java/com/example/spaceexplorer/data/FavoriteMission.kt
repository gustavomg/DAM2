package com.example.spaceexplorer.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favorite_missions")
data class FavoriteMission(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String
)