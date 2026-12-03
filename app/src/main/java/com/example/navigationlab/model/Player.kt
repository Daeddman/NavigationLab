package com.example.navigationlab.model

data class Player(
    override val id: String,
    val nickname: String,
    val role: String,
    val level: Int,
) : GamingItem
