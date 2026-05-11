package com.kashtakala.app.ui.catalog

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.google.android.material.chip.Chip
import com.kashtakala.app.databinding.FragmentCatalogBinding
import com.kashtakala.app.viewmodel.CatalogViewModel

class CatalogFragment : Fragment() {
    private var _binding: FragmentCatalogBinding? = null
    private val binding get() = _binding!!
    private val viewModel: CatalogViewModel by viewModels()
    private lateinit var adapter: CatalogAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCatalogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        adapter = CatalogAdapter(
            onItemClick = { item ->
                startActivity(Intent(requireContext(), FurnitureDetailActivity::class.java).apply {
                    putExtra(FurnitureDetailActivity.EXTRA_ITEM_ID, item.id)
                })
            },
            onFavouriteClick = viewModel::toggleFavourite
        )
        binding.rvCatalog.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvCatalog.setHasFixedSize(true)
        binding.rvCatalog.adapter = adapter
        setupCategoryChips()
        viewModel.filteredItems.observe(viewLifecycleOwner) { items ->
            adapter.submitList(items)
            binding.layoutEmpty.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
        }
        viewModel.favouriteIds.observe(viewLifecycleOwner) { adapter.updateFavourites(it) }
    }

    private fun setupCategoryChips() {
        listOf("All", "Sofa", "Bed", "Cabinet", "Table", "Desk").forEachIndexed { index, category ->
            val chip = Chip(requireContext()).apply {
                text = category
                isCheckable = true
                isChecked = index == 0
                setOnClickListener { viewModel.filterByCategory(category) }
            }
            binding.chipGroupCategories.addView(chip)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
