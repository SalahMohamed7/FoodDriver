package com.example.fooddrivier.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fooddrivier.R
import com.example.fooddrivier.adapter.CartAdapter
import com.example.fooddrivier.adapter.MenuAdapter
import com.example.fooddrivier.databinding.FragmentMenubottomsheetBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import java.util.ArrayList

class MenuBottomSheetFragment : BottomSheetDialogFragment() {
    private lateinit var binding: FragmentMenubottomsheetBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? {
        binding= FragmentMenubottomsheetBinding.inflate(inflater,container,false)

        binding.menuBackButton.setOnClickListener {
            dismiss()
        }


        val menuFoodName = listOf(
            "Pizza original", "Burger", "Hot dog", "pizza Chicken Ranch", "pizza Hot dog", "pizza SeaFood",
            "Pizza original", "Burger", "Hot dog", "pizza Chicken Ranch", "pizza Hot dog", "pizza SeaFood"

        )
        val menuPrice = listOf("$15", "$10", "$9", "$14", "$12", "$18",
            "$15", "$10", "$9", "$14", "$12", "$18"
        )
        val menuImageview = listOf(
            R.drawable.pizzaoriginal,
            R.drawable.burger,
            R.drawable.hotdog,
            R.drawable.pizzachickenranch,
            R.drawable.pizzahotdog,
            R.drawable.pizzaseafood,
            R.drawable.pizzaoriginal,
            R.drawable.burger,
            R.drawable.hotdog,
            R.drawable.pizzachickenranch,
            R.drawable.pizzahotdog,
            R.drawable.pizzaseafood


        )

        val adapter = MenuAdapter(ArrayList(menuFoodName),ArrayList(menuPrice),ArrayList(menuImageview))
        binding.menuRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.menuRecyclerView.adapter = adapter





        return binding.root
    }

    companion object {

    }
}