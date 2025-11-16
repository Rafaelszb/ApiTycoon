package com.example.apitycoon

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ChooseActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.choose_main)

        val returnChoose = findViewById<ImageView>(R.id.returnChoose)
        val comerceButton = findViewById<ImageView>(R.id.comerceButton)

        returnChoose.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        comerceButton.setOnClickListener {
            val intent = Intent(this, InGameActivity::class.java)
            startActivity(intent)
        }
}
}