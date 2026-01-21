package com.apprunn.myapplication.product.list

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.apprunn.myapplication.model.Product
import com.apprunn.myapplication.preview.ProductPreview
import com.apprunn.myapplication.ui.theme.MyApplicationTheme

@Composable
fun ProductListScreen(
    onEditPressed: (Int) -> Unit = {}
) {

    val viewModel = viewModel<ProductListViewModel>()
    val products by viewModel.products.collectAsStateWithLifecycle()

    ProductListScreen(
        products = products,
        onDeletePressed = { viewModel.deleteProduct(it.id) },
        onEditPressed = onEditPressed
    )

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductListScreen(
    products: List<Product>,
    onDeletePressed: (Product) -> Unit = {},
    onEditPressed: (Int) -> Unit = {}
) {

    Scaffold(topBar = {
        TopAppBar(title = {
            Text("Productos")
        })
    }) { paddingValues ->
        LazyColumn(
            modifier = Modifier.padding(paddingValues),
            contentPadding = PaddingValues(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(products, key = { it.id }) {
                ProductItem(
                    product = it,
                    onEditPressed = { onEditPressed(it.id) },
                    onDeletePressed = { onDeletePressed(it) },
                    modifier = Modifier.animateItem()
                )
            }
        }
    }

}

@Composable
fun ProductItem(
    modifier: Modifier = Modifier,
    product: Product,
    onDeletePressed: () -> Unit,
    onEditPressed: () -> Unit = {}
) {

    Card(modifier) {
        Column(Modifier.padding(8.dp)) {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text(product.name, modifier = Modifier.weight(1f), fontSize = 18.sp)
                Text("S/ ${product.price}")
            }

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(product.description, Modifier.weight(1f), fontSize = 14.sp, lineHeight = 18.sp)
                Row {
                    IconButton(onDeletePressed) {
                        Icon(
                            Icons.Default.Delete,
                            "DELETE" /*Para debug de animaciones*/
                        )
                    }
                    IconButton(onEditPressed) {
                        Icon(
                            Icons.Default.Edit,
                            "EDIT" /*Para debug de animaciones*/
                        )
                    }
                }
            }
        }

    }


}

@Preview(showBackground = true)
@Composable
fun ProductListScreenPreview(@PreviewParameter(ProductPreview::class) products: List<Product>) {

    MyApplicationTheme {
        ProductListScreen(products)
    }

}