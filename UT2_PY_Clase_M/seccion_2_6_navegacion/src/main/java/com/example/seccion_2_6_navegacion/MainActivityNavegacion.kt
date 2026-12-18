package com.example.seccion_2_6_navegacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.seccion_2_6_navegacion.ui.theme.UT2_PY_Clase_MTheme
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

class MainActivityNavegacion : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNavegacion()
        }
    }
} // Fin de MainActivityNavegacion

// CLAVE DE CADA PANTALLA (PARA NAVEGAR DE UNA A OTRA)
@Serializable
data object Inicio : NavKey

@Serializable
data class Mensaje(val texto: String) : NavKey

// Coordinador de navegación
@Composable
fun AppNavegacion() {
    val pilaPantallas = rememberNavBackStack(Inicio)

    fun volver() {
        if (pilaPantallas.size > 1) {
            pilaPantallas.removeLastOrNull()
        }
    }

    UT2_PY_Clase_MTheme {
        NavDisplay(
            backStack = pilaPantallas,
            onBack = { volver() },
            entryProvider = entryProvider {
                entry<Inicio> {
                    PantallaInicio(
                        onVerTexto = { texto ->
                            pilaPantallas.add(Mensaje(texto))
                        }
                    )
                }
                entry<Mensaje> { elementoPila ->
                    PantallaMensaje(
                      texto = elementoPila.texto,
                      onVolver = { volver() },
                      onAcerca = { }
                    )
                }
            }
        )
    }
}



@OptIn(ExperimentalMaterial3Api::class)
@Composable
//fun PantallaInicio() {
fun PantallaInicio(onVerTexto: (String) -> Unit) {
    var texto by rememberSaveable { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Navegación de Ernesto") })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(
                value = texto,
                onValueChange = { texto = it },
                label = { Text("Escribe un mensaje") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Button(onClick = {onVerTexto(texto) }) {
                Text("Ver mi texto")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaInicioPreview() {
    UT2_PY_Clase_MTheme {
        PantallaInicio(onVerTexto = {} )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
//fun PantallaMensaje() {
fun PantallaMensaje(
    texto: String,
    onVolver: () -> Unit,
    onAcerca: () -> Unit
) {

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tu mensaje") },
                navigationIcon = {
                    IconButton(onClick = onVolver) {
                        Icon(
                            painter = painterResource(R.drawable.ic_atras),
                            contentDescription = "Atrás"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Has escrito: $texto")
            Button(onClick = onAcerca) {
                Text("Acerca de")
            }
            Button(onClick = onVolver) {
                Text("Atrás")
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaMensajePreview() {
    UT2_PY_Clase_MTheme {
        PantallaMensaje(
            texto = "Hola",
            onVolver = {},
            onAcerca = {}
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaAcerca() {
    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Acerca de Ernesto") })
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun PantallaAcercaPreview() {
    UT2_PY_Clase_MTheme {
        PantallaAcerca()
    }
}

