package models

data class CompraRequest(
    val usuarioId: String,
    val productos: String,
    val telefono: Int,
    val total: Double
)