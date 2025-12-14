package models

data class ApiResponse(
    val success: Boolean,
    val message: String,
    val usuario: Any? = null
)
