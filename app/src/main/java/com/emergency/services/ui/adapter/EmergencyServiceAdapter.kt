package com.emergency.services.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.emergency.services.data.model.EmergencyService
import com.emergency.services.databinding.ItemServiceBinding

class EmergencyServiceAdapter(
    private val onItemClick: (EmergencyService) -> Unit
) : ListAdapter<EmergencyService, EmergencyServiceAdapter.ViewHolder>(DiffCallback) {
    
    class ViewHolder(private val binding: ItemServiceBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(service: EmergencyService, onItemClick: (EmergencyService) -> Unit) {
            binding.tvServiceName.text = service.name
            binding.tvServiceCategory.text = service.category
            binding.tvServiceAddress.text = service.address
            binding.tvServicePhone.text = service.phone
            
            binding.root.setOnClickListener {
                onItemClick(service)
            }
            
            val iconRes = when (service.category.lowercase()) {
                "hospital" -> android.R.drawable.ic_menu_help
                "police" -> android.R.drawable.ic_secure
                "fire" -> android.R.drawable.ic_notification_overlay
                else -> android.R.drawable.ic_dialog_info
            }
            binding.ivServiceIcon.setImageResource(iconRes)
        }
    }
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemServiceBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val service = getItem(position)
        holder.bind(service, onItemClick)
    }
    
    companion object DiffCallback : DiffUtil.ItemCallback<EmergencyService>() {
        override fun areItemsTheSame(oldItem: EmergencyService, newItem: EmergencyService): Boolean {
            return oldItem.id == newItem.id
        }
        
        override fun areContentsTheSame(oldItem: EmergencyService, newItem: EmergencyService): Boolean {
            return oldItem == newItem
        }
    }
}