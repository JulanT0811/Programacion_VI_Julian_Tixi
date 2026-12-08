// MainActivity.kt — Sistema de Soporte Técnico (Catálogo)
// Alumno: Julián Oswaldo Tixi Páez
package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.example.myapplication.ui.Paso01_ViewModelScreen
import com.example.myapplication.ui.Paso02_UiStateScreen
import com.example.myapplication.ui.Paso03_NavigationScreen
import com.example.myapplication.ui.Paso04_DetalleScreen
import com.example.myapplication.ui.Paso05_RetrofitScreen
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Box(modifier = Modifier.padding(innerPadding)) {
                        // ◀ CAMBIA AQUÍ para probar cada paso del Catálogo de Soporte Técnico:
                        // Paso01_ViewModelScreen()
                        // Paso02_UiStateScreen()
                        Paso03_NavigationScreen() // ← paso activo (incluye Paso 4 al tocar un recurso)
                        // Paso04_DetalleScreen(productoId = 1, onVolver = {})
                        // Paso05_RetrofitScreen()
                    }
                }
            }
        }
    }
}
