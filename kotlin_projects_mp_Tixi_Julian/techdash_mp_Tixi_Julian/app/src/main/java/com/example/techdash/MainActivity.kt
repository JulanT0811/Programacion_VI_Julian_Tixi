package com.example.techdash

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.techdash.ui.permisos.PantallaPermisos
import com.example.techdash.ui.theme.TechdashTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TechdashTheme {
                PantallaPermisos(
                    onTodosConcedidos = { /* en páginas siguientes aquí irá navController.navigate("dashboard") */ }
                )
            }
        }
    }
}
