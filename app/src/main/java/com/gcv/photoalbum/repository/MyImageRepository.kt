package com.gcv.photoalbum.repository

import android.app.Application
import androidx.lifecycle.LiveData
import com.gcv.photoalbum.model.MyImages
import com.gcv.photoalbum.room.MyImagesDao
import com.gcv.photoalbum.room.MyImagesDatabase

class MyImageRepository(application: Application) {

    var myImagesDao: MyImagesDao
    var imageList: LiveData<List<MyImages>>

    init {
        val databse = MyImagesDatabase.getDatabaseInstance(application)
        myImagesDao = databse.myImageDao()
        imageList = myImagesDao.getAllImages()
    }

    suspend fun insert(myImages: MyImages) {
        myImagesDao.insert(myImages)
    }
    suspend fun delete(myImages: MyImages) {
        myImagesDao.delete(myImages)
    }
    suspend fun update(myImages: MyImages) {
        myImagesDao.update(myImages)
    }

    fun getAllImages(): LiveData<List<MyImages>> {
        return imageList
    }

    suspend fun getItemById(id: Int): MyImages {
        return myImagesDao.getItemById(id)
    }

    fun searchImages(query: String): LiveData<List<MyImages>> {
        return myImagesDao.searchImages(query)
    }

}