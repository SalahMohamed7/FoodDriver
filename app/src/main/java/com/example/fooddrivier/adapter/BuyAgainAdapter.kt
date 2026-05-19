package com.example.fooddrivier.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.fooddrivier.databinding.BuyAgainItemBinding

class BuyAgainAdapter(private val buyAgainFoodName: Array<String>,private val buyAgainPrice: Array<String>,private val buyAgainImage: Array<Int>)
    : RecyclerView.Adapter<BuyAgainAdapter.BuyAgainViewHolder>(){




    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BuyAgainViewHolder {
        val binding = BuyAgainItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return BuyAgainViewHolder(binding)
    }

    override fun onBindViewHolder(holder: BuyAgainViewHolder, position: Int) {
        holder.bind(buyAgainFoodName[position],buyAgainPrice[position],buyAgainImage[position])
    }


    override fun getItemCount(): Int = buyAgainFoodName.size



class BuyAgainViewHolder(private val binding: BuyAgainItemBinding):RecyclerView.ViewHolder(binding.root) {
    fun bind( foodname: String,foodprice: String,foodimage: Int) {
        binding.buyagainfoodname.text = foodname
        binding.buyagainprice.text = foodprice
        binding.buyagainfoodimage.setImageResource(foodimage)

    }

    }



}