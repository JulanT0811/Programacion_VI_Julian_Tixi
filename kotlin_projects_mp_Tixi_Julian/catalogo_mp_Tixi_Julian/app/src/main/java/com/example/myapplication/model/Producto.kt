// model/Producto.kt — Sistema de Soporte Técnico
// Alumno: Julián Oswaldo Tixi Páez
package com.example.myapplication.model

// Equipo o servicio de soporte local — usado en los pasos 1 al 4
data class Producto(
    val id: Int,
    val nombre: String,
    val precio: Double,
    val categoria: String,
    val stock: Int,
    val activo: Boolean = true
)

// Recurso de soporte de la API — mapea el JSON de los pasos 5 y 6
data class ProductoApi(
    val id: Int,
    val name: String,
    val slug: String = "",
    val price: String,
    val stock: Int = 0,
    val is_active: Boolean = true,
    val url_image: String = "",
    val category_name: String = ""
)

data class PaginatedResponse(
    val count: Int,
    val next: String?,
    val previous: String?,
    val results: List<ProductoApi>
)

// Catálogo local de equipos, repuestos y servicios de soporte técnico
val productosDeMuestra = listOf(
    Producto(1, "Router Cisco Catalyst 2960", 389.99, "Redes y Conectividad", 12),
    Producto(2, "Kit Mantenimiento Preventivo", 49.99, "Servicios Técnicos", 25),
    Producto(3, "Fuente de Poder 750W 80+", 119.50, "Repuestos Hardware", 0, activo = false),
    Producto(4, "Switch Administrable 24P PoE", 449.00, "Redes y Conectividad", 7),
    Producto(5, "SSD NVMe 1TB Empresarial", 129.99, "Almacenamiento", 18),
    Producto(6, "Licencia Antivirus Endpoint", 35.00, "Seguridad y Software", 45),
    Producto(7, "UPS Respaldo 1500VA", 215.00, "Energía y Respaldo", 9),
    Producto(8, "Cableado Estructurado Cat6A", 24.99, "Infraestructura", 60),
)
