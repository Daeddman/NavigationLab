package com.example.navigationlab.repository

import com.example.navigationlab.model.Game
import com.example.navigationlab.model.GamingItem
import com.example.navigationlab.model.Player
import com.example.navigationlab.model.PlayerRow

class DemoGamingRepository : GamingRepository {
    override fun getItems(): List<GamingItem> {
        // Вигадані гравці та ігри для демонстрації списків.
        val players = listOf(
            Player("player_1", "Pixel", "Капітан", 25),
            Player("player_2", "Shadow", "Розвідник", 18),
            Player("player_3", "Spark", "Підтримка", 21),
            Player("player_4", "Titan", "Захисник", 30),
            Player("player_5", "Nova", "Стратег", 16),
        )
        val games = listOf(
            Game("game_1", "Космічна арена", "Командний шутер", 10),
            Game("game_2", "Острів пригод", "Виживання", 8),
            Game("game_3", "Нічні перегони", "Перегони", 12),
            Game("game_4", "Місто загадок", "Головоломка", 4),
            Game("game_5", "Фортеця", "Стратегія", 6),
            Game("game_6", "Піксельний світ", "Пісочниця", 16),
            Game("game_7", "Зоряний флот", "Космічна стратегія", 8),
            Game("game_8", "Останній рубіж", "Кооперативний екшн", 4),
            Game("game_9", "Лісова експедиція", "Пригоди", 6),
            Game("game_10", "Турнір чемпіонів", "Спортивна гра", 8),
        )
        return buildList {
            add(players[0])
            add(games[0])
            add(PlayerRow("row_featured", "Команда гравців", players))
            games.drop(1).forEachIndexed { index, game ->
                add(game)
                if (index < players.size - 1) add(players[index + 1])
            }
        }
    }
}
