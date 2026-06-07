package com.example.e_commerce.modles

import java.util.Date

data class Order(
    val orderId: String,
    val date: Date,
    val items: List<Product>,
    val totalAmount: Double,
    val status: String = "Delivered"
)
