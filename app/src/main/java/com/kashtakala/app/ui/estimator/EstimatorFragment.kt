package com.kashtakala.app.ui.estimator

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.google.android.material.snackbar.Snackbar
import com.kashtakala.app.MainActivity
import com.kashtakala.app.R
import com.kashtakala.app.databinding.FragmentEstimatorBinding
import com.kashtakala.app.viewmodel.EstimatorViewModel

class EstimatorFragment : Fragment() {
    private var _binding: FragmentEstimatorBinding? = null
    private val binding get() = _binding!!
    private val viewModel: EstimatorViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentEstimatorBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val adapter = ArrayAdapter.createFromResource(requireContext(), R.array.wood_types, android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerWood.adapter = adapter
        binding.btnCalculate.setOnClickListener { calculate() }
        binding.btnCreateQuote.setOnClickListener {
            viewModel.result.value?.let { result ->
                (activity as? MainActivity)?.openQuote(
                    result.totalMaterial,
                    result.woodType,
                    binding.inputFurnitureType.text.toString()
                )
            }
        }
        viewModel.result.observe(viewLifecycleOwner) { result ->
            binding.cardResult.visibility = if (result == null) View.GONE else View.VISIBLE
            result ?: return@observe
            binding.tvBaseArea.text = getString(R.string.base_area_value, result.baseArea)
            binding.tvVolume.text = getString(R.string.volume_value, result.volume)
            binding.tvWoodType.text = getString(R.string.wood_type_value, result.woodType)
            binding.tvWastage.text = getString(R.string.wastage_value, result.wastagePercent, result.wastageAmount)
            binding.tvTotalMaterial.text = getString(R.string.total_material_value, result.totalMaterial)
        }
    }

    override fun onResume() {
        super.onResume()
        (activity as? MainActivity)?.consumePendingFurnitureType()?.let { binding.inputFurnitureType.setText(it) }
    }

    private fun calculate() {
        val length = binding.inputLength.text.toString()
        val width = binding.inputWidth.text.toString()
        val height = binding.inputHeight.text.toString()
        viewModel.validateInputs(length, width, height)?.let {
            Snackbar.make(binding.root, it, Snackbar.LENGTH_SHORT).show()
            return
        }
        val woodType = binding.spinnerWood.selectedItem.toString()
        val parsedLength = length.toDoubleOrNull() ?: return
        val parsedWidth = width.toDoubleOrNull() ?: return
        val parsedHeight = height.toDoubleOrNull() ?: return
        viewModel.calculate(parsedLength, parsedWidth, parsedHeight, woodType)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
