package models

import com.google.gson.annotations.SerializedName


data class UsuarioRequest(
    val cedula: String,
    val usuario: String,
    val contrasena: String,
    val nombre: String,
    val primerApellido: String,
    val segundoApellido: String,
    val fechaNacimiento: String,
    val correo: String,
    val telefono: String? = null // opcional
)
