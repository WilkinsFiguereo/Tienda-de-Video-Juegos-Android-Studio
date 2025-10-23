package com.wilkins.tienda

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class DetallesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.detalles)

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
            // Ya estamos en detalles
            Toast.makeText(this, "Ya estás en Detalles", Toast.LENGTH_SHORT).show()
        }

        findViewById<android.widget.TextView>(R.id.tv_contactanos).setOnClickListener {
            Toast.makeText(this, "Ir a Contáctanos", Toast.LENGTH_SHORT).show()
            // Aquí irías a la actividad de Contacto
        }

        // Acción del icono de perfil
        findViewById<android.widget.ImageView>(R.id.iv_profile).setOnClickListener {
            Toast.makeText(this, "Perfil de usuario", Toast.LENGTH_SHORT).show()
        }

        // Acción del botón Agregar al carrito
        findViewById<android.widget.Button>(R.id.btn_agregar_carrito).setOnClickListener {
            Toast.makeText(this, "Hollow Knight: Silksong agregado al carrito", Toast.LENGTH_SHORT).show()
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