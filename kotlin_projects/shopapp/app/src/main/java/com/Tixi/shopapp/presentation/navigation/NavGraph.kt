// presentation/navigation/NavGraph.kt
package com.Tixi.shopapp.presentation.navigation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.Tixi.shopapp.presentation.components.LoadingScreen
import com.Tixi.shopapp.presentation.ui.admin.AdminScaffold
import com.Tixi.shopapp.presentation.ui.admin.dashboard.DashboardScreen
import com.Tixi.shopapp.presentation.ui.admin.categories.CategoriesAdminScreen
import com.Tixi.shopapp.presentation.ui.admin.products.ProductsAdminScreen
import com.Tixi.shopapp.presentation.ui.admin.orders.OrderAdminDetailScreen
import com.Tixi.shopapp.presentation.ui.admin.orders.OrdersAdminScreen
import com.Tixi.shopapp.presentation.ui.auth.LoginScreen
import com.Tixi.shopapp.presentation.ui.auth.RegisterScreen
import com.Tixi.shopapp.presentation.ui.uipublic.cart.CartBottomSheet
import com.Tixi.shopapp.presentation.ui.uipublic.catalog.CatalogScreen
import com.Tixi.shopapp.presentation.ui.uipublic.home.HomeScreen
import com.Tixi.shopapp.presentation.ui.uipublic.product.ProductDetailScreen
import com.Tixi.shopapp.presentation.ui.client.orders.OrderDetailScreen
import com.Tixi.shopapp.presentation.ui.client.orders.OrdersScreen
import com.Tixi.shopapp.presentation.ui.client.profile.ProfileScreen
import com.Tixi.shopapp.presentation.viewmodel.AuthViewModel
import com.Tixi.shopapp.presentation.viewmodel.CartViewModel
import com.Tixi.shopapp.presentation.viewmodel.OrdersAdminViewModel
import com.Tixi.shopapp.theme.Surface
import com.Tixi.shopapp.theme.TextSecondary

