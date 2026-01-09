package com.gcv.photoalbum.viewModel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.gcv.photoalbum.model.MyImages
import com.gcv.photoalbum.repository.MyImageRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MyImageViewModel(application: Application): AndroidViewModel(application) {

    var repository: MyImageRepository
    var imageList: LiveData<List<MyImages>>

    init {
        repository = MyImageRepository(application)
        imageList = repository.getAllImages()
    }

    fun insert(myImages: MyImages) = viewModelScope.launch(Dispatchers.IO) {
        repository.insert(myImages)
    }

    fun update(myImages: MyImages) = viewModelScope.launch(Dispatchers.IO) {
        repository.update(myImages)
    }

    fun delete(myImages: MyImages) = viewModelScope.launch(Dispatchers.IO) {
        repository.delete(myImages)
    }

    fun getAllImages(): LiveData<List<MyImages>> {
        return imageList
    }

    suspend fun getItemById(id: Int): MyImages {
        return repository.getItemById(id)
    }


    fun searchImages(query: String): LiveData<List<MyImages>> {
        return repository.searchImages(query)
    }

}