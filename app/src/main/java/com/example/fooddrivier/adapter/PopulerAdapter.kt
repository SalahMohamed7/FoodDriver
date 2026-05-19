package com.example.fooddrivier.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.fooddrivier.databinding.PopulerItemBinding

class PopulerAdapter(private val itmes:List<String>,private val images:List<Int>,private val prices:List<String>): RecyclerView.Adapter<PopulerAdapter.PopulerViewHolder>() {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PopulerViewHolder {
            return PopulerViewHolder(PopulerItemBinding.inflate(LayoutInflater.from(parent.context), parent, false))

        }
        override fun onBindViewHolder(holder: PopulerViewHolder, position: Int) {
        val item = itmes[position]
        val image = images[position]
        val price = prices[position]

        holder.bind(item, image, price)
        }
        override fun getItemCount(): Int {
            return itmes.size //To change body of created functions use File | Settings | File Templates.

        }

        class PopulerViewHolder(private val binding: PopulerItemBinding): RecyclerView.ViewHolder(binding.root) {
            private val imagesviwe =binding.imageView5
            fun bind(item: String, image: Int, price:String) {
                binding.foodnamepopuler.text=item
                imagesviwe.setImageResource(image)
                binding.pricepopluer.text=price
            }


        }
    }