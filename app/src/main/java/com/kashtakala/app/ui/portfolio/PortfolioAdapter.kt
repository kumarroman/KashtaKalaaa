package com.kashtakala.app.ui.portfolio

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.kashtakala.app.R
import com.kashtakala.app.data.db.entities.PortfolioEntity
import com.kashtakala.app.databinding.ItemPortfolioPhotoBinding

class PortfolioAdapter(
    private val onLongPress: (PortfolioEntity) -> Unit
) : RecyclerView.Adapter<PortfolioAdapter.ViewHolder>() {
    private var items = listOf<PortfolioEntity>()

    fun submitList(newItems: List<PortfolioEntity>) {
        items = newItems
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(ItemPortfolioPhotoBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items.getOrNull(position) ?: return
        Glide.with(holder.itemView.context)
            .load(item.photoUri)
            .centerCrop()
            .placeholder(R.drawable.placeholder_furniture)
            .error(R.drawable.placeholder_furniture)
            .into(holder.binding.imgPhoto)
        holder.binding.imgPhoto.setOnLongClickListener {
            onLongPress(item)
            true
        }
    }

    override fun getItemCount(): Int = items.size

    class ViewHolder(val binding: ItemPortfolioPhotoBinding) : RecyclerView.ViewHolder(binding.root)
}
