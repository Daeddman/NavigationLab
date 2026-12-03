package com.example.navigationlab.model

data class PlayerRow(
    override val id: String,
    val title: String,
    val players: List<Player>,
) : GamingItem
