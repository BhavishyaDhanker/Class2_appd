package com.example.class2_appd

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.class2_appd.databinding.ActivityMainBinding
import com.example.myapplication.ItemAdapter
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {


    private lateinit var binding: ActivityMainBinding
    private val viewModel : ProductsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        setupRecycler()
        observeState()
        }

    private fun observeState(){
        lifecycleScope.launch {
            viewModel.products.collect {  productList ->

                if(productList.isNotEmpty()){
                    binding.recycler.adapter = ItemAdapter(productList)
                }
            }
        }
    }


    private fun setupRecycler(){
        binding.recycler.layoutManager = LinearLayoutManager(this)

    }
}