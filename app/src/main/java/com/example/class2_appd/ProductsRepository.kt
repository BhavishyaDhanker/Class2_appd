package com.example.class2_appd

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.create

class ProductsRepository {

    // --- Syntax ---
    private val retrofitBuilder = Retrofit.Builder()
        .baseUrl("https://dummyjson.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val api = retrofitBuilder.create(DummyAPI::class.java)
    // ---upto here---
    suspend fun fetchProducts() : Data?{

        return try {
            api.getData()
        } catch (e: Exception){
            null
        }

    }
}