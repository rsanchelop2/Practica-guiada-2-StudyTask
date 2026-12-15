package es.mjsplayground.pmdm.studytask

import android.R
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun TaskCard(task: StudyTask, modifier: Modifier) {
    Card(modifier = modifier.fillMaxSize()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Text(task.title, style = MaterialTheme.typography.titleMedium)
            Text(task.subject)
            Text(if (task.done) "Completada" else "Pendiente")
        }
    }
}

@Composable
fun HomeScreen(tasks: List<StudyTask>) {
    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Agenda personal", style = MaterialTheme.typography.headlineMedium)
        Text("Pendientes: ${tasks.count { !it.done}} · Completadas: ${tasks.count { it.done}}")
    }
}