package com.flux.model

data class Event(
    val id: Int,
    val title: String,
    val date: String,
    val location: String,
    val description: String,
    val imageUrl: String,
    val ticketPrice: Double,
    val availableTickets: Int
)
