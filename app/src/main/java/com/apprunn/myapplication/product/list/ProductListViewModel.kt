package com.apprunn.myapplication.product.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.apprunn.myapplication.model.Product
import com.apprunn.myapplication.repository.InMemoryProductRepository
import com.apprunn.myapplication.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ProductListViewModel : ViewModel() {

    private val repository: ProductRepository = InMemoryProductRepository()

    val products = repository.getProducts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun deleteProduct(productId: Int) {
        viewModelScope.launch {
            repository.deleteProduct(productId)
        }
    }

}