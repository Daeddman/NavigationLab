package com.example.navigationlab.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.navigationlab.repository.DatabaseItem
import com.example.navigationlab.viewmodel.DatabaseViewModel

@Composable
fun DatabaseScreen(model: DatabaseViewModel, modifier: Modifier = Modifier) {
    val items by model.items.collectAsStateWithLifecycle()
    val draft by model.draft.collectAsStateWithLifecycle()
    val error by model.error.collectAsStateWithLifecycle()
    val busy by model.busy.collectAsStateWithLifecycle()
    val deleting by model.deleting.collectAsStateWithLifecycle()
    Column(modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { model.create(true) }) { Text("Додати гру") }
            Button(onClick = { model.create(false) }) { Text("Додати гравця") }
        }
        if (items.isEmpty()) Text("База порожня. Спочатку додай гру, потім її гравців.")
        LazyColumn(Modifier.weight(1f).fillMaxWidth().testTag("database_list"), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(items, key = { it.key }, contentType = { if (it is DatabaseItem.Game) "game" else "player" }) { item ->
                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(12.dp)) {
                        when(item) {
                            is DatabaseItem.Game -> { Text("Гра: ${item.value.title}"); Text("${item.value.genre} · максимум гравців: ${item.value.maxPlayers}") }
                            is DatabaseItem.Player -> { Text("Гравець: ${item.value.nickname}"); Text("${item.value.role} · рівень: ${item.value.level}"); Text("Гра: ${item.gameTitle}") }
                        }
                        Row {
                            TextButton(onClick = { model.edit(item) }, modifier = Modifier.testTag("edit_${item.key}")) { Text("Редагувати") }
                            TextButton(onClick = { model.askDelete(item) }, modifier = Modifier.testTag("delete_${item.key}")) { Text("Видалити") }
                        }
                    }
                }
            }
        }
    }
    draft?.let { d ->
        AlertDialog(onDismissRequest = model::cancel,
            title = { Text(if (d.isGame) "Дані гри" else "Дані гравця") },
            text = { Column(Modifier.verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(d.name, { model.change(d.copy(name = it)) }, label = { Text(if(d.isGame) "Назва" else "Нікнейм") }, modifier = Modifier.testTag("record_name"))
                OutlinedTextField(d.detail, { model.change(d.copy(detail = it)) }, label = { Text(if(d.isGame) "Жанр" else "Роль") }, modifier = Modifier.testTag("record_detail"))
                OutlinedTextField(d.number, { model.change(d.copy(number = it)) }, label = { Text(if(d.isGame) "Максимум гравців" else "Рівень") }, modifier = Modifier.testTag("record_number"))
                if (!d.isGame) {
                    Text("Вибери гру:")
                    val games = items.filterIsInstance<DatabaseItem.Game>()
                    if (games.isEmpty()) Text("Спочатку додай гру.")
                    games.forEach { game ->
                        TextButton(onClick = { model.change(d.copy(gameId = game.value.id)) }) {
                            Text((if(d.gameId == game.value.id) "✓ " else "") + game.value.title)
                        }
                    }
                }
                error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            } },
            confirmButton = { TextButton(onClick = model::save, enabled = !busy) { Text("Зберегти") } },
            dismissButton = { TextButton(onClick = model::cancel, enabled = !busy) { Text("Скасувати") } })
    }
    deleting?.let { item ->
        AlertDialog(onDismissRequest = model::cancel, title = { Text("Видалити запис?") },
            text = { Column { Text(if(item is DatabaseItem.Game) "Разом із грою буде видалено всіх її гравців." else "Гравця буде видалено з бази."); error?.let { Text(it) } } },
            confirmButton = { TextButton(onClick = model::confirmDelete, enabled = !busy) { Text("Підтвердити") } },
            dismissButton = { TextButton(onClick = model::cancel, enabled = !busy) { Text("Скасувати") } })
    }
}
