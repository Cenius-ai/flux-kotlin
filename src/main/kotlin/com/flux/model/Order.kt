package com.flux.model

data class Order(
    val id: Int,
    val eventId: Int,
    val quantity: Int,
    val customerEmail: String,
    val status: String,
    val totalPrice: Double
)
