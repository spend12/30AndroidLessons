package com.example.a18

data class ShoppingItem(
    val id: Long,
    val name: String,
    val bought: Boolean,
    val quantity: Int = 1
)