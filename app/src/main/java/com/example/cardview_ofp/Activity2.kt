package com.example.cardview_ofp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.ImageView
import android.widget.TextView

class Activity2 : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_2)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val imgDetail = findViewById<ImageView>(R.id.imgDetail)
        val txtTitle = findViewById<TextView>(R.id.txtDetailTitle)
        val txtDesc = findViewById<TextView>(R.id.txtDetailDesc)

        val imageResId = intent.getIntExtra("IMAGE", 0)
        val titleText = intent.getStringExtra("TITLE")
        val descText = intent.getStringExtra("DESC")

        if (imageResId != 0) {
            imgDetail.setImageResource(imageResId)
        }
        txtTitle.text = titleText
        txtDesc.text = descText
    }
}