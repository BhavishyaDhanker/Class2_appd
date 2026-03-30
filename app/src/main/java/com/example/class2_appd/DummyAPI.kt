package com.example.class2_appd


import retrofit2.http.GET
import retrofit2.Call

interface DummyAPI {

    @GET("/products")
    suspend fun getData() : Data
}