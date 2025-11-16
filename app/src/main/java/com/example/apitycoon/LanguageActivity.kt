package com.example.apitycoon

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class LanguageActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.language_main)

        val returnLanguage = findViewById<ImageView>(R.id.returnLanguage)
        val txtEnglish = findViewById<TextView>(R.id.english)
        val txtPortuguese = findViewById<TextView>(R.id.portuguese)
        val txtSpanish = findViewById<TextView>(R.id.spanish)

        returnLanguage.setOnClickListener {
            val intent = Intent(this, ConfigActivity::class.java)
            startActivity(intent)
        }

        val textViews = listOf(txtEnglish, txtPortuguese, txtSpanish)

        fun selectOnly(view: TextView) {
            textViews.forEach {
                it.isSelected = (it == view)
            }
        }

        selectOnly(txtEnglish)

        txtEnglish.setOnClickListener { selectOnly(txtEnglish) }
        txtPortuguese.setOnClickListener { selectOnly(txtPortuguese) }
        txtSpanish.setOnClickListener { selectOnly(txtSpanish) }
    }
}