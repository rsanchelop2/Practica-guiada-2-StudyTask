package es.mjsplayground.pmdm.studytask.ui.viewModel

import android.app.Application
import android.util.Log
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import es.mjsplayground.pmdm.studytask.StudyTask
import es.mjsplayground.pmdm.studytask.dao.TaskDao
import es.mjsplayground.pmdm.studytask.database.StudyTaskDatabase
import es.mjsplayground.pmdm.studytask.repository.RoomTaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RoomTasksUiState(
    val tasks: List<StudyTask> = emptyList(),
    val isLoading: Boolean = true,
    val readError: String? = null
)

class RoomTasksViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = StudyTaskDatabase.getDatabase(application).taskDao()
    private val repository = RoomTaskRepository(dao)

    private val _uiState = MutableStateFlow(RoomTasksUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.observeAll()
                .catch { error ->
                    Log.e("StudyTask", "Error de lectura", error)
                    _uiState.update {
                        it.copy(isLoading = false,
                            readError = "No se pudieron leer las tareas.")
                    }
                }
                .collect { tasks ->
                    _uiState.update {
                        it.copy(tasks = tasks, isLoading = false, readError = null)
                    }
                }
        }
    }
}