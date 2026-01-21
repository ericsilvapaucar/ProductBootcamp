package com.apprunn.myapplication.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.apprunn.myapplication.MainUiState
import com.apprunn.myapplication.MainViewModel
import com.apprunn.myapplication.R
import com.apprunn.myapplication.ui.theme.MyApplicationTheme
import kotlinx.coroutines.launch

val bannerModifier =
    Modifier
        .fillMaxWidth()
        .background(Color(0xFF58697C), shape = RoundedCornerShape(8.dp))
        .padding(8.dp)


@Composable
fun MainScreen(viewModel: MainViewModel = viewModel()) {

    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val products by viewModel.products.collectAsStateWithLifecycle()
    MainScreen(
        uiState,
        onActiveClick = { viewModel.updateActive(!uiState.isActive) },
        products = products
    )

}


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen(
    uiState: MainUiState,
    onActiveClick: () -> Unit = {},
    products: List<String> = emptyList()
) {

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet { /* Drawer content */ }
        },
    ) {
        Scaffold(
            topBar = {
                TopAppBar(title = { Text("Mi Aplicacion") }, navigationIcon = {
                    IconButton(onClick = {
                        scope.launch {
                            drawerState.open()
                        }
                    }) {
                        Icon(painterResource(R.drawable.outline_menu_24), null)
                    }
                })
            },
        ) { paddingValues ->

            Column(
                Modifier
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp)
            ) {

                Column(
                    bannerModifier,
                    verticalArrangement = Arrangement.spacedBy(50.dp)
                ) {
                    Text(if (uiState.isActive) "Activo" else "Inactivo", color = Color.White)
                    Button(onClick = onActiveClick) {
                        Text("Activar")
                    }
                }

                LazyColumn {

                    items(products) {
                        ListItem(message = "HOLA$it")
                    }

                }

            }
        }
    }
}

@Composable
fun ListItem(message: String, onClickGo: () -> Unit = {}) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Mensaje: $message")

        Text("Mens")
        Button(onClick = onClickGo) {
            Text("Ir")
        }
    }
}

@Composable
@Preview(showBackground = true)
fun MainScreenPreview() {

    var uiState by remember {
        mutableStateOf(MainUiState())
    }

    MyApplicationTheme {
        MainScreen(uiState = uiState, onActiveClick = {
            uiState = uiState.copy(isActive = !uiState.isActive)
        }, products = listOf("LECHE", "YOGURD", "LENTEJAS"))
    }
}