package com.apprunn.myapplication.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.apprunn.myapplication.product.detail.ProductDetailRoute
import com.apprunn.myapplication.product.detail.productDetailRoute
import com.apprunn.myapplication.product.list.ProductListRoute
import com.apprunn.myapplication.product.list.productListRoute

@Composable
fun AppNavHost() {

    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = ProductListRoute) {

        productListRoute(onProductClick = { navController.navigate(ProductDetailRoute(it)) })
        productDetailRoute(onBackPressed = { navController.popBackStack()})

    }

}