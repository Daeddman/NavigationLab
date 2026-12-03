package com.example.navigationlab

import com.example.navigationlab.model.Player
import com.example.navigationlab.model.PlayerRow
import com.example.navigationlab.model.Game
import com.example.navigationlab.navigation.AppDestinations
import com.example.navigationlab.repository.DemoGamingRepository
import com.example.navigationlab.viewmodel.LabViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class GamingRepositoryTest {
    @Test
    fun demoDataContainsBothModelsAndUniqueStableKeys() {
        val repository = DemoGamingRepository()
        val items = repository.getItems()
        assertTrue(items.any { it is Player })
        assertTrue(items.any { it is Game })
        assertTrue(items.any { it is PlayerRow })
        assertEquals(items.size, items.map { it.id }.distinct().size)
        assertEquals(items.map { it.id }, repository.getItems().map { it.id })
        items.filterIsInstance<Game>().forEach { game ->
            assertTrue(game.maxPlayers > 0)
            assertTrue(game.genre.isNotBlank())
        }
        val row = items.filterIsInstance<PlayerRow>().single()
        assertEquals(row.players.size, row.players.map { it.id }.distinct().size)
    }

    @Test
    fun otherActionsKeepLoadedListAndExistingLabBehavior() {
        val model = LabViewModel()
        val list = model.state.value.gamingItems
        model.incrementCounter()
        model.toggleMessage()
        model.addPoints()
        model.selectDestination(AppDestinations.MESSAGE)
        val state = model.state.value
        assertSame(list, state.gamingItems)
        assertEquals(1, state.count)
        assertTrue(state.messageChanged)
        assertEquals(5, state.score)
        assertEquals(AppDestinations.MESSAGE, state.destination)
    }
}
