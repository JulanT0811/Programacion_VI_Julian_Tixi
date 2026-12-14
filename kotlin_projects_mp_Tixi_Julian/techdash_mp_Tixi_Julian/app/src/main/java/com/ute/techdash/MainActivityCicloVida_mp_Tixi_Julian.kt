// MainActivityCicloVida_mp_Tixi_Julian.kt — Sistema de Soporte Técnico
// Alumno: Julián Oswaldo Tixi Páez
package com.ute.techdash

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.ute.techdash.ui.theme.TechDashTheme

class MainActivityCicloVida : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        Log.d("CicloVidaSoporte", "onCreate")
        setContent {
            TechDashTheme {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("Soporte Técnico · Rota la pantalla y observa Logcat")
                }
            }
        }
    }
    override fun onStart()   { super.onStart();   Log.d("CicloVidaSoporte", "onStart") }
    override fun onResume()  { super.onResume();  Log.d("CicloVidaSoporte", "onResume") }
    override fun onPause()   { super.onPause();   Log.d("CicloVidaSoporte", "onPause") }
    override fun onStop()    { super.onStop();    Log.d("CicloVidaSoporte", "onStop") }
    override fun onDestroy() { super.onDestroy(); Log.d("CicloVidaSoporte", "onDestroy") }
    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        Log.d("CicloVidaSoporte", "onSaveInstanceState")
    }
}
