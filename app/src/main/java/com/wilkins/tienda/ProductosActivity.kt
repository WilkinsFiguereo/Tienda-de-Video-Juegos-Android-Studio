package com.wilkins.tienda

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProductosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.productos)

        // Configurar Toolbar
        val toolbar = findViewById<androidx.appcompat.widget.Toolbar>(R.id.top_toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // Navegación del menú superior
        findViewById<android.widget.TextView>(R.id.tv_inicio).setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish() // Cierra esta actividad para volver al inicio
        }

        findViewById<android.widget.TextView>(R.id.tv_productos).setOnClickListener {
            // Ya estamos en productos
            Toast.makeText(this, "Ya estás en Productos", Toast.LENGTH_SHORT).show()
        }

        findViewById<android.widget.TextView>(R.id.tv_detalles).setOnClickListener {
            Toast.makeText(this, "Ir a Detalles", Toast.LENGTH_SHORT).show()
            // Aquí irías a la actividad de Detalles
            // val intent = Intent(this, DetallesActivity::class.java)
            // startActivity(intent)
        }

        findViewById<android.widget.TextView>(R.id.tv_contactanos).setOnClickListener {
            Toast.makeText(this, "Ir a Contáctanos", Toast.LENGTH_SHORT).show()
            // Aquí irías a la actividad de Contacto
            // val intent = Intent(this, ContactoActivity::class.java)
            // startActivity(intent)
        }

        // Acción del icono de perfil
        findViewById<android.widget.ImageView>(R.id.iv_profile).setOnClickListener {
            Toast.makeText(this, "Perfil de usuario", Toast.LENGTH_SHORT).show()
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