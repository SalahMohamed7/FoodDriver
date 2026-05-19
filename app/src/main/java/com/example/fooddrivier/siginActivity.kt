package com.example.fooddrivier

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fooddrivier.databinding.ActivitySiginBinding

class siginActivity : AppCompatActivity() {
    private val binding: ActivitySiginBinding by lazy {
        ActivitySiginBinding.inflate(layoutInflater)
    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        binding.alreadyHaveAccount.setOnClickListener {
            val intent = Intent(this, loginActivity::class.java)
            startActivity(intent)
        }
        binding.creatAccount.setOnClickListener {
            val intent = Intent(this, choose_locationActivity::class.java)
            startActivity(intent)
        }
    }
}