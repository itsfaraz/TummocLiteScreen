package com.farazsheikh.tummoclite.utils

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.farazsheikh.tummoclite.data.database.entity.UserInfo
import com.farazsheikh.tummoclite.data.database.entity.VehicleInfo
import com.farazsheikh.tummoclite.presentation.component.HomeScreen
import com.farazsheikh.tummoclite.presentation.component.VehicleAddScreen
import java.util.Date

@Composable
fun AppNavigation(

) {

    val userInfo = remember { mutableStateOf(UserInfo(
        userId = 1L,
        avatar = "",
        firstName = "Aditya",
        lastName = "Kolhi",
        mobileNo = "9812748102"
    )) }


    val vehicleInfoList = remember {
        mutableStateListOf<VehicleInfo>(
            VehicleInfo(vId = 1L, vBrand = "Honda Activa", "3G", "Petrol", "MH AD 7192", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = Date(2023,4,0), "MS Dhoni")),
            VehicleInfo(vId = 2L, vBrand = "Bajaj Pulsar", "150 CC", "Petrol", "AP CA 9112", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = Date(2003,2,0), "MS Dhoni")),
            VehicleInfo(vId = 3L, vBrand = "CD 150", "CD 150", "Petrol", "GJ AB 7942", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = Date(2022,7,0), "MS Dhoni")),
            VehicleInfo(vId = 4L, vBrand = "RX 100", "Java 100", "Kerosene", "UP CD 4196", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = Date(2017,6,0), "Virat Kolhi")),
            VehicleInfo(vId = 5L, vBrand = "Hero Honda", "Karizma ZMR", "Petrol", "RJ BC 1126", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = Date(2007,8,0), "MS Dhoni")),
            VehicleInfo(vId = 6L, vBrand = "Hero Honda", "Passion", "Petrol", "MH HA 2196", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = Date(2012,11,0), "MS Dhoni")),
            VehicleInfo(vId = 7L, vBrand = "Hero", "Xtreme", "Petrol", "MH AZ 0012", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = Date(2017,12,0), "Sachin Tendulkar")),
        )
    }


    val vehicleInfoListData = remember {
        mutableStateOf(listOf(
            VehicleInfo(vId = 8L, vBrand = "Honda Activa", "3G", "Petrol", "MH AD 2122", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = Date(2020,4,0), "MS Dhoni")),
            VehicleInfo(vId = 9L, vBrand = "Bajaj", "Platina", "Petrol", "AP CA 9009", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = Date(2003,2,0), "MS Dhoni")),
            VehicleInfo(vId = 10L, vBrand = "Hero Honda", "Splendor", "Petrol", "GJ AB 0912", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = Date(2022,7,0), "MS Dhoni")),
            VehicleInfo(vId = 11L, vBrand = "RX 100", "Java 100", "Kerosene", "UP CD 2106", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = Date(2017,6,0), "Virat Kolhi")),
            VehicleInfo(vId = 12L, vBrand = "KTM", "Duke", "Petrol", "MH QP 1126", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = Date(2005,8,0), "MS Dhoni")),
            VehicleInfo(vId = 13L, vBrand = "Hero Honda", "Passion", "Petrol", "MH HA 2145", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = Date(2012,11,0), "MS Dhoni")),
            VehicleInfo(vId = 14L, vBrand = "Bajaj", "Chetak", "Petrol", "MH CZ 9023", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = Date(2014,12,0), "Sachin Tendulkar")),
            VehicleInfo(vId = 15L, vBrand = "Hero", "Xtreme", "Petrol", "MH AZ 0012", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = Date(2017,12,0), "Sachin Tendulkar")),
        ))
    }


    val controller = rememberNavController()
    NavHost(navController = controller, startDestination = AppRouting.HOME_sCREEN.name){
        composable(route = AppRouting.HOME_sCREEN.name) {
            HomeScreen(userInfo = userInfo.value, vehicleInfoList = vehicleInfoList, addVehicleEvent = {
                controller.navigate(AppRouting.ADD_VEHICLE_SCREEN.name)
            }, onFilter = {})
        }
        composable(route = AppRouting.ADD_VEHICLE_SCREEN.name) {
            VehicleAddScreen(
                onArrowClickEvent = {
                    controller.navigate(AppRouting.HOME_sCREEN.name)
                },
                onBrandEvent = {},
                onModelEvent = {},
                onFuelTypeEvent = {},
                vehicleNumberValue = "",
                onVehicleNumberEvent = {},
                yearOfPurschaseValue = "",
                onYearOfPurchaseEvent = {},
                ownerNameValue = "",
                onOwnerNameEvent = {},
                onAddVehicleEvent = {
                    vehicleInfoList.add(vehicleInfoListData.value.get((0..7).random()))
                    controller.navigate(AppRouting.HOME_sCREEN.name)
                }
            )
        }
    }
}

enum class AppRouting{
    HOME_sCREEN, ADD_VEHICLE_SCREEN
}