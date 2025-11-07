package com.example.drifity

import retrofit2.Call
import retrofit2.http.GET

data class Product(
    val id: Int,
    val title: String,
    val price: Double,
    val image: String
)

interface ApiService {
    @GET("products") // Example endpoint
    fun getProducts(): Call<List<Product>>
}
