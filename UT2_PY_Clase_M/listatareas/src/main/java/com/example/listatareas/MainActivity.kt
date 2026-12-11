package com.example.listatareas

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button

import androidx.compose.material3.Card
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.listatareas.ui.theme.UT2_PY_Clase_MTheme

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

        )
    }

    var mostrarAnadir by remember { mutableStateOf(false) }

    // Para el diálogo
    var textoTarea by remember { mutableStateOf("") }
    var siguienteId by remember { mutableIntStateOf(3) }

    // Obtenemos el contexto (la propia pantalla)
    val contexto = LocalContext.current

    // Para borrar tarea
    var tareaABorrar by remember { mutableStateOf<Tarea?>(null) }

    // Para el menú de la TopAppBar
    var menuAbierto by remember { mutableStateOf(false) }

    UT2_PY_Clase_MTheme {
        Scaffold(
            modifier = Modifier.fillMaxSize(),
            topBar = {
                TopAppBar(
                    title = { Text("Lista de tareas") },
                    actions = {
                        Box() {
                            IconButton(onClick = { menuAbierto = true }) {
                                Icon(
                                    painter = painterResource(R.drawable.ic_more_vert),
                                    contentDescription = "Borrar tarea"
                                )
                            }
                            DropdownMenu(
                                expanded = menuAbierto,
                                onDismissRequest = { menuAbierto = false}
                            ) {
                                DropdownMenuItem(
                                    text = { Text("Borrar completadas") },
                                    onClick = {
                                        tareas.removeAll { it.hecha }
                                        menuAbierto = false
                                    }
                                )
                            }
                        }
                    }
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { mostrarAnadir = true}
                ) {
                    Icon(
                        painter = painterResource(R.drawable.ic_add),
                        contentDescription = "Añadir tarea"
                    )
                }
            }
        ) { innerPadding ->
            LazyColumn(
                modifier = Modifier.padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Recorremos la lista de tareas
                items(tareas, key={it.id}){ tarea ->
                    FilaTarea(
                        tarea,
                        onCambiar = { marcada ->
                            val i = tareas.indexOf(tarea)
                            tareas[i] = tarea.copy(hecha = marcada)
                        },
                        onBorrar = { tareaABorrar = tarea},
                    )
                }
            }
        } // Fin del Scaffold

        if (mostrarAnadir) {
            AlertDialog(
                onDismissRequest = {
                    mostrarAnadir = false
                    textoTarea = ""
                },
                title = { Text("Nueva tarea:") },
                text = {
                    OutlinedTextField(
                        value = textoTarea,
                        onValueChange = { textoTarea = it },
                        label = { Text("Descripción de la tarea") },
                        singleLine = true
                    )
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            tareas.add(Tarea(siguienteId, textoTarea.trim()))
                            siguienteId++
                            textoTarea = ""
                            mostrarAnadir = false
                            Toast.makeText(contexto, "Tarea añadida", Toast.LENGTH_LONG).show()
                        }
                    ) {
                        Text("Añadir")
                    }
                },
                dismissButton = {
                    Button(
                        onClick = {
                            textoTarea = ""
                            mostrarAnadir = false
                        }
                    ) {
                        Text("Cancelar")
                    }
                }
            )
        }

        // Confirmación de borrado
        val aBorrar = tareaABorrar
        if (aBorrar != null) {
            AlertDialog(
                onDismissRequest = {
                    tareaABorrar = null
                },
                title = { Text("Borrar tarea:") },
                text = {
                    Text("¿Borrar ${aBorrar.titulo}?")
                },
                confirmButton = {
                    TextButton(
                        onClick = {
                            tareas.remove(aBorrar)
                            tareaABorrar = null
                        }
                    ) {
                        Text("Eliminar")
                    }
                },
                dismissButton = {
                    Button(
                        onClick = {
                            tareaABorrar = null
                        }
                    ) {
                        Text("Cancelar")
                    }
                }
            )
        }
    } // Find el tema
} // Fin de pantalla tareas

@Composable
fun FilaTarea(
    tarea: Tarea,
    onCambiar: (Boolean) -> Unit,
    onBorrar: () -> Unit
) {
    Card(modifier= Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(checked = tarea.hecha, onCheckedChange = onCambiar)
            Text(
                text = tarea.titulo,
                //modifier = Modifier.padding(16.dp),
                modifier = Modifier.weight(1f),
                textDecoration = if (tarea.hecha) TextDecoration.LineThrough else null
            )
            IconButton(onClick = onBorrar) {
                Icon(
                    painter = painterResource(R.drawable.ic_delete),
                    contentDescription = "Borrar tarea"
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TareasPreview() {
    PantallaTareas()
}