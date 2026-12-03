package com.example.navigationlab.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.navigationlab.model.Player
import com.example.navigationlab.model.PlayerRow
import com.example.navigationlab.model.Game
import com.example.navigationlab.model.GamingItem
import com.example.navigationlab.ui.components.PlayerCard
import com.example.navigationlab.ui.components.PlayerRowCard
import com.example.navigationlab.ui.components.GameCard

@Composable
fun MessageScreen(
    changed: Boolean,
    gamingItems: List<GamingItem>,
    onChange: () -> Unit,
    modifier: Modifier,
) {
    Column(
        modifier = modifier.fillMaxSize().padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Text(
            text = if (changed) "Гарного дня!" else "Привіт!",
            style = MaterialTheme.typography.titleLarge,
        )
        Text("Ігровий клуб · елементів: ${gamingItems.size}", style = MaterialTheme.typography.titleMedium)
        // weight(1f) віддає списку місце, що залишилось між заголовками і кнопкою.
        // Не додаємо verticalScroll до зовнішнього Column.
        LazyColumn(
            modifier = Modifier.fillMaxWidth().weight(1f).testTag("gaming_list"),
            contentPadding = PaddingValues(vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(
                items = gamingItems,
                key = { item -> item.id },
                contentType = { item ->
                    when (item) {
                        is Player -> "player"
                        is Game -> "game"
                        is PlayerRow -> "player_row"
                    }
                },
            ) { item ->
                when (item) {
                    is Player -> PlayerCard(item, Modifier.fillMaxWidth())
                    is Game -> GameCard(item, Modifier.fillMaxWidth())
                    is PlayerRow -> PlayerRowCard(item, Modifier.fillMaxWidth())
                }
            }
        }
        OutlinedButton(
            onClick = onChange,
            modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
        ) {
            Text("Змінити повідомлення")
        }
    }
}
