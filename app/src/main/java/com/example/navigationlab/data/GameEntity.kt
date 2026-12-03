package com.example.navigationlab.data
import androidx.room3.Entity
import androidx.room3.PrimaryKey
@Entity(tableName = "games")
data class GameEntity(@PrimaryKey(autoGenerate = true) val id: Long = 0, val title: String, val genre: String, val maxPlayers: Int)
