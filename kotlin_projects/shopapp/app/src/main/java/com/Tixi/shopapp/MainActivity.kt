// MainActivity.kt — temporalmente inyectar el repositorio para probar
package com.Tixi.shopapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.Tixi.shopapp.domain.model.Category
import com.Tixi.shopapp.domain.repository.CategoryRepository
import com.Tixi.shopapp.theme.ShopAppTheme
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var categoryRepository: CategoryRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ShopAppTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    var categories by remember { mutableStateOf<List<Category>>(emptyList()) }
                    var status     by remember { mutableStateOf("Conectando...") }

                    LaunchedEffect(Unit) {
                        categoryRepository.getCategories()
                            .onSuccess {
                                categories = it
                                status     = "✅ ${it.size} categorías del backend"
                            }
                            .onFailure {
                                status = "❌ ${it.message}"
                            }
                    }

                    VerificationScreen(
                        connectionStatus = status,
                        categories       = categories,
                    )
                }
            }
        }
    }
}
