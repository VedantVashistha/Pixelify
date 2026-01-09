package com.gcv.photoalbum.room

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.gcv.photoalbum.model.MyImages
import kotlin.coroutines.coroutineContext

@Database(entities = [MyImages::class], version = 1) //annotate
abstract class MyImagesDatabase : RoomDatabase(){
    // annotation
    // extends noteDao and abstract
    // abstract method return Dao instance

    abstract fun myImageDao(): MyImagesDao

    // Singleton design pattern
    companion object {

        @Volatile
        private var instance : MyImagesDatabase? = null

        fun getDatabaseInstance(context: Context) : MyImagesDatabase {

            synchronized(this) {

                if(instance == null) {
                    instance = Room.databaseBuilder(
                        context.applicationContext,
                        MyImagesDatabase::class.java,
                        "my_album"
                    ).build()
                }

                return instance as MyImagesDatabase

            }

        }

    }

}