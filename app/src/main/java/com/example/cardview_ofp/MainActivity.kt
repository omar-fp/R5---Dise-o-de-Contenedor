package com.example.cardview_ofp

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val cardCat = findViewById<CardView>(R.id.cardCat)
        val cardMapache = findViewById<CardView>(R.id.cardMapache)
        val cardDog = findViewById<CardView>(R.id.cardDog)
        val cardPsyduck = findViewById<CardView>(R.id.cardPsyduck)

        cardCat.setOnClickListener {
            val titulo = findViewById<TextView>(R.id.txtTitleCat).text.toString()
            val descripcion = findViewById<TextView>(R.id.txtDescCat).text.toString()
            enviarDatos(R.drawable.cat_img, titulo, descripcion)
        }

        cardMapache.setOnClickListener {
            val titulo = findViewById<TextView>(R.id.txtTitleMapache).text.toString()
            val descripcion = findViewById<TextView>(R.id.txtDescMapache).text.toString()
            enviarDatos(R.drawable.rc2_img, titulo, descripcion)
        }

        cardDog.setOnClickListener {
            val titulo = findViewById<TextView>(R.id.txtTitleDog).text.toString()
            val descripcion = findViewById<TextView>(R.id.txtDescDog).text.toString()
            enviarDatos(R.drawable.dog_img, titulo, descripcion)
        }

        cardPsyduck.setOnClickListener {
            val titulo = findViewById<TextView>(R.id.txtTitlePsyduck).text.toString()
            val descripcion = findViewById<TextView>(R.id.txtDescPsyduck).text.toString()
            enviarDatos(R.drawable.pd_img, titulo, descripcion)
        }
    }

    private fun enviarDatos(imagenResId: Int, titulo: String, descripcion: String) {
        val intent = Intent(this, Activity2::class.java).apply {
            putExtra("IMAGE", imagenResId)
            putExtra("TITLE", titulo)
            putExtra("DESC", descripcion)
        }
        startActivity(intent)
    }
}