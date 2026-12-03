package com.example.navigationlab.viewmodel
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.navigationlab.data.*
import com.example.navigationlab.repository.*
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

data class RecordDraft(val isGame: Boolean, val id: Long = 0, val name: String = "", val detail: String = "", val number: String = "", val gameId: Long? = null)
class DatabaseViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = RoomGamingRepository(GamingDatabase.get(application).dao())
    val items = repository.items.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
    private val _draft = MutableStateFlow<RecordDraft?>(null)
    val draft = _draft.asStateFlow()
    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()
    private val _busy = MutableStateFlow(false)
    val busy = _busy.asStateFlow()
    private val _deleting = MutableStateFlow<DatabaseItem?>(null)
    val deleting = _deleting.asStateFlow()
    fun create(isGame: Boolean) { _error.value = null; _draft.value = RecordDraft(isGame) }
    fun edit(item: DatabaseItem) { _error.value = null; _draft.value = when(item) {
        is DatabaseItem.Game -> item.value.let { RecordDraft(true, it.id, it.title, it.genre, it.maxPlayers.toString()) }
        is DatabaseItem.Player -> item.value.let { RecordDraft(false, it.id, it.nickname, it.role, it.level.toString(), it.gameId) }
    } }
    fun change(value: RecordDraft) { _draft.value = value; _error.value = null }
    fun cancel() { if (!_busy.value) { _draft.value = null; _deleting.value = null; _error.value = null } }
    fun askDelete(item: DatabaseItem) { _error.value = null; _deleting.value = item }
    fun save() {
        val d = _draft.value ?: return
        val n = d.number.toIntOrNull()
        if (d.name.isBlank() || d.detail.isBlank() || n == null || n < 1 || (!d.isGame && d.gameId == null)) {
            _error.value = "Заповни всі поля, введи додатне число та вибери гру для гравця."; return
        }
        execute {
            if (d.isGame) repository.save(GameEntity(d.id, d.name.trim(), d.detail.trim(), n))
            else repository.save(PlayerEntity(d.id, d.name.trim(), d.detail.trim(), n, requireNotNull(d.gameId)))
            _draft.value = null
        }
    }
    fun confirmDelete() { val item = _deleting.value ?: return; execute { repository.delete(item); _deleting.value = null } }
    private fun execute(action: suspend () -> Unit) {
        if (_busy.value) return
        _busy.value = true
        viewModelScope.launch {
            try { action(); _error.value = null }
            catch (e: CancellationException) { throw e }
            catch (e: Exception) { _error.value = "Не вдалося зберегти зміни. Перевір, чи існує вибрана гра." }
            finally { _busy.value = false }
        }
    }
}
