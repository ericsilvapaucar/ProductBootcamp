package com.apprunn.myapplication.product.list

import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import kotlinx.serialization.Serializable

@Serializable
object ProductListRoute

fun NavGraphBuilder.productListRoute(onProductClick: (Int) -> Unit) {
    composable<ProductListRoute> {
        ProductListScreen(onEditPressed = onProductClick)
    }
}