package com.example.listatareas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.listatareas.ui.theme.UT2_PY_Clase_MTheme
import java.nio.file.WatchEvent

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PantallaTareas()
        }
    }
}

data class Tarea(
    val id: Int,
    val titulo: String,
    val hecha: Boolean=false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PantallaTareas() {
    //val textos=listOf("Estudiar mucho compose","Comprar el pan","otra cosa")
    val tareas= remember {
        mutableStateListOf(
            Tarea(1,"Estudiar mucho compose"),
            Tarea(2,"Comprar pan"),
            Tarea(3,"Revisar tareas")
        )
    }

    UT2_PY_Clase_MTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = { TopAppBar(title = {Text("Lista de tareas")}) }) { innerPadding ->
            LazyColumn(
                modifier = Modifier.padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(tareas, key={it.id}){ tarea ->
                    FilaTarea(tarea)
                }
            }
        }
    }
}

@Composable
fun FilaTarea(tarea: Tarea) {
    Card(modifier= Modifier.fillMaxWidth()) {
        Text(
            text = tarea.titulo,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true)
@Composable
fun TareasPreview() {
    PantallaTareas()
}