package com.apprunn.myapplication.product.detail

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
data class ProductDetailRoute(val id: Int)

fun NavGraphBuilder.productDetailRoute(onBackPressed: () -> Unit) {
    composable<ProductDetailRoute> {
        ProductDetailScreen(onBackPressed = onBackPressed)
    }
}