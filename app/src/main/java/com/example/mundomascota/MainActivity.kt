package com.example.mundomascota

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import models.LoginRequest
import networks.RetrofitClient

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // === HUELLA QUE GIRA SUAVEMENTE ===
        val ivLogo = findViewById<ImageView>(R.id.ivLogo)
        val rotateAnimation = AnimationUtils.loadAnimation(this, R.anim.rotate_paw)
        ivLogo.startAnimation(rotateAnimation)

        val etUsuario = findViewById<TextInputEditText>(R.id.txtUsuario)
        val etPassword = findViewById<TextInputEditText>(R.id.txtPassword)

        // BOTÓN ACEPTAR (LOGIN)
        findViewById<MaterialButton>(R.id.btnAceptar).setOnClickListener {
            val usuario = etUsuario.text?.toString()?.trim().orEmpty()
            val password = etPassword.text?.toString()?.trim().orEmpty()

            if (usuario.isBlank() || password.isBlank()) {
                Toast.makeText(this, "Completa usuario y contraseña", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            CoroutineScope(Dispatchers.IO).launch {
                try {
                    val resp = RetrofitClient.apiService.login(
                        LoginRequest(usuario = usuario, contrasena = password)
                    )

                    withContext(Dispatchers.Main) {
                        if (resp.isSuccessful && resp.body()?.success == true) {
                            Toast.makeText(this@MainActivity, "¡Bienvenido!", Toast.LENGTH_SHORT).show()
                            startActivity(Intent(this@MainActivity, MenuActivity::class.java))
                            finish()
                        } else {
                            // si tu ApiResponse trae message, muestra ese
                            val msg = resp.body()?.message ?: "Usuario o contraseña incorrectos"
                            Toast.makeText(this@MainActivity, msg, Toast.LENGTH_SHORT).show()
                        }
                    }
                } catch (e: Exception) {
                    withContext(Dispatchers.Main) {
                        Toast.makeText(
                            this@MainActivity,
                            "Error de conexión: ${e.message}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }
            }
        }

        // BOTÓN CANCELAR
        findViewById<MaterialButton>(R.id.btnCancelar).setOnClickListener {
            finish()
        }

        // BOTÓN REGISTRARSE
        findViewById<android.widget.TextView>(R.id.tvRegistrarse).setOnClickListener {
            startActivity(Intent(this, RegistroActivity::class.java))
        }
    }
}
