package com.example.fooddrivier.fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SearchView
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fooddrivier.R
import com.example.fooddrivier.adapter.MenuAdapter
import com.example.fooddrivier.databinding.FragmentSearchBinding


class SearchFragment : Fragment() {
  private lateinit var binding: FragmentSearchBinding
  private lateinit var adapter: MenuAdapter
  private val originalMenuFoodName = listOf(
        "Pizza original", "Burger", "Hot dog", "pizza Chicken Ranch", "pizza Hot dog", "pizza SeaFood",
        "Pizza original", "Burger", "Hot dog", "pizza Chicken Ranch", "pizza Hot dog", "pizza SeaFood"

    )
 private  val originalMenuPrice = listOf("$15", "$10", "$9", "$14", "$12", "$18",
        "$15", "$10", "$9", "$14", "$12", "$18"
    )
 private val originalMenuImageview = listOf(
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
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    private val filteredMenuFoodName = mutableListOf<String>()
    private val filteredMenuPrice = mutableListOf<String>()
    private val filteredMenuImageview = mutableListOf<Int>()

        override fun onCreateView(
            inflater: LayoutInflater, container: ViewGroup?,
            savedInstanceState: Bundle?
        ): View? {
            binding= FragmentSearchBinding.inflate(inflater,container,false)
            adapter= MenuAdapter(filteredMenuFoodName,filteredMenuPrice,filteredMenuImageview)
            binding.menuRecyclerView.layoutManager= LinearLayoutManager(requireContext())
            binding.menuRecyclerView.adapter=adapter

            SetUpSearchView()
            showAllMenuItems()
            return binding.root
        }

    private fun showAllMenuItems() {
        filteredMenuFoodName.clear()
        filteredMenuPrice.clear()
        filteredMenuImageview.clear()

        filteredMenuFoodName.addAll(originalMenuFoodName)
        filteredMenuPrice.addAll(originalMenuPrice)
        filteredMenuImageview.addAll(originalMenuImageview)
        adapter.notifyDataSetChanged()
    }


    private fun SetUpSearchView() {
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {


            override fun onQueryTextSubmit(query: String): Boolean {
                filterMenuItems(query)
                return true
           }
            override fun onQueryTextChange(newText: String): Boolean {
                filterMenuItems(newText)
                return true
            }



        })



    }
    private fun filterMenuItems(query: String?) {
        filteredMenuFoodName.clear()
        filteredMenuPrice.clear()
        filteredMenuImageview.clear()

        originalMenuFoodName.forEachIndexed { index, foodName ->
            if (foodName.contains(query.toString(), ignoreCase = true)) {
                filteredMenuFoodName.add(foodName)
                filteredMenuPrice.add(originalMenuPrice[index])
                filteredMenuImageview.add(originalMenuImageview[index])
            }
            }
            adapter.notifyDataSetChanged()
    }

        companion object {

        }
    }
