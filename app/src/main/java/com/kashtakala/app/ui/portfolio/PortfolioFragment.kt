package com.kashtakala.app.ui.portfolio

import android.Manifest
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.content.pm.PackageManager
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.FileProvider
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.google.android.material.snackbar.Snackbar
import com.kashtakala.app.databinding.FragmentPortfolioBinding
import com.kashtakala.app.viewmodel.PortfolioViewModel
import java.io.File

class PortfolioFragment : Fragment() {
    private var _binding: FragmentPortfolioBinding? = null
    private val binding get() = _binding!!
    private val viewModel: PortfolioViewModel by viewModels()
    private lateinit var adapter: PortfolioAdapter
    private var tempCameraUri: Uri? = null

    private val requestPermissionLauncher = registerForActivityResult(ActivityResultContracts.RequestMultiplePermissions()) { permissions ->
        val cameraGranted = permissions[Manifest.permission.CAMERA] == true
        val mediaGranted = if (Build.VERSION.SDK_INT >= 33) permissions[Manifest.permission.READ_MEDIA_IMAGES] == true else permissions[Manifest.permission.READ_EXTERNAL_STORAGE] == true
        if (cameraGranted || mediaGranted) showPhotoSourceDialog() else showPermissionDeniedMessage()
    }

    private val galleryLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            try {
                requireContext().contentResolver.takePersistableUriPermission(it, Intent.FLAG_GRANT_READ_URI_PERMISSION)
            } catch (_: SecurityException) {
            }
            val uriString = it.toString()
            if (uriString.isNotBlank()) viewModel.addPhoto(uriString)
        }
    }

    private val cameraLauncher = registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) {
            val uriString = tempCameraUri?.toString().orEmpty()
            if (uriString.isNotBlank()) viewModel.addPhoto(uriString)
        }
    }

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentPortfolioBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        adapter = PortfolioAdapter { showDeleteConfirmation(it) }
        binding.rvPortfolio.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvPortfolio.setHasFixedSize(true)
        binding.rvPortfolio.adapter = adapter
        binding.fabAddPhoto.setOnClickListener { requestPhotoPermissions() }
        viewModel.allPhotos.observe(viewLifecycleOwner) { photos ->
            adapter.submitList(photos)
            binding.layoutEmpty.visibility = if (photos.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun requestPhotoPermissions() {
        val permissions = buildList {
            add(Manifest.permission.CAMERA)
            if (Build.VERSION.SDK_INT >= 33) add(Manifest.permission.READ_MEDIA_IMAGES) else add(Manifest.permission.READ_EXTERNAL_STORAGE)
        }
        requestPermissionLauncher.launch(permissions.toTypedArray())
    }

    private fun showPhotoSourceDialog() {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Add Photo")
            .setItems(arrayOf("Take Photo", "Choose from Gallery")) { _, which ->
                if (which == 0) openCamera() else galleryLauncher.launch("image/*")
            }
            .show()
    }

    private fun openCamera() {
        if (ContextCompat.checkSelfPermission(requireContext(), Manifest.permission.CAMERA) != PackageManager.PERMISSION_GRANTED) {
            Snackbar.make(binding.root, "Camera permission is needed to take a photo", Snackbar.LENGTH_SHORT).show()
            return
        }
        runCatching {
            val file = File.createTempFile("kashta_kala_", ".jpg", requireContext().cacheDir)
            tempCameraUri = FileProvider.getUriForFile(requireContext(), "${requireContext().packageName}.fileprovider", file)
            cameraLauncher.launch(tempCameraUri)
        }.onFailure {
            Snackbar.make(binding.root, "Unable to open camera", Snackbar.LENGTH_SHORT).show()
        }
    }

    private fun showDeleteConfirmation(photo: com.kashtakala.app.data.db.entities.PortfolioEntity) {
        MaterialAlertDialogBuilder(requireContext())
            .setTitle("Delete photo?")
            .setMessage("Remove this portfolio photo from the app.")
            .setNegativeButton("Cancel", null)
            .setPositiveButton("Delete") { _, _ -> viewModel.deletePhoto(photo) }
            .show()
    }

    private fun showPermissionDeniedMessage() {
        Snackbar.make(binding.root, "Camera or photo permission is needed to add work photos", Snackbar.LENGTH_LONG).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
