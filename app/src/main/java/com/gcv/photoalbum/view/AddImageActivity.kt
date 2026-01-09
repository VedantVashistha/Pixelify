package com.gcv.photoalbum.view

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.gcv.photoalbum.databinding.ActivityAddImageBinding
import com.gcv.photoalbum.model.MyImages
import com.gcv.photoalbum.viewModel.MyImageViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AddImageActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAddImageBinding
    private lateinit var viewModel: MyImageViewModel
    private lateinit var imageLauncher: ActivityResultLauncher<Intent>
    private lateinit var selectedBitmap: Bitmap
    private var imageSelected = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddImageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[MyImageViewModel::class.java]
        registerImagePicker()

        binding.imageViewAddImage.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK,
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            imageLauncher.launch(intent)
        }

        binding.addImageButton.setOnClickListener {
            if (!imageSelected) {
                Toast.makeText(this, "Select image first", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            lifecycleScope.launch (Dispatchers.IO) {
                val title = binding.editTextAddTitle.text.toString()
                val desc = binding.editTextAddDescription.text.toString()
                val imgString = ConvertImage.convertToString(selectedBitmap)

                if (imgString != null) {
                    viewModel.insert(MyImages(title, desc, imgString))
                    withContext(Dispatchers.Main) { finish() }
                }
            }
        }

        binding.toolBarAddImage.setOnClickListener { finish() }
    }

    private fun registerImagePicker() {
        imageLauncher =
            registerForActivityResult(ActivityResultContracts.StartActivityForResult()) {
                if (it.resultCode == RESULT_OK && it.data?.data != null) {

                    val uri = it.data!!.data!!

                    selectedBitmap = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
                        val source = ImageDecoder.createSource(contentResolver, uri)
                        ImageDecoder.decodeBitmap(source)
                    } else {
                        MediaStore.Images.Media.getBitmap(contentResolver, uri)
                    }

                    binding.imageViewAddImage.setImageBitmap(selectedBitmap)
                    imageSelected = true
                }
            }
    }

}
