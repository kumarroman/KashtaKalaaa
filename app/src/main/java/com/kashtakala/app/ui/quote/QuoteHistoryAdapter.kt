package com.kashtakala.app.ui.quote

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.kashtakala.app.R
import com.kashtakala.app.data.db.entities.QuoteEntity
import com.kashtakala.app.databinding.ItemQuoteHistoryBinding

class QuoteHistoryAdapter(
    private val onDelete: (QuoteEntity) -> Unit
) : RecyclerView.Adapter<QuoteHistoryAdapter.ViewHolder>() {
    private var items = listOf<QuoteEntity>()

    fun submitList(newItems: List<QuoteEntity>) {
        items = newItems
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(ItemQuoteHistoryBinding.inflate(LayoutInflater.from(parent.context), parent, false))
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = items.getOrNull(position) ?: return
        val context = holder.itemView.context
        holder.binding.tvCustomerName.text = item.customerName
        holder.binding.tvDate.text = item.dateString
        holder.binding.tvFurnitureType.text = context.getString(R.string.quote_item_type, item.furnitureType, item.woodType)
        holder.binding.tvMaterialLabour.text = context.getString(R.string.quote_item_parts, item.materialCost, item.labourCost)
        holder.binding.tvTotal.text = context.getString(R.string.quote_total_value, item.totalCost)
        holder.binding.btnDelete.setOnClickListener { onDelete(item) }
    }

    override fun getItemCount(): Int = items.size

    class ViewHolder(val binding: ItemQuoteHistoryBinding) : RecyclerView.ViewHolder(binding.root)
}
