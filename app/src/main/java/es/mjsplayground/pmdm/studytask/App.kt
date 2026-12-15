package es.mjsplayground.pmdm.studytask

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

@Composable
fun App() {
    Scaffold { padding ->
        Box(Modifier.padding(padding).fillMaxSize(),
            contentAlignment = Alignment.Center) {
            Text("Pendientes: ${SampleTask().count { it.done }}")
        }
    }
}