// models/Contacto.kt — Sistema de Soporte Técnico
// Alumno: Julián Oswaldo Tixi Páez
package com.ute.componentes.models

data class Contacto(
    val id:       Int,
    val nombre:   String,
    val email:    String,
    val telefono: String,
    val favorito: Boolean = false
)

// Directorio de técnicos y especialistas de Mesa de Ayuda (Soporte Técnico)
val contactosDeMuestra = listOf(
    Contacto(1, "Ana García (Redes L2)",     "ana.garcia@soporte.ec",    "+593 99 111 2222", favorito = true),
    Contacto(2, "Luis Martínez (Hardware)",  "luis.martinez@soporte.ec", "+593 99 333 4444"),
    Contacto(3, "María López (Servidores)",  "maria.lopez@soporte.ec",   "+593 99 555 6666", favorito = true),
    Contacto(4, "Carlos Ruiz (HelpDesk L1)", "carlos.ruiz@soporte.ec",   "+593 99 777 8888"),
    Contacto(5, "Sofía Torres (Seguridad)",  "sofia.torres@soporte.ec",  "+593 99 999 0000"),
    Contacto(6, "Pedro Mora (Linux / DB)",   "pedro.mora@soporte.ec",    "+593 98 111 2222"),
    Contacto(7, "Elena Vega (Cloud / SLA)",  "elena.vega@soporte.ec",    "+593 98 333 4444", favorito = true),
    Contacto(8, "Julian Tixi (Coordinador)", "julian.tixi@soporte.ec",   "+593 98 555 6666"),
)
