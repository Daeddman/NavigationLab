package com.example.navigationlab
import androidx.test.platform.app.InstrumentationRegistry
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver
import com.example.navigationlab.data.*
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.flow.first
import org.junit.Assert.*
import org.junit.Test

class DatabaseTest {
    @Test fun crudPersistenceAndForeignKey() = runBlocking {
        val context = InstrumentationRegistry.getInstrumentation().targetContext
        val name = "test-${System.nanoTime()}.db"
        fun open() = Room.databaseBuilder<GamingDatabase>(context, name).setDriver(AndroidSQLiteDriver()).build()
        var db = open()
        try {
            var dao = db.dao()
            val gameId = dao.insertGame(GameEntity(title = "Arena", genre = "Action", maxPlayers = 4))
            val playerId = dao.insertPlayer(PlayerEntity(nickname = "Pixel", role = "Captain", level = 1, gameId = gameId))
            dao.updateGame(GameEntity(gameId, "Arena 2", "Strategy", 8))
            dao.updatePlayer(PlayerEntity(playerId, "Nova", "Scout", 2, gameId))
            db.close(); db = open(); dao = db.dao()
            assertEquals("Arena 2", dao.observeGames().first().single().title)
            assertEquals("Nova", dao.observePlayers().first().single().nickname)
            var rejected = false
            try { dao.insertPlayer(PlayerEntity(nickname = "Invalid", role = "None", level = 1, gameId = -1)) }
            catch (e: Exception) { rejected = true }
            assertTrue(rejected)
            dao.deletePlayer(dao.observePlayers().first().single())
            assertTrue(dao.observePlayers().first().isEmpty())
            dao.insertPlayer(PlayerEntity(nickname = "Again", role = "Scout", level = 1, gameId = gameId))
            dao.deleteGame(dao.observeGames().first().single())
            assertTrue(dao.observeGames().first().isEmpty())
            assertTrue(dao.observePlayers().first().isEmpty())
        } finally { db.close(); context.deleteDatabase(name) }
    }
}
