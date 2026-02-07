package com.farazsheikh.tummoclite.domain.utils

data class VehicleFilterOption(
    val brand : Brand?,
    val fuelType : FuelType?
) {
    enum class Brand{
        TATA, HONDA, HERO, BAJAJ, YAMAHA, OTHER
    }

    enum class FuelType{
        PETROL, ELECTRIC, DIESEL, CNG
    }
}