package com.kashtakala.app.ui.catalog

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.kashtakala.app.R
import com.kashtakala.app.data.models.FurnitureItem
import com.kashtakala.app.databinding.ItemFurnitureCardBinding

class CatalogAdapter(
    private val onItemClick: (FurnitureItem) -> Unit,
    private val onFavouriteClick: (FurnitureItem, Boolean) -> Unit
) : RecyclerView.Adapter<CatalogAdapter.ViewHolder>() {
    private var items = listOf<FurnitureItem>()
    private var favouriteIds = setOf<Int>()

    fun submitList(newItems: List<FurnitureItem>) {
        items = newItems
        notifyDataSetChanged()
    }

    fun updateFavourites(ids: Set<Int>) {
        favouriteIds = ids
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemFurnitureCardBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items.getOrNull(position) ?: return
        val isFavourite = item.id in favouriteIds
        holder.binding.tvFurnitureName.text = item.name
        holder.binding.tvCategory.text = item.category
        holder.binding.imgHeart.setImageResource(if (isFavourite) R.drawable.ic_heart_filled else R.drawable.ic_heart_outline)
        Glide.with(holder.itemView.context)
            .load(item.imageResId)
            .centerCrop()
            .placeholder(R.drawable.placeholder_furniture)
            .error(R.drawable.placeholder_furniture)
            .into(holder.binding.imgFurniture)
        holder.itemView.setOnClickListener { onItemClick(item) }
        holder.binding.imgHeart.setOnClickListener { onFavouriteClick(item, !isFavourite) }
    }

    override fun getItemCount(): Int = items.size

    class ViewHolder(val binding: ItemFurnitureCardBinding) : RecyclerView.ViewHolder(binding.root)
}
