package com.devsneha.vehicle.domain.model

data class Vehicle(
    val id: Long = 0L,
    val brand: String,
    val model: String,
    val number: String,
    val fuelType: String,
    val yearOfPurchase: Int,
    val ownerName: String
)