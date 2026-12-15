package es.mjsplayground.pmdm.studytask

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

@Composable
fun App() {
    var tasks by remember { mutableStateOf(SampleTask()) }
    Scaffold { padding ->
        Box(Modifier.padding(padding)) {
            HomeScreen(tasks,
                onToggle = { id -> tasks = tasks.map { if (it.id == id) it.copy(done = !it.done) else it } },
                onDelete = { id -> tasks = tasks.filter { it.id != id } })
        }
    }
}