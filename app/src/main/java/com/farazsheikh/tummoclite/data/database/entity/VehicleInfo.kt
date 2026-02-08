package com.farazsheikh.tummoclite.data.database.entity

import androidx.room.Entity
import java.util.Date

@Entity
data class VehicleInfo(
    val vId : Long,
    val vBrand : String,
    val vModel : String,
    val vFuelType : String,
    val vNumber : String,
    val otherDetails : VehicleOtherDetails
){
    data class VehicleOtherDetails(
        val yearOP : String,
        val ownerName : String
    )
}