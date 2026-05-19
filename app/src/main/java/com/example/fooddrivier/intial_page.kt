package com.example.fooddrivier

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class intial_page : AppCompatActivity( ) {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_intial_page)

        // Corrected Handler syntax and added missing braces
        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, Startscrean::class.java)
            startActivity(intent)
            finish()
        }, 3000) // 3000ms = 3 seconds
    }
}