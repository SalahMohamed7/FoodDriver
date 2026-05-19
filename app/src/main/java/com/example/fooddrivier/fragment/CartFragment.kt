package com.example.fooddrivier.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fooddrivier.R
import com.example.fooddrivier.adapter.CartAdapter
import com.example.fooddrivier.databinding.CartItemsBinding
import com.example.fooddrivier.databinding.FragmentCartBinding
import java.util.ArrayList


class CartFragment : Fragment() {
    private lateinit var binding: FragmentCartBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentCartBinding.inflate(layoutInflater,container,false)


        val cartfoodName = listOf("Pizza original", "Burger", "Hot dog", "pizza Chicken Ranch", "pizza Hot dog", "pizza SeaFood")
        val cartiemprice = listOf("$15", "$10", "$9", "$14", "$12", "$18")
        val Cartimage = listOf(R.drawable.pizzaoriginal, R.drawable.burger, R.drawable.hotdog, R.drawable.pizzachickenranch, R.drawable.pizzahotdog, R.drawable.pizzaseafood)

        val adapter = CartAdapter(ArrayList(cartfoodName),ArrayList(cartiemprice),ArrayList(Cartimage))
        binding.cartRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.cartRecyclerView.adapter = adapter









        return binding.root
    }

    companion object {

    }
}