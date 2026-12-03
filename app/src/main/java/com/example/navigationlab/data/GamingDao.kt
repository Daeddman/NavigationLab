package com.example.navigationlab.data
import androidx.room3.*
import kotlinx.coroutines.flow.Flow
@Dao
interface GamingDao {
    @Query("SELECT * FROM games ORDER BY id") fun observeGames(): Flow<List<GameEntity>>
    @Query("SELECT * FROM players ORDER BY id") fun observePlayers(): Flow<List<PlayerEntity>>
    @Insert suspend fun insertGame(game: GameEntity): Long
    @Insert suspend fun insertPlayer(player: PlayerEntity): Long
    @Update suspend fun updateGame(game: GameEntity)
    @Update suspend fun updatePlayer(player: PlayerEntity)
    @Delete suspend fun deleteGame(game: GameEntity)
    @Delete suspend fun deletePlayer(player: PlayerEntity)
}
