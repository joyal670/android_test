package com.example.myapplication.ui.detail

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.data.Resource
import com.example.myapplication.data.model.Product
import com.example.myapplication.data.repository.ProductRepository
import kotlinx.coroutines.launch

class ProductDetailViewModel(
    private val repository: ProductRepository = ProductRepository()
) : ViewModel() {

    private val _product = MutableLiveData<Resource<Product>>()
    val product: LiveData<Resource<Product>> = _product

    fun loadProduct(id: Int) {
        _product.value = Resource.Loading
        viewModelScope.launch {
            _product.value = try {
                Resource.Success(repository.fetchProduct(id))
            } catch (e: Exception) {
                Resource.Error(e.message ?: "Failed to load product")
            }
        }
    }
}
