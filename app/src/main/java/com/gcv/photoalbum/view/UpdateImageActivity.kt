package com.gcv.photoalbum.view

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import com.gcv.photoalbum.databinding.ActivityUpdateImageBinding
import com.gcv.photoalbum.model.MyImages
import com.gcv.photoalbum.viewModel.MyImageViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class UpdateImageActivity : AppCompatActivity() {

    private lateinit var binding: ActivityUpdateImageBinding
    private lateinit var viewModel: MyImageViewModel
    private lateinit var imageLauncher: ActivityResultLauncher<Intent>
    private lateinit var selectedBitmap: Bitmap

    private var imageId = -1
    private var imageString = ""
    private var imageChanged = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityUpdateImageBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[MyImageViewModel::class.java]
        registerImagePicker()
        loadData()

        binding.imageViewUpdateImage.setOnClickListener {
            val intent = Intent(Intent.ACTION_PICK,
                MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
            imageLauncher.launch(intent)
        }

        binding.UpdateButton.setOnClickListener {
            lifecycleScope.launch(Dispatchers.IO) {
                val title = binding.editTextUpdateTitle.text.toString()
                val desc = binding.editTextUpdateDescription.text.toString()

                if (imageChanged) {
                    imageString = ConvertImage.convertToString(selectedBitmap)!!
            }
                val updated = MyImages(title, desc, imageString)
                updated.imageId = imageId
                viewModel.update(updated)

                withContext(Dispatchers.Main) { finish() }
            }
        }

        binding.toolBarUpdateImage.setOnClickListener { finish() }
    }

    private fun loadData() {
        imageId = intent.getIntExtra("Id", -1)
        if (imageId != -1) {
            lifecycleScope.launch(Dispatchers.IO) {
                val img = viewModel.getItemById(imageId)
                withContext(Dispatchers.Main) {
                    binding.editTextUpdateTitle.setText(img.imageTitle)
                    binding.editTextUpdateDescription.setText(img.imageDescription)
                    imageString = img.imageAsString
                    binding.imageViewUpdateImage.setImageBitmap(
                        ConvertImage.convertToBitmap(imageString)
                    )
                }
            }
        }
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

                    binding.imageViewUpdateImage.setImageBitmap(selectedBitmap)
                    imageChanged = true
                }
            }
    }

}
