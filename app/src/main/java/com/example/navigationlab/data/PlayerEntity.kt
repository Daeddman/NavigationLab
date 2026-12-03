package com.example.navigationlab.data
import androidx.room3.*
@Entity(tableName = "players", foreignKeys = [ForeignKey(entity = GameEntity::class, parentColumns = ["id"], childColumns = ["gameId"], onDelete = ForeignKey.CASCADE, onUpdate = ForeignKey.CASCADE)], indices = [Index("gameId")])
data class PlayerEntity(@PrimaryKey(autoGenerate = true) val id: Long = 0, val nickname: String, val role: String, val level: Int, val gameId: Long)
