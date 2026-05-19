package com.example.fooddrivier.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.fooddrivier.databinding.CartItemsBinding

class CartAdapter(private val cartItems: MutableList<String>,private val cartiemprice: MutableList<String>,private val cartimagee: MutableList<Int> ): RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

private val itemQuantities = IntArray(cartItems.size){1}

    @SuppressLint("SuspiciousIndentation")
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
         val binding = CartItemsBinding.inflate(LayoutInflater.from(parent.context), parent, false)
            return CartViewHolder(binding)
    }

    override fun getItemCount(): Int =cartItems.size


    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
      holder.bind(position)
    }

    inner class CartViewHolder(private val binding: CartItemsBinding): RecyclerView.ViewHolder(binding.root) {
        fun bind(position: Int) {
            val quantity = itemQuantities[position]

            binding.apply {
                cartfoodName.text = cartItems[position]
                Cartiemprice.text = cartiemprice[position]
                cartimage.setImageResource(cartimagee[position])
                cartitemquantity.text = quantity.toString()


                minnsbutton.setOnClickListener {deceaseQuantity(position)}
                plusebutton.setOnClickListener {increaseQuantity(position)}
                deletbutton.setOnClickListener {
                    val itemPosition = bindingAdapterPosition
                    if (itemPosition != RecyclerView.NO_POSITION) {
                        deletItem(itemPosition) }
                    else {
                        return@setOnClickListener
                          }
                      }

                }
            }

        fun increaseQuantity(position: Int) {
            if (itemQuantities[position] <  20) {
                itemQuantities[position]++
                binding.cartitemquantity.text = itemQuantities[position].toString()
            }
        }
        fun deceaseQuantity(position: Int) {
            if (itemQuantities[position] > 1) {
                itemQuantities[position]--
                binding.cartitemquantity.text = itemQuantities[position].toString()
            }
        }
        fun deletItem(position: Int){

            cartItems.removeAt(position)
            cartiemprice.removeAt(position)
            cartimagee.removeAt(position)
            notifyItemRemoved(position)
            notifyItemRangeChanged(position,cartItems.size)
        }


        }
    }






