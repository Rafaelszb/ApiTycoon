package com.example.apitycoon

import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AudioActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.audio_main)

        val toggleEffects = findViewById<ImageView>(R.id.effectToggle)
        val toggleMusic = findViewById<ImageView>(R.id.musicToggle)
        val returnAudio = findViewById<ImageView>(R.id.returnAudio)

        toggleEffects.setOnClickListener {
            it.isSelected = !it.isSelected
        }

        toggleMusic.setOnClickListener {
            it.isSelected = !it.isSelected
        }

        returnAudio.setOnClickListener {
            val intent = Intent(this, ConfigActivity::class.java)
            startActivity(intent)
        }

    }
}