package com.example.class2_appd

import android.view.View
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductsViewModel: ViewModel() {

    private val repository = ProductsRepository()

    private val _products = MutableStateFlow<List<Product>>(emptyList())

    val products: StateFlow<List<Product>> = _products.asStateFlow()

    init {
        getProducts()
    }

    private fun getProducts(){
    // viewModelScope in viewModel and suspend functions in the model are required to do these heavy tasks on couroutines
        viewModelScope.launch {
            val data = repository.fetchProducts()
            if(data != null){
                // .value because to change state flow we need to apply it
                _products.value = data.products
            }


        }
    }




}