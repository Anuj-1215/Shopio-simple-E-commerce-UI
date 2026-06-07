package com.example.e_commerce.modles

data class Product(
    val id: String,
    val name: String,
    val price: Double,
    val imageResource: Int,
    var quantity: Int = 1
)
