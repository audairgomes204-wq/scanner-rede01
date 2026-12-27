package com.exemplo.scanner

import android.Manifest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface { TelaPrincipal() }
            }
        }
    }
}

@Composable
fun TelaPrincipal() {
    val context = LocalContext.current
    var resultado by remember { mutableStateOf("Toque no botão para medir") }

    val pedirPermissao = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { concedida ->
        resultado = if (concedida) {
            val rssi = rssiDoWifiAtual(context)
            val metros = distanciaEstimadaMetros(rssi)
            "Sinal: $rssi dBm\nDistância aproximada: ${"%.1f".format(metros)} m"
        } else {
            "Permissão de localização negada"
        }
    }

    Column(modifier = Modifier.padding(24.dp)) {
        Button(onClick = {
            pedirPermissao.launch(Manifest.permission.ACCESS_FINE_LOCATION)
        }) {
            Text("Medir distância do roteador")
        }
        Text(resultado, modifier = Modifier.padding(top = 16.dp))
    }
}
