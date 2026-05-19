package com.example.fooddrivier

import android.R
import android.os.Bundle
import android.widget.ArrayAdapter
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.fooddrivier.databinding.ActivityChooseLocationBinding

class choose_locationActivity : AppCompatActivity() {
    private val binding: ActivityChooseLocationBinding by lazy {
        ActivityChooseLocationBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)

        val locationList = arrayOf("Cairo", "Alex", "Giza", "Gharbia","Aswan","Ismailia","Faiyum","Minya","Matruh","Damietta")
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, locationList)
        val autoCompleteTextView = binding.listOflocation
        autoCompleteTextView.setAdapter(adapter)



    }
}