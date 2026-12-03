package com.example.navigationlab.repository
import com.example.navigationlab.data.*
import kotlinx.coroutines.flow.combine
sealed interface DatabaseItem {
    val key: String
    data class Game(val value: GameEntity) : DatabaseItem { override val key = "game_${value.id}" }
    data class Player(val value: PlayerEntity, val gameTitle: String) : DatabaseItem { override val key = "player_${value.id}" }
}
class RoomGamingRepository(private val dao: GamingDao) {
    val items = combine(dao.observeGames(), dao.observePlayers()) { games, players ->
        buildList<DatabaseItem> {
            addAll(games.map { DatabaseItem.Game(it) })
            addAll(players.map { player -> DatabaseItem.Player(player, games.find { it.id == player.gameId }?.title ?: "—") })
        }
    }
    suspend fun save(game: GameEntity) { if (game.id == 0L) dao.insertGame(game) else dao.updateGame(game) }
    suspend fun save(player: PlayerEntity) { if (player.id == 0L) dao.insertPlayer(player) else dao.updatePlayer(player) }
    suspend fun delete(item: DatabaseItem) { when(item) {
        is DatabaseItem.Game -> dao.deleteGame(item.value)
        is DatabaseItem.Player -> dao.deletePlayer(item.value)
    } }
}
