package com.example.apitycoon

import android.annotation.SuppressLint
import android.media.Image
import android.os.Bundle
import android.view.View
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class InGameActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.ingame_main)

        val hardwareIcon = findViewById<ImageView>(R.id.hardware_icon)
        val softwareIcon = findViewById<ImageView>(R.id.software_icon)
        val marketingIcon = findViewById<ImageView>(R.id.marketing_icon)

        val hardwareContainer = findViewById<ConstraintLayout>(R.id.hardwareContainer)
        val softwareContainer = findViewById<ConstraintLayout>(R.id.softwareContainer)
        val marketingContainer = findViewById<ConstraintLayout>(R.id.marketingContainer)

        val closeHardware = findViewById<ImageView>(R.id.closeHardware)
        val closeSoftware = findViewById<ImageView>(R.id.closeSoftware)
        val closeMarketing = findViewById<ImageView>(R.id.closeMarketing)

        val dimView = findViewById<View>(R.id.dimView)

        hardwareIcon.setOnClickListener {
            hardwareContainer.visibility = View.VISIBLE
            dimView.visibility = View.VISIBLE        }

        closeHardware.setOnClickListener {
            hardwareContainer.visibility = View.GONE
            dimView.visibility = View.GONE
        }

        softwareIcon.setOnClickListener {
            softwareContainer.visibility = View.VISIBLE
            dimView.visibility = View.VISIBLE
        }

        closeSoftware.setOnClickListener {
            softwareContainer.visibility = View.GONE
            dimView.visibility = View.GONE
        }

        marketingIcon.setOnClickListener {
            marketingContainer.visibility = View.VISIBLE
            dimView.visibility = View.VISIBLE
        }

        closeMarketing.setOnClickListener {
            marketingContainer.visibility = View.GONE
            dimView.visibility = View.GONE
        }

    }
}