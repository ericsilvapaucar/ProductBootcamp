package com.apprunn.myapplication.repository

import com.apprunn.myapplication.model.Product
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class InMemoryProductRepository : ProductRepository {

    private val dataSource = MutableStateFlow(
        listOf(
            Product(
                1,
                "Smartphone Galaxy Z",
                "Teléfono de última generación con pantalla plegable.",
                999.99
            ),
            Product(
                2,
                "Auriculares Noise Cancelling",
                "Cancelación de ruido activa y 30 horas de batería.",
                249.50
            ),
            Product(
                3,
                "Laptop Pro 16",
                "Potente procesador para edición de video y diseño.",
                1800.00
            ),
            Product(
                4,
                "Reloj Inteligente Fit",
                "Monitoreo de ritmo cardíaco y GPS integrado.",
                120.00
            ),
            Product(
                5,
                "Cámara Mirrorless 4K",
                "Calidad de imagen profesional en un cuerpo compacto.",
                1100.00
            ),
            Product(
                6,
                "Teclado Mecánico RGB",
                "Switches táctiles y retroiluminación personalizada.",
                85.99
            ),
            Product(
                7,
                "Monitor Curvo 32\"",
                "Resolución 4K con tasa de refresco de 144Hz.",
                450.00
            ),
            Product(
                8,
                "Mochila para Laptop",
                "Impermeable y con compartimentos de seguridad.",
                45.00
            ),
            Product(
                9,
                "Mouse Ergonómico",
                "Diseño vertical para reducir la fatiga muscular.",
                60.00
            ),
            Product(
                10,
                "Altavoz Bluetooth Portátil",
                "Resistente al agua con sonido 360 grados.",
                75.25
            )
        )
    )

    override fun getProducts(): Flow<List<Product>> {
        return dataSource.asStateFlow()
    }

    override suspend fun createProduct(product: Product) {
        return dataSource.update { it + product }
    }

    override suspend fun getProductById(productId: Int): Product? {
        return dataSource.value.find { it.id == productId }
    }

    override suspend fun deleteProduct(productId: Int) {
        dataSource.update { it.filterNot { product -> product.id == productId } }
    }

    override suspend fun updateProduct(productId: Int, updateProduct: Product) {
        dataSource.update {
            it.map { product ->
                if (product.id == productId) {
                    updateProduct
                } else {
                    product
                }
            }
        }
    }
}