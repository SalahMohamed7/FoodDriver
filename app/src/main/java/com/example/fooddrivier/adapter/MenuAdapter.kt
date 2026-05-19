package com.example.fooddrivier.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.fooddrivier.databinding.MenuItemBinding

class MenuAdapter(private val MenuItems: MutableList<String>,private val MenuPrice: MutableList<String>,private val MenuImage: MutableList<Int>): RecyclerView.Adapter<MenuAdapter.MenuViewHolder>(){


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MenuViewHolder {
        val binding = MenuItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MenuViewHolder(binding)
    }

    override fun getItemCount(): Int =MenuItems.size

    override fun onBindViewHolder(holder: MenuViewHolder, position: Int){


        holder.bind(position )

    }




    inner  class MenuViewHolder(private val binding: MenuItemBinding): RecyclerView.ViewHolder(binding.root) {
        fun bind(position: Int) {
            binding.apply {
                 menuFoodName.text = MenuItems[position]
                 menuPrice.text = MenuPrice[position]
                menuImageview.setImageResource(MenuImage[position])


            }
        }

    }
}

private fun MutableList<Int>.setImageResource(i: Int) {
                                        TODO("Not yet implemented")
}
