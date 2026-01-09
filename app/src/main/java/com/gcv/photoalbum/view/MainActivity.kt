package com.gcv.photoalbum.view

import android.content.Intent
import android.os.Bundle
import android.widget.SearchView
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.ItemTouchHelper
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import MyImageAdapter
import com.gcv.photoalbum.databinding.ActivityMainBinding
import com.gcv.photoalbum.viewModel.MyImageViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var viewModel: MyImageViewModel
    private lateinit var adapter: MyImageAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this)[MyImageViewModel::class.java]

        adapter = MyImageAdapter(this)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        viewModel.getAllImages().observe(this) {
            adapter.setImage(it)
        }

        binding.floatingActionButton.setOnClickListener {
            startActivity(Intent(this, AddImageActivity::class.java))
        }

        ItemTouchHelper(object : ItemTouchHelper.SimpleCallback(
            0, ItemTouchHelper.LEFT or ItemTouchHelper.RIGHT
        ) {
            override fun onMove(
                recyclerView: RecyclerView,
                viewHolder: RecyclerView.ViewHolder,
                target: RecyclerView.ViewHolder
            ) = false

            override fun onSwiped(viewHolder: RecyclerView.ViewHolder, direction: Int) {
                viewModel.delete(
                    adapter.returnItemAtGivenPosition(viewHolder.bindingAdapterPosition)
                )
            }
        }).attachToRecyclerView(binding.recyclerView)

        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?) = true

            override fun onQueryTextChange(newText: String?): Boolean {
                if (newText.isNullOrBlank()) {
                    viewModel.getAllImages().observe(this@MainActivity) {
                        adapter.setImage(it)
                    }
                } else {
                    viewModel.searchImages(newText).observe(this@MainActivity) {
                        adapter.setImage(it)
                    }
                }
                return true
            }
        })
    }
}
