package com.wilkins.tienda

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.menu)

        // Vinculamos el Toolbar
        val toolbar = findViewById<androidx.appcompat.widget.Toolbar>(R.id.top_toolbar)
        setSupportActionBar(toolbar)

        // Quitar título predeterminado
        supportActionBar?.setDisplayShowTitleEnabled(false)

        // Acciones del menú SUPERIOR
        findViewById<android.widget.TextView>(R.id.tv_inicio).setOnClickListener {
            // Ya estamos en Inicio
            Toast.makeText(this, "Ya estás en Inicio", Toast.LENGTH_SHORT).show()
        }

        findViewById<android.widget.TextView>(R.id.tv_productis).setOnClickListener {
            val intent = Intent(this, ProductosActivity::class.java)
            startActivity(intent)
        }

        findViewById<android.widget.TextView>(R.id.tv_detalles).setOnClickListener {
            val intent = Intent(this, DetallesActivity::class.java)
            startActivity(intent)
        }

        findViewById<android.widget.TextView>(R.id.tv_contactanos).setOnClickListener {
            val intent = Intent(this, ContactanosActivity::class.java)
            startActivity(intent)
        }

        // Acción del icono de perfil
        findViewById<android.widget.ImageView>(R.id.iv_profile).setOnClickListener {
            Toast.makeText(this, "Perfil de usuario", Toast.LENGTH_SHORT).show()
        }

        // Acción del banner
        findViewById<androidx.constraintlayout.widget.ConstraintLayout>(R.id.bannerContainer).setOnClickListener {
            Toast.makeText(this, "¡Oferta especial de Halloween! 🎃", Toast.LENGTH_SHORT).show()
        }

        // Acciones del menú INFERIOR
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