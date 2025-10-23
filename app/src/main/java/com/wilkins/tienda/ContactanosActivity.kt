package com.wilkins.tienda

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ContactanosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.contactanos)

        // Configurar Toolbar
        val toolbar = findViewById<androidx.appcompat.widget.Toolbar>(R.id.top_toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // Navegación del menú superior
        findViewById<android.widget.TextView>(R.id.tv_inicio).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

        findViewById<android.widget.TextView>(R.id.tv_productos).setOnClickListener {
            val intent = Intent(this, ProductosActivity::class.java)
            startActivity(intent)
            finish()
        }

        findViewById<android.widget.TextView>(R.id.tv_detalles).setOnClickListener {
            val intent = Intent(this, DetallesActivity::class.java)
            startActivity(intent)
            finish()
        }

        findViewById<android.widget.TextView>(R.id.tv_contactanos).setOnClickListener {
            // Ya estamos en contactanos
            Toast.makeText(this, "Ya estás en Contáctanos", Toast.LENGTH_SHORT).show()
        }

        // Acción del icono de perfil
        findViewById<android.widget.ImageView>(R.id.iv_profile).setOnClickListener {
            Toast.makeText(this, "Perfil de usuario", Toast.LENGTH_SHORT).show()
        }

        // Acción del botón Enviar
        findViewById<android.widget.Button>(R.id.btn_enviar).setOnClickListener {
            val email = findViewById<android.widget.EditText>(R.id.et_email).text.toString()
            val mensaje = findViewById<android.widget.EditText>(R.id.et_mensaje).text.toString()

            if (email.isEmpty() || mensaje.isEmpty()) {
                Toast.makeText(this, "Por favor completa todos los campos", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Mensaje enviado correctamente", Toast.LENGTH_SHORT).show()
                // Limpiar campos
                findViewById<android.widget.EditText>(R.id.et_email).setText("")
                findViewById<android.widget.EditText>(R.id.et_mensaje).setText("")
            }
        }

        // Acciones del menú inferior
        findViewById<android.widget.LinearLayout>(R.id.menu_carrito).setOnClickListener {
            Toast.makeText(this, "Carrito de compras", Toast.LENGTH_SHORT).show()
        }

        findViewById<android.widget.LinearLayout>(R.id.menu_compras).setOnClickListener {
            Toast.makeText(this, "Historial de compras", Toast.LENGTH_SHORT).show()
        }

        findViewById<android.widget.LinearLayout>(R.id.menu_contacto).setOnClickListener {
            Toast.makeText(this, "Contacto y soporte", Toast.LENGTH_SHORT).show()
        }
    }
}