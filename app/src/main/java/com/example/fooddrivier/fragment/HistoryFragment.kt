package com.example.fooddrivier.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fooddrivier.R
import com.example.fooddrivier.adapter.BuyAgainAdapter
import com.example.fooddrivier.databinding.FragmentHistoryBinding

class HistoryFragment : Fragment() {
  private lateinit var  binding: FragmentHistoryBinding
  private lateinit var buyAgainAdapter: BuyAgainAdapter


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentHistoryBinding.inflate(inflater,container,false)
        setUpRecyclerView()
        return binding.root
    }
private fun setUpRecyclerView() {
    val buyAgainFoodName = arrayOf("Pizza original", "Burger", "Hot dog", "pizza Chicken Ranch", "pizza Hot dog", "pizza SeaFood")
    val buyAgainPrice = arrayOf("$15", "$10", "$9", "$14", "$12", "$18")
    val buyAgainImage = arrayOf(
        R.drawable.pizzaoriginal,
        R.drawable.burger,
        R.drawable.hotdog,
        R.drawable.pizzachickenranch,
        R.drawable.pizzahotdog,
        R.drawable.pizzaseafood)
    buyAgainAdapter = BuyAgainAdapter(buyAgainFoodName,buyAgainPrice,buyAgainImage)
    binding.BuyAgainRecycleView.adapter = buyAgainAdapter
    binding.BuyAgainRecycleView.layoutManager = LinearLayoutManager(requireContext())



}
    companion object {

    }
}