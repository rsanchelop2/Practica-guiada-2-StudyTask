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

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Serializable object Home
@Serializable object NewTask
@Serializable data class Detail(val id: Long)

@Composable
fun App(vm: TasksViewModel = viewModel()) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    val tasks = state.tasks
    val nav = rememberNavController()
    Scaffold { padding ->
        NavHost(nav, startDestination = Home, modifier = Modifier.padding(padding)) {
            composable<Home> {
                HomeScreen(tasks,
                    onToggle = vm::toggle,
                    onDelete = vm::delete,
                    onNew = { nav.navigate(NewTask) },
                    onDetail = { nav.navigate(Detail(it)) })
            }
            composable<NewTask> { NewTaskScreen(onSave = { title, subject ->
                if (vm.add(title, subject)) nav.popBackStack()
            }, onBack = { nav.popBackStack() }) }
            composable<Detail> { entry ->
                val id = entry.toRoute<Detail>().id
                DetailScreen(tasks.find { it.id == id }, onBack = { nav.popBackStack() })
            }
        }
    }
}