package com.apprunn.myapplication.product.detail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.toRoute

class ProductDetailViewModel(private val savedStateHandle: SavedStateHandle): ViewModel() {

    val productId = savedStateHandle.toRoute<ProductDetailRoute>()

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailScreen(onBackPressed: () -> Unit) {

    val viewModel = viewModel<ProductDetailViewModel>()

    Scaffold(topBar = {
        TopAppBar(title = {
            Text("Detalle de producto")
        }, navigationIcon = {
            IconButton(onClick = onBackPressed) {
                Icon(Icons.Default.ArrowBack, "")
            }
        })
    }) {
        Box(Modifier
            .padding(it)
            .fillMaxSize(), contentAlignment = Alignment.Center) {

            Text("Detalle de producto ${viewModel.productId}")

        }
    }

}