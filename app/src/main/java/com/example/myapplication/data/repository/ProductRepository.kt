package com.example.myapplication.data.repository

import com.example.myapplication.data.api.ApiService
import com.example.myapplication.data.api.RetrofitClient
import com.example.myapplication.data.model.Product

/**
 * Mediates between the ViewModels and the network source. Keeping this layer
 * separate means the ViewModels never touch Retrofit directly.
 */
class ProductRepository(
    private val api: ApiService = RetrofitClient.apiService
) {
    suspend fun fetchProducts(): List<Product> = api.getProducts()

    suspend fun fetchProduct(id: Int): Product = api.getProduct(id)
}
