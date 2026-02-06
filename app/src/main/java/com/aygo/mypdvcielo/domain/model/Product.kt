package com.aygo.mypdvcielo.domain.model

import com.aygo.mypdvcielo.R


data class Product(
    val sku: String,
    val name: String,
    val description: String,
    val drawable: Int, // Poderia ser uma URL que seria baixado via Coil de uma CDN
    val price: Double
)

val products = listOf(
    Product("SKU001", "Camiseta", "Camiseta de algodão", R.drawable.pdv_camisa, 29.99),
    Product("SKU002", "Calça", "Calça jeans", R.drawable.pdv_calca, 59.99),
    Product("SKU003", "Tênis", "Tênis esportivo", R.drawable.pdv_tenis, 99.99),
    Product("SKU004", "Sapato", "Sapato social", R.drawable.pdv_sapato, 79.99),
    Product("SKU005", "Bolsa", "Bolsa de couro", R.drawable.pdv_bolsa, 149.99),
    Product("SKU006", "Relógio", "Relógio de pulso", R.drawable.pdv_relogio, 199.99),
    Product("SKU007", "Óculos", "Óculos de sol", R.drawable.pdv_oculos, 79.99),
    Product("SKU008", "Chapéu", "Chapéu de palha", R.drawable.pdv_chapeu, 39.99),
    Product("SKU009", "Meia", "Meia de algodão", R.drawable.pdv_meia, 19.99),
    Product("SKU010", "Boné", "Boné de mesh", R.drawable.pdv_bone, 24.99),

    )