// MainActivity.kt — Sistema de Soporte Técnico (Componentes)
// Alumno: Julián Oswaldo Tixi Páez
package com.ute.componentes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import com.ute.componentes.ui.components.*

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                // ◀ CAMBIA AQUÍ para probar cada paso o ejercicio de Soporte Técnico:
                // EjercicioBasicoTextField()
                // EjercicioTrapecio()
                // CalculadoraCompra()
                // EjercicioBasicoTextFieldConteo()
                // ConteoConBoton()
                // EjercicioBasicoTextFieldFizzBuzz()
                // EjercicioBasicoCard()
                // EjercicioBasicoLazyColumn()
                // EjercicioBasicoScaffold()
                // EjercicioBasicoNavigationBar()
                // EjercicioBasicoDialog()

                // Proyecto Directorio de Técnicos de Soporte:
                // Paso01_TextFieldScreen()
                // Paso02_CardScreen()
                // Paso03_LazyColumnScreen()
                // Paso04_ScaffoldScreen()
                // Paso05_NavBarScreen()
                Paso06_DialogosScreen()   // ← paso activo

                // Ejercicios propuestos (Soporte Técnico):
                // E01_TareasScreen()
                // E02_PerfilScreen()
                // E03_CarritoScreen()
                // E04_SwipeToDismissScreen()
            }
        }
    }
}
