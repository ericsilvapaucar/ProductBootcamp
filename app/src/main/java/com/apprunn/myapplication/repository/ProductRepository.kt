package com.apprunn.myapplication.repository

import com.apprunn.myapplication.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {

    fun getProducts(): Flow<List<Product>>

    suspend fun createProduct(product: Product)

    suspend fun getProductById(productId: Int): Product?

    suspend fun deleteProduct(productId: Int)

    suspend fun updateProduct(productId: Int, updateProduct: Product)

}