package com.example.apitycoon

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // This links the Kotlin file to your XML layout
        setContentView(R.layout.activity_main)

        // 1. Find the TextView by its ID
        val myTextView = findViewById<TextView>(R.id.myTextView)

        // 2. Set the text
        myTextView.text = "Hello, World!"
    }
}