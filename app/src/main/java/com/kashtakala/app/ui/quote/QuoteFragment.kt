package com.kashtakala.app.ui.quote

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.snackbar.Snackbar
import com.kashtakala.app.MainActivity
import com.kashtakala.app.R
import com.kashtakala.app.databinding.FragmentQuoteBinding
import com.kashtakala.app.viewmodel.QuoteViewModel

class QuoteFragment : Fragment() {
    private var _binding: FragmentQuoteBinding? = null
    private val binding get() = _binding!!
    private val viewModel: QuoteViewModel by viewModels()
    private lateinit var adapter: QuoteHistoryAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentQuoteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.spinnerWood.adapter = ArrayAdapter.createFromResource(requireContext(), R.array.wood_types, android.R.layout.simple_spinner_dropdown_item)
        adapter = QuoteHistoryAdapter { viewModel.deleteQuote(it) }
        binding.rvQuotes.layoutManager = LinearLayoutManager(requireContext())
        binding.rvQuotes.setHasFixedSize(true)
        binding.rvQuotes.adapter = adapter
        val watcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) = updateTotals()
            override fun afterTextChanged(s: Editable?) = Unit
        }
        listOf(binding.inputMaterialQty, binding.inputMaterialRate, binding.inputLabourRate, binding.inputDays).forEach { it.addTextChangedListener(watcher) }
        binding.btnSaveQuote.setOnClickListener { saveQuote() }
        viewModel.allQuotes.observe(viewLifecycleOwner) {
            adapter.submitList(it)
            binding.tvEmptyQuotes.visibility = if (it.isEmpty()) View.VISIBLE else View.GONE
        }
        viewModel.saveSuccess.observe(viewLifecycleOwner) { saved ->
            if (saved) {
                Snackbar.make(binding.root, "Quote saved", Snackbar.LENGTH_SHORT).show()
                viewModel.consumeSaveSuccess()
            }
        }
        viewModel.isSaving.observe(viewLifecycleOwner) { isSaving ->
            binding.btnSaveQuote.isEnabled = !isSaving
        }
    }

    override fun onResume() {
        super.onResume()
        val pending = (activity as? MainActivity)?.consumePendingQuoteValues()
        val qty = pending?.first
        val woodType = pending?.second
        val furnitureType = pending?.third
        qty?.let { binding.inputMaterialQty.setText(String.format("%.2f", it)) }
        furnitureType?.let { binding.inputFurnitureType.setText(it) }
        woodType?.let {
            val index = resources.getStringArray(R.array.wood_types).indexOf(it)
            if (index >= 0) binding.spinnerWood.setSelection(index)
        }
        updateTotals()
    }

    private fun updateTotals() {
        val qty = binding.inputMaterialQty.text.toString().toDoubleOrNull() ?: 0.0
        val materialRate = binding.inputMaterialRate.text.toString().toDoubleOrNull() ?: 0.0
        val labourRate = binding.inputLabourRate.text.toString().toDoubleOrNull() ?: 0.0
        val days = binding.inputDays.text.toString().toIntOrNull() ?: 0
        val calculation = viewModel.calculateQuote(qty, materialRate, labourRate, days)
        binding.tvMaterialTotal.text = getString(R.string.material_total_value, calculation.materialTotal)
        binding.tvLabourTotal.text = getString(R.string.labour_total_value, calculation.labourTotal)
        binding.tvGrandTotal.text = getString(R.string.grand_total_value, calculation.grandTotal)
    }

    private fun saveQuote() {
        if (!binding.btnSaveQuote.isEnabled) return
        val error = viewModel.validateQuoteForm(
            binding.inputCustomerName.text.toString(),
            binding.inputMaterialQty.text.toString(),
            binding.inputMaterialRate.text.toString(),
            binding.inputLabourRate.text.toString(),
            binding.inputDays.text.toString()
        )
        if (error != null) {
            Snackbar.make(binding.root, error, Snackbar.LENGTH_SHORT).show()
            return
        }
        val qty = binding.inputMaterialQty.text.toString().toDoubleOrNull() ?: return
        val materialRate = binding.inputMaterialRate.text.toString().toDoubleOrNull() ?: return
        val labourRate = binding.inputLabourRate.text.toString().toDoubleOrNull() ?: return
        val days = binding.inputDays.text.toString().toIntOrNull() ?: return
        val calc = viewModel.calculateQuote(
            qty,
            materialRate,
            labourRate,
            days
        )
        binding.btnSaveQuote.isEnabled = false
        viewModel.saveQuote(
            binding.inputCustomerName.text.toString(),
            binding.inputFurnitureType.text.toString(),
            binding.spinnerWood.selectedItem.toString(),
            qty,
            calc.materialTotal,
            calc.labourTotal
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
