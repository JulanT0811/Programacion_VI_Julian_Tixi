fun main() {
    println("Expedicion interdimensional")
    println("nombre del viajero?")
    val nombre = readlnOrNull() ?: "Viajero"

    println("Cantidad de portales:")
    val portales = readlnOrNull()?.toIntOrNull() ?: 0

    println("Costo por portal:")
    val costo = readlnOrNull()?.toDoubleOrNull() ?: 0.0

    println("Creditos disponibles:")
    val creditos = readlnOrNull()?.toDoubleOrNull() ?: 0.0

    val costoTotal = portales * costo
    val saldo = creditos - costoTotal

    println("Reporte")
    println("Viajero: $nombre")
    println("Costo total: $costoTotal")
    println("Saldo: $saldo")
}