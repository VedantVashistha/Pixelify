package com.gcv.photoalbum.room

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.gcv.photoalbum.model.MyImages

@Dao
interface MyImagesDao {

    @Insert
    suspend fun insert(myImages: MyImages)

    @Delete
    suspend fun delete(myImages: MyImages)

    @Update
    suspend fun update(myImages: MyImages)

    @Query("SELECT * FROM my_images ORDER BY imageId ASC")
    fun getAllImages(): LiveData<List<MyImages>>

    @Query("SELECT* FROM my_images WHERE imageId = :id")
    suspend fun getItemById(id: Int): MyImages

    @Query("SELECT * FROM my_images WHERE imageTitle LIKE '%' || :query || '%' OR imageDescription LIKE '%' || :query || '%' ORDER BY imageId DESC")
    fun searchImages(query: String): LiveData<List<MyImages>>
}