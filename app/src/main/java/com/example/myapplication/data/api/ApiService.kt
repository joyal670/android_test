package com.example.myapplication.data.api

import com.example.myapplication.data.model.Product
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * Retrofit description of the remote endpoints.
 * Backed by https://fakestoreapi.com — a free fake store REST API.
 */
interface ApiService {

    @GET("products")
    suspend fun getProducts(): List<Product>

    @GET("products/{id}")
    suspend fun getProduct(@Path("id") id: Int): Product
}
