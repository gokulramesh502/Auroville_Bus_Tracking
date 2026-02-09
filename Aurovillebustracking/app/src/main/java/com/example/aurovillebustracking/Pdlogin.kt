package com.example.aurovillebustracking

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Pdlogin : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_pdlogin)
        findViewById<Button>(R.id.btnPassenger).setOnClickListener {
            startActivity(Intent(this, Passengerlog::class.java))

        }
        findViewById<Button>(R.id.btnDriver).setOnClickListener {
                startActivity(Intent(this, Driverlog::class.java))
        }

    }
}