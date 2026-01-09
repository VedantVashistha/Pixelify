package com.gcv.photoalbum.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "my_images")
class MyImages (
    var imageTitle: String,
    var imageDescription: String,
    var imageAsString: String
) {
    @PrimaryKey(autoGenerate = true)
    var imageId = 0
}