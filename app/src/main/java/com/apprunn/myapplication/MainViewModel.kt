package com.apprunn.myapplication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState = _uiState.asStateFlow()

    private val _products = MutableStateFlow<List<String>>(emptyList())
    val products = _products.asStateFlow()

    private val repo: ProductRepository = ProductRepositoryImp()

    init {

        viewModelScope.launch {

            _products.value = repo.getProducts()

        }

    }

    fun updateActive(isActive: Boolean) {
        _uiState.value = uiState.value.copy(isActive = isActive)
    }

}

interface ProductRepository {

    suspend fun getProducts(): List<String>
}

class ProductRepositoryImp: ProductRepository {

    override suspend fun getProducts(): List<String> {
        delay(500)
        return listOf("LECHE", "YOGURD", "LENTEJAS")
    }

}