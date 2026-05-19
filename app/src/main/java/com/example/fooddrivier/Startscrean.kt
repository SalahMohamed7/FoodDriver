package com.example.fooddrivier

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fooddrivier.databinding.ActivityMainBinding
import com.example.fooddrivier.databinding.ActivityStartscreanBinding



class Startscrean : AppCompatActivity() {
    private val binding: ActivityStartscreanBinding by lazy {
        ActivityStartscreanBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
       binding.nextBotton.setOnClickListener {
           val intent = Intent(this, loginActivity::class.java)
           startActivity(intent)
       }
    }
}