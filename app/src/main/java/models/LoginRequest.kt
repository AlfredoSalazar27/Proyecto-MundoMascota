package models

data class LoginRequest(
    val usuario: String,
    val contrasena: String
)