package com.example.fooddrivier

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.findNavController
import androidx.navigation.ui.setupWithNavController
import com.example.fooddrivier.databinding.ActivityMainBinding
import com.example.fooddrivier.fragment.notification_bottom_Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    @SuppressLint("SuspiciousIndentation")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding=ActivityMainBinding.inflate(layoutInflater)

        setContentView(binding.root)
     val navController : NavController = findNavController(R.id.fragmentContainerView2)
     val bottom_nav :BottomNavigationView = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
        bottom_nav.setupWithNavController(navController)
        binding.notifactionbell.setOnClickListener {
        val bottomSheetDialog= notification_bottom_Fragment()
        bottomSheetDialog.show(supportFragmentManager,"test")

        }
    }
    }
