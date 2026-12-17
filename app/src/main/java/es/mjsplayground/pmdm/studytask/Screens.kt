package es.mjsplayground.pmdm.studytask

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp

@Composable
fun TaskCard(task: StudyTask, modifier: Modifier = Modifier, onToggle: () -> Unit, onDelete: () -> Unit, onDetail: () -> Unit) {
    Card(modifier = modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(task.title, style = MaterialTheme.typography.titleMedium)
            Text(task.subject)
            TextButton(onClick = onDetail) { Text("Ver detalle") }
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = task.done, onCheckedChange = { onToggle() })
                Text(if (task.done) "Completada" else "Pendiente", Modifier.weight(1f))
                TextButton(onClick = onDelete) { Text("Eliminar") }
            }
        }
    }
}

@Composable
fun HomeScreen(tasks: List<StudyTask>, onToggle: (Long) -> Unit, onDelete: (Long) -> Unit, onNew: () -> Unit, onDetail: (Long) -> Unit) {
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Mi agenda", style = MaterialTheme.typography.headlineMedium)
        Text("Pendientes: ${tasks.count { !it.done }} · Completadas: ${tasks.count { it.done }}")
        Button(onClick = onNew) { Text("Nueva tarea") }
        if (tasks.isEmpty()) Text("No hay tareas")
        LazyColumn(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            items(tasks, key = { it.id }) { task -> TaskCard(task, onToggle = { onToggle(task.id) }, onDelete = { onDelete(task.id) }, onDetail = { onDetail(task.id) }) }
        }
    }
}


@Composable
fun DetailScreen(task: StudyTask?, onBack: () -> Unit) {
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        if (task == null) Text("Tarea no encontrada") else {
            Text(task.title, style = MaterialTheme.typography.headlineMedium)
            Text("Asignatura: ${task.subject}")
            Text(if (task.done) "Completada" else "Pendiente")
        }
        Button(onClick = onBack) { Text("Volver") }
    }
}

@Composable
fun NewTaskScreen(onSave: (String, String) -> Unit, onBack: () -> Unit) {
    var title by rememberSaveable { mutableStateOf("") }
    var subject by rememberSaveable { mutableStateOf("") }
    val valid = title.isNotBlank() && subject.isNotBlank()
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Nueva tarea", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(value = title, onValueChange = { title = it },
            label = { Text("Título") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        OutlinedTextField(value = subject, onValueChange = { subject = it },
            label = { Text("Asignatura") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
        if (!valid) Text("Completa ambos campos")
        Button(onClick = { onSave(title.trim(), subject.trim()) }, enabled = valid) { Text("Guardar") }
        OutlinedButton(onClick = onBack) { Text("Cancelar") }
    }
}