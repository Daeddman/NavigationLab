package com.example.navigationlab.model

data class Game(
    override val id: String,
    val title: String,
    val genre: String,
    val maxPlayers: Int,
) : GamingItem
