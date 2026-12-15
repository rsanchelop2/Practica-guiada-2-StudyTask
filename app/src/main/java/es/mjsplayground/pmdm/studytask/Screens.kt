package es.mjsplayground.pmdm.studytask

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp

@Composable
fun TaskCard(task: StudyTask, modifier: Modifier = Modifier, onToggle: () -> Unit, onDelete: () -> Unit) {
    Card(modifier = modifier.fillMaxSize()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(task.title, style = MaterialTheme.typography.titleMedium)
            Text(task.subject)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = task.done, onCheckedChange = {onToggle()})
                Text(if (task.done) "Completada" else "Pendiente", Modifier.weight(1f))
                TextButton(onClick = onDelete) {Text("Eliminar")}
            }
        }
    }
}

@Composable
fun HomeScreen(tasks: List<StudyTask>, onToggle: (Long) -> Unit, onDelete: (Long) -> Unit) {
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Mi agenda", style = MaterialTheme.typography.headlineMedium)
        Text("Pendientes: ${tasks.count { !it.done }} · Completadas: ${tasks.count { it.done }}")
        if (tasks.isEmpty()) Text("No hay tareas")
        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(tasks, key = { it.id }) { task -> TaskCard(task, onToggle = { onToggle(task.id) }, onDelete = { onDelete(task.id) }) }
        }
    }
}