package com.example.fooddrivier.adapter
import com.example.fooddrivier.databinding.NotificationItemBinding
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView

class NotificationAdapter(private val notification: ArrayList<String>, private val notificationImage: ArrayList<Int>): RecyclerView.Adapter<NotificationAdapter.NotifactionViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NotifactionViewHolder {
        val binding = NotificationItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return NotifactionViewHolder(binding)

    }

    override fun onBindViewHolder(holder: NotifactionViewHolder, position: Int) {
    holder.bind(position)
    }

    override fun getItemCount(): Int =notification.size

    inner class NotifactionViewHolder(private val binding: NotificationItemBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(position: Int) {
            binding.apply {
                notificationtextview.text=notification[position]
                notificationimageview.setImageResource(notificationImage[position])
            }
        }

    }
}