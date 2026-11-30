package com.example.seccion_2_4_contador_fin

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.seccion_2_4_contador_fin.ui.theme.UT2ComposePYProfeTheme

// Fichero de la tarea 2, Pulsaciones
class MainActivityContador : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("MiApp", "onCreate")
        enableEdgeToEdge()
        setContent {
            PantallaContador()
        }
    }

    // Sección 4, bloque 3, ciclo de vida de la actividad
    override fun onStart() {
        super.onStart()
        Log.d("MiApp", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("MiApp", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("MiApp", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("MiApp", "onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d("MiApp", "onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("MiApp", "onDestroy")
    }

}

@Composable
fun PantallaContador() {
    UT2ComposePYProfeTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Contador(modifier = Modifier.padding(innerPadding))
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun PantallaContadorPreview() {
    PantallaContador()
}

@Composable
fun Contador(modifier: Modifier = Modifier) {

    // Sección 4, bloque 3, ciclo de vida de la actividad
    Log.d("MiApp", "Contador se ejecuta")

    var cuenta by rememberSaveable { mutableIntStateOf(0) }
    // Tarea 2.
    var pulsaciones by rememberSaveable { mutableIntStateOf(0) }

    val colorNumero = if (cuenta < 0) {
        MaterialTheme.colorScheme.error
    } else {
        MaterialTheme.colorScheme.onBackground
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Contador de Juan L.", style = MaterialTheme.typography.headlineMedium)
        Text(
            text = "$cuenta",
            style = MaterialTheme.typography.displayLarge,
            color = colorNumero
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {
                cuenta--
                pulsaciones++
            }) {
                Text("Restar")
            }
            Button(onClick = {
                cuenta++
                pulsaciones++
            }) {
                Text("Sumar")
            }
        }
        OutlinedButton(onClick = {
            cuenta = 0
            //pulsaciones++
        }) {
            Text("Reiniciar")
        }
        Text("Pulsaciones de Juan L.: $pulsaciones")
    }
}


