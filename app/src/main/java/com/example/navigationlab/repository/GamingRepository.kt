package com.example.navigationlab.repository

import com.example.navigationlab.model.GamingItem

interface GamingRepository {
    fun getItems(): List<GamingItem>
}