@Composable
fun NavGraph(
    authViewModel: AuthViewModel,
    cartViewModel: CartViewModel = hiltViewModel(),
) {
    val navController     = rememberNavController()
    val isCheckingSession by authViewModel.isCheckingSession.collectAsState()
    val isAuthenticated   by authViewModel.isAuthenticated.collectAsState()
    val isStaff           by authViewModel.isStaff.collectAsState()
    val cartCount         by cartViewModel.totalItems.collectAsState()

    var showCart by remember { mutableStateOf(false) }
    var confirmedOrderId by remember { mutableStateOf<Int?>(null) }

    if (isCheckingSession) {
        LoadingScreen("Iniciando ShopApp...")
        return
    }

    val startDestination = when {
        !isAuthenticated -> Screen.Login.route
        isStaff          -> Screen.AdminDashboard.route
        else             -> Screen.Home.route
    }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute      = navBackStackEntry?.destination?.route

    val showBottomBar = currentRoute in listOf(
        Screen.Home.route,
        Screen.Catalog.route,
        Screen.Orders.route,
        Screen.Profile.route,
    )

    Scaffold(
        containerColor = Surface,
        bottomBar = {
            if (showBottomBar) {
                BottomNavBar(
                    navController = navController,
                    cartCount     = cartCount,
                    onCartClick   = { showCart = true }, // 🔥 clave
                )
            }
        },
    ) { innerPadding ->

        // 🔥 BottomSheet del carrito
        if (showCart) {
            CartBottomSheet(
                cartViewModel   = cartViewModel,
                isAuthenticated = isAuthenticated,
                onDismiss       = { showCart = false },
                onLoginRequired = {
                    showCart = false
                    navController.navigate(Screen.Login.route)
                },
                onOrderSuccess = { orderId ->
                    confirmedOrderId = orderId
                    showCart         = false
                },
            )
        }

        NavHost(
            navController    = navController,
            startDestination = startDestination,
            modifier         = Modifier.padding(innerPadding),
        ) {

            // ── LOGIN ───────────────────────────────
            composable(Screen.Login.route) {
                LoginScreen(
                    onLoginSuccess = { staff ->
                        val dest = if (staff) Screen.AdminDashboard.route else Screen.Home.route
                        navController.navigate(dest) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    },
                    onNavigateToRegister = { navController.navigate(Screen.Register.route) },
                    viewModel            = authViewModel,
                )
            }

            // ── REGISTER ────────────────────────────
            composable(Screen.Register.route) {
                RegisterScreen(
                    onRegisterSuccess = { staff ->
                        val dest = if (staff) Screen.AdminDashboard.route else Screen.Home.route
                        navController.navigate(dest) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    },
                    onNavigateToLogin = { navController.popBackStack() },
                    viewModel         = authViewModel,
                )
            }

            // ── HOME ───────────────────────────────
            composable(Screen.Home.route) {
                HomeScreen(
                    onProductClick = { id -> navController.navigate("product/$id") },
                    onCatalogClick = { navController.navigate(Screen.Catalog.route) },
                )
            }

            // ── CATALOGO ───────────────────────────
            composable(Screen.Catalog.route) {
                CatalogScreen(
                    onProductClick = { id -> navController.navigate("product/$id") },
                )
            }

            // ── DETALLE PRODUCTO ───────────────────
            composable(
                route     = "product/{id}",
                arguments = listOf(navArgument("id") { type = NavType.IntType }),
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getInt("id") ?: return@composable
                ProductDetailScreen(
                    productId     = id,
                    onBack        = { navController.popBackStack() },
                    cartViewModel = cartViewModel,
                )
            }

            // ── PEDIDOS ────────────────────────────
            composable(Screen.Orders.route) {
                if (!isAuthenticated) {
                    LaunchedEffect(Unit) {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Home.route)
                        }
                    }
                } else {
                    OrdersScreen(
                        onOrderClick = { id -> navController.navigate(Screen.OrderDetail().createRoute(id)) },
                    )
                }
            }

            // ── DETALLE PEDIDO ─────────────────────
            composable(
                route = Screen.OrderDetail().route,
                arguments = listOf(navArgument("id") { type = NavType.IntType }),
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getInt("id") ?: return@composable
                OrderDetailScreen(
                    orderId = id,
                    onBack = { navController.popBackStack() },
                )
            }

            // ── PERFIL ─────────────────────────────
            composable(Screen.Profile.route) {
                if (!isAuthenticated) {
                    LaunchedEffect(Unit) {
                        navController.navigate(Screen.Login.route) {
                            popUpTo(Screen.Home.route)
                        }
                    }
                } else {
                    ProfileScreen(
                        authViewModel = authViewModel,
                        onLogout = {
                            navController.navigate(Screen.Login.route) {
                                popUpTo(0) { inclusive = true }
                            }
                        },
                    )
                }
            }

            // ── ADMIN ──────────────────────────────
            composable(Screen.AdminDashboard.route) {
                if (!isStaff) {
                    LaunchedEffect(Unit) {
                        navController.navigate(Screen.Home.route) { popUpTo(0) }
                    }
                    return@composable
                }
                AdminScaffold(
                    currentRoute = Screen.AdminDashboard.route,
                    user = authViewModel.currentUser.collectAsState().value,
                    title = "Dashboard",
                    onNavClick = { route ->
                        navController.navigate(route) {
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    onStoreClick = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.AdminDashboard.route) { inclusive = false }
                        }
                    },
                    onLogout = {
                        authViewModel.logout()
                        navController.navigate(Screen.Login.route) { popUpTo(0) { inclusive = true } }
                    },
                ) { padding ->
                    Box(modifier = Modifier.padding(padding)) {
                        DashboardScreen(onNavigate = { route -> navController.navigate(route) })
                    }
                }
            }

            // ── ADMIN: CATEGORÍAS ───────────────────
            composable(Screen.AdminCategories.route) {
                if (!isStaff) {
                    LaunchedEffect(Unit) {
                        navController.navigate(Screen.Home.route) { popUpTo(0) }
                    }
                    return@composable
                }
                AdminScaffold(
                    currentRoute = Screen.AdminCategories.route,
                    user = authViewModel.currentUser.collectAsState().value,
                    title = "Categorías",
                    onNavClick = { route -> navController.navigate(route) { launchSingleTop = true } },
                    onStoreClick = { navController.navigate(Screen.Home.route) },
                    onLogout = {
                        authViewModel.logout()
                        navController.navigate(Screen.Login.route) { popUpTo(0) { inclusive = true } }
                    },
                ) { padding ->
                    Box(modifier = Modifier.padding(padding)) {
                        CategoriesAdminScreen()
                    }
                }
            }

            // ── ADMIN: PRODUCTOS ────────────────────
            composable(Screen.AdminProducts.route) {
                if (!isStaff) {
                    LaunchedEffect(Unit) {
                        navController.navigate(Screen.Home.route) { popUpTo(0) }
                    }
                    return@composable
                }
                AdminScaffold(
                    currentRoute = Screen.AdminProducts.route,
                    user = authViewModel.currentUser.collectAsState().value,
                    title = "Productos",
                    onNavClick = { route -> navController.navigate(route) { launchSingleTop = true } },
                    onStoreClick = { navController.navigate(Screen.Home.route) },
                    onLogout = {
                        authViewModel.logout()
                        navController.navigate(Screen.Login.route) { popUpTo(0) { inclusive = true } }
                    },
                ) { padding ->
                    Box(modifier = Modifier.padding(padding)) {
                        ProductsAdminScreen()
                    }
                }
            }

            // -- ADMIN: PEDIDOS ----------------------
            composable(Screen.AdminOrders.route) {
                if (!isStaff) {
                    LaunchedEffect(Unit) {
                        navController.navigate(Screen.Home.route) { popUpTo(0) }
                    }
                    return@composable
                }

                val ordersAdminVm: OrdersAdminViewModel = hiltViewModel()

                AdminScaffold(
                    currentRoute = Screen.AdminOrders.route,
                    user = authViewModel.currentUser.collectAsState().value,
                    title = "Pedidos",
                    onNavClick = { route ->
                        navController.navigate(route) { launchSingleTop = true }
                    },
                    onStoreClick = { navController.navigate(Screen.Home.route) },
                    onLogout = {
                        authViewModel.logout()
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    },
                ) { padding ->
                    Box(modifier = Modifier.padding(padding)) {
                        OrdersAdminScreen(
                            onOrderDetail = { id ->
                                navController.navigate("admin/orders/$id")
                            },
                            viewModel = ordersAdminVm,
                        )
                    }
                }
            }

            composable(
                route = "admin/orders/{id}",
                arguments = listOf(navArgument("id") { type = NavType.IntType }),
            ) { backStackEntry ->
                val id = backStackEntry.arguments?.getInt("id") ?: return@composable

                if (!isStaff) {
                    LaunchedEffect(Unit) {
                        navController.navigate(Screen.Home.route) { popUpTo(0) }
                    }
                    return@composable
                }

                val parentEntry = remember(backStackEntry) {
                    navController.getBackStackEntry(Screen.AdminOrders.route)
                }
                val ordersAdminVm: OrdersAdminViewModel = hiltViewModel(parentEntry)

                AdminScaffold(
                    currentRoute = Screen.AdminOrders.route,
                    user = authViewModel.currentUser.collectAsState().value,
                    title = "Detalle pedido #$id",
                    onNavClick = { route ->
                        navController.navigate(route) { launchSingleTop = true }
                    },
                    onStoreClick = { navController.navigate(Screen.Home.route) },
                    onLogout = {
                        authViewModel.logout()
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    },
                ) { padding ->
                    Box(modifier = Modifier.padding(padding)) {
                        OrderAdminDetailScreen(
                            orderId = id,
                            onBack = { navController.popBackStack() },
                            onStatusChange = { ordId, newStatus ->
                                ordersAdminVm.changeStatus(ordId, newStatus)
                            },
                        )
                    }
                }
            }

            // -- ADMIN: USUARIOS (placeholder M11) ---
            composable(Screen.AdminUsers.route) {
                if (!isStaff) {
                    LaunchedEffect(Unit) {
                        navController.navigate(Screen.Home.route) { popUpTo(0) }
                    }
                    return@composable
                }
                AdminScaffold(
                    currentRoute = Screen.AdminUsers.route,
                    user = authViewModel.currentUser.collectAsState().value,
                    title = "Usuarios",
                    onNavClick = { r ->
                        navController.navigate(r) { launchSingleTop = true }
                    },
                    onStoreClick = { navController.navigate(Screen.Home.route) },
                    onLogout = {
                        authViewModel.logout()
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    },
                ) { padding ->
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(padding),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text("Usuarios � pr�ximo m�dulo", color = TextSecondary)
                    }
                }
            }
        }
    }
}

@Composable
fun ScreenWithLogout(
    title: String,
    onLogout: () -> Unit,
    content: @Composable () -> Unit = {},
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {

        content()

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = title,
            style = MaterialTheme.typography.titleMedium,
        )

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onLogout) {
            Text("Cerrar sesión")
        }
    }
}
