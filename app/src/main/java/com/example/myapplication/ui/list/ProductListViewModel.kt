package com.example.myapplication.ui.list

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.Resource
import com.example.myapplication.data.model.Product
import com.example.myapplication.data.repository.ProductRepository
import kotlinx.coroutines.launch

class ProductListViewModel(
    private val repository: ProductRepository = ProductRepository()
) : ViewModel() {

    private val _products = MutableLiveData<Resource<List<Product>>>()
    val products: LiveData<Resource<List<Product>>> = _products

    init {
        loadProducts()
    }

    fun loadProducts() {
        _products.value = Resource.Loading
        viewModelScope.launch {
            _products.value = try {
                Resource.Success(repository.fetchProducts())
            } catch (e: Exception) {
                Resource.Error(e.message ?: "Failed to load products")
            }
        }
    }
}
