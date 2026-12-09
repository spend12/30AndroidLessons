package com.example.a12product
data class Product(
    val name: String,
    val price: Int,
    val rating: Double,
    val inStock: Boolean,
    val emoji: String,
    val discount: Int = 0 // процент скидки (от 0 до 100)
) {
    fun finalPrice(): Int {
        return price - (price * discount / 100)
    }
}
