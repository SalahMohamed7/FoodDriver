package com.example.fooddrivier.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.fooddrivier.R
import com.example.fooddrivier.adapter.NotificationAdapter
import com.example.fooddrivier.databinding.FragmentNotifactionBottomBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class notification_bottom_Fragment : BottomSheetDialogFragment() {
private lateinit var binding: FragmentNotifactionBottomBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding= FragmentNotifactionBottomBinding.inflate(inflater,container,false)
        binding.notificationBack.setOnClickListener {
            dismiss()
        }
        val notifications = listOf("Your Order has been Canceled Successfully", "Your Order has been taken by the driver", "Congrats! Your Order Placed")
        val notificationImages = listOf(R.drawable.emoij, R.drawable.noun_driver_4636868, R.drawable.congrats)
        val adapter = NotificationAdapter(ArrayList(notifications),ArrayList( notificationImages))
        binding.notificationRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.notificationRecyclerView.adapter = adapter

        return binding.root
    }

    companion object {

    }
}