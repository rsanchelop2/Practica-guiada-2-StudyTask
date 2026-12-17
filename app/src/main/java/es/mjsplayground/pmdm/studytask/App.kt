package es.mjsplayground.pmdm.studytask

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

@Serializable object Home
@Serializable object NewTask
@Serializable data class Detail(val id: Long)
@Composable
fun App() {
    var tasks by remember { mutableStateOf(SampleTask()) }
    var nextId by remember { mutableStateOf(3L) }
    val nav = rememberNavController()
    Scaffold { padding ->
        NavHost(nav, startDestination = Home, modifier = Modifier.padding(padding)) {
            composable<Home> {
                HomeScreen(tasks,
                    onToggle = { id -> tasks = tasks.map { if (it.id == id) it.copy(done = !it.done) else it } },
                    onDelete = { id -> tasks = tasks.filter { it.id != id } },
                    onNew = { nav.navigate(NewTask) },
                    onDetail = { nav.navigate(Detail(it)) })
            }
            composable<NewTask> { NewTaskScreen(onSave = { title, subject ->
                tasks = tasks + StudyTask(nextId++, title, subject)
                nav.popBackStack()
            }, onBack = { nav.popBackStack() }) }
            composable<Detail> { entry ->
                val id = entry.toRoute<Detail>().id
                DetailScreen(tasks.find { it.id == id }, onBack = { nav.popBackStack() })
            }
        }
    }
}