package com.example.e_commerce

import com.example.e_commerce.modles.Order
import com.example.e_commerce.modles.Product
import java.util.Date
import java.util.UUID

object ShoppingManager {
    val wishlist = mutableListOf<Product>()
    val cart = mutableListOf<Product>()
    val orders = mutableListOf<Order>()

    fun checkout(): Boolean {
        if (cart.isEmpty()) return false
        
        val total = cart.sumOf { it.price * it.quantity } + 20.0 // Including shipping
        val newOrder = Order(
            orderId = "#" + UUID.randomUUID().toString().substring(0, 5).uppercase(),
            date = Date(),
            items = cart.toList(),
            totalAmount = total
        )
        orders.add(0, newOrder) // Add to top
        cart.clear()
        return true
    }

    fun toggleWishlist(product: Product): Boolean {
        val existing = wishlist.find { it.id == product.id }
        return if (existing != null) {
            wishlist.remove(existing)
            false
        } else {
            wishlist.add(product)
            true
        }
    }

    fun isInWishlist(productId: String): Boolean {
        return wishlist.any { it.id == productId }
    }

    fun addToCart(product: Product) {
        val existing = cart.find { it.id == product.id }
        if (existing != null) {
            existing.quantity++
        } else {
            cart.add(product.copy())
        }
    }

    fun addAllWishlistToCart() {
        wishlist.forEach { addToCart(it) }
        wishlist.clear()
    }

    fun removeFromCart(productId: String) {
        cart.removeAll { it.id == productId }
    }

    fun updateCartQuantity(productId: String, increment: Boolean) {
        val product = cart.find { it.id == productId }
        product?.let {
            if (increment) {
                it.quantity++
            } else {
                if (it.quantity > 1) {
                    it.quantity--
                }
            }
        }
    }
}
