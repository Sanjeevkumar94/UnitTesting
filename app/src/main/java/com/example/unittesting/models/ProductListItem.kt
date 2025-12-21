package com.example.unittesting.models

data class ProductListItem(
    val id: Int,
    val title: String,
    val price: Double,
    val description: String,
    val category: String,
    val image: String,
    var ratting: Rating?
)

data class Rating(
    val rate: Double,
    val count: Int
)