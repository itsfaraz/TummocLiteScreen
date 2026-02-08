package com.farazsheikh.tummoclite.presentation.viewmodel

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.lifecycle.ViewModel
import com.farazsheikh.tummoclite.data.database.entity.UserInfo
import com.farazsheikh.tummoclite.data.database.entity.VehicleInfo
import com.farazsheikh.tummoclite.domain.usecase.AppUseCase
import java.util.Date
import java.util.LinkedHashMap
import kotlin.collections.get

class MainViewmodel() : ViewModel() {

    private val _filterDialogState = mutableStateOf(false)
    val filterDialogState = _filterDialogState


    private val _userInfo = mutableStateOf(UserInfo(
        userId = 1L,
        avatar = "",
        firstName = "Aditya",
        lastName = "Kolhi",
        mobileNo = "9812748102"
    ))
    val userInfo = _userInfo


    private val _vehicleInfoList = mutableStateListOf<VehicleInfo>(
            VehicleInfo(vId = 1L, vBrand = "Honda", "Activa 3G", "Petrol", "MH AD 7192", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = "2023", "MS Dhoni")),
            VehicleInfo(vId = 2L, vBrand = "Bajaj", "Pulsar 150 CC", "Petrol", "AP CA 9112", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = "2003", "MS Dhoni")),
            VehicleInfo(vId = 3L, vBrand = "CD 150", "CD 150", "Diesel", "GJ AB 7942", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = "2022", "MS Dhoni")),
            VehicleInfo(vId = 4L, vBrand = "Yamaha", "RX 100", "Kerosene", "UP CD 4196", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = "2017", "Virat Kolhi")),
            VehicleInfo(vId = 5L, vBrand = "Hero Honda", "Karizma ZMR", "Petrol", "RJ BC 1126", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = "2007", "MS Dhoni")),
            VehicleInfo(vId = 6L, vBrand = "Hero Honda", "Passion", "Petrol", "MH HA 2196", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = "2012", "MS Dhoni")),
            VehicleInfo(vId = 7L, vBrand = "Hero", "Xtreme", "Petrol", "MH AZ 0012", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = "2017", "Sachin Tendulkar")),
        )

    val vehicleInfoList = _vehicleInfoList
    private val _filteredVehicleList = mutableStateListOf<VehicleInfo>()
    val filteredVehicleList = _filteredVehicleList

    private val vehicleInfoListData = mutableStateOf(listOf(
            VehicleInfo(vId = 8L, vBrand = "Honda", "Activa 3G", "Petrol", "MH AD 2122", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = "2020", "MS Dhoni")),
            VehicleInfo(vId = 9L, vBrand = "Bajaj", "Platina", "Petrol", "AP CA 9009", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = "2003", "MS Dhoni")),
            VehicleInfo(vId = 10L, vBrand = "Hero", "Splendor", "Petrol", "GJ AB 0912", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = "2022", "MS Dhoni")),
            VehicleInfo(vId = 11L, vBrand = "Yamaha", "Rx 100", "Kerosene", "UP CD 2106", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = "2017", "Virat Kolhi")),
            VehicleInfo(vId = 12L, vBrand = "Bajaj", "KTM Duke", "Petrol", "MH QP 1126", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = "2005", "MS Dhoni")),
            VehicleInfo(vId = 13L, vBrand = "Hero Honda", "Passion", "Petrol", "MH HA 2145", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = "2012", "MS Dhoni")),
            VehicleInfo(vId = 14L, vBrand = "Bajaj", "Chetak", "Petrol", "MH CZ 9023", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = "2014", "Sachin Tendulkar")),
            VehicleInfo(vId = 15L, vBrand = "Hero", "Xtreme", "Petrol", "MH AZ 0012", otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = "2017", "Sachin Tendulkar")),
    ))



    private val _listFilteredState = mutableStateOf(false)
    val listFilteredState = _listFilteredState

    private val _brandFilterMap = mutableMapOf<String,Boolean>(
        Pair("Tata",false),
        Pair("Honda",false),
        Pair("Hero",false),
        Pair("Hero Honda",false),
        Pair("Bajaj",false),
        Pair("Yamaha",false),
        Pair("Other",false),
    )
    val brandFilterMap : MutableState<List<Pair<String,Boolean>>> = mutableStateOf(_brandFilterMap.toList())

    private val _fuelTypeFilterMap = mutableMapOf<String,Boolean>(
        Pair("Petrol",false),
        Pair("Diesel",false),
        Pair("Kerosene",false),
        Pair("CNG",false),
        Pair("Electric",false),
        Pair("Hydrogen",false),
        Pair("Other",false),
    )
    val fuelTypeFilterMap : MutableState<List<Pair<String,Boolean>>> = mutableStateOf(_fuelTypeFilterMap.toList())

    private val _brandDialogState = mutableStateOf(false)
    val brandDialogState = _brandDialogState

    private val _modelDialogState = mutableStateOf(false)
    val modelDialogState = _modelDialogState

    private val _fuelTypeDialogState = mutableStateOf(false)
    val fuelTypeDialogState = _fuelTypeDialogState

    private val _selectedBrand = mutableStateOf("")
    val selectedBrand = _selectedBrand

    private val _selectedModel = mutableStateOf("")
    val selectedModel = _selectedModel

    private val _selectedFuelType = mutableStateOf("")
    val selectedFuelType = _selectedFuelType

    private val _vehicleNumber= mutableStateOf("")
    val vehicleNumber = _vehicleNumber

    private val _yearOfPurchase= mutableStateOf("")
    val yearOfPurchase = _yearOfPurchase

    private val _ownersName= mutableStateOf("")
    val ownersName = _ownersName

    private val _errorField = mutableStateOf(false)
    val errorField = _errorField

    fun onEvent(event : AppUseCase) {
        when(event){
            is AppUseCase.OnFilterApply -> {
                _filteredVehicleList.clear()
                _listFilteredState.value = true
                val brandFiltersList = hashSetOf<String>()
                val fuelTypeFiltersList = hashSetOf<String>()
                brandFilterMap.value.forEach { (string, bool) -> if (bool){brandFiltersList.add(string)} }
                fuelTypeFilterMap.value.forEach { (string, bool) -> if (bool){fuelTypeFiltersList.add(string)} }
                vehicleInfoList.forEach { info ->
                    if (brandFiltersList.contains(info.vBrand) || fuelTypeFiltersList.contains(info.vFuelType)){
                        _filteredVehicleList.add(info)
                    }
                }
            }
            is AppUseCase.OnFuelTypeFilterTagChange -> {
                _fuelTypeFilterMap.get(event.value)?.let { filterValue ->
                    _fuelTypeFilterMap.put(event.value,!filterValue)
                }
                fuelTypeFilterMap.value = _fuelTypeFilterMap.toList()
            }
            is AppUseCase.OnBrandFilterTagChange -> {
                _brandFilterMap.get(event.value)?.let{ filterValue ->
                    _brandFilterMap.put(event.value,!filterValue)
                }
                brandFilterMap.value = _brandFilterMap.toList()
            }
            is AppUseCase.OnFilterClear -> {
                _brandFilterMap.forEach { (key, value) -> _brandFilterMap.put(key,false) }
                _fuelTypeFilterMap.forEach { (key, value) -> _fuelTypeFilterMap.put(key,false) }
                fuelTypeFilterMap.value = _fuelTypeFilterMap.toList()
                brandFilterMap.value = _brandFilterMap.toList()
                _filteredVehicleList.clear()
                _listFilteredState.value = false
            }
            is AppUseCase.OnFilterDialog -> {
                _filterDialogState.value = !filterDialogState.value
            }
            is AppUseCase.OnBrandDialogState -> {
                _brandDialogState.value = !_brandDialogState.value
            }
            is AppUseCase.OnFuelTypeDialogState -> {
                _fuelTypeDialogState.value = !_fuelTypeDialogState.value
            }
            is AppUseCase.OnModelDialogState -> {
                _modelDialogState.value = !_modelDialogState.value
            }
            is AppUseCase.OnBrandItemPicked -> {
                _selectedBrand.value = event.value
            }
            is AppUseCase.OnModelItemPicked -> {
                _selectedModel.value = event.value
            }
            is AppUseCase.OnFuelTypeItemPicked -> {
                _selectedFuelType.value = event.value
            }
            is AppUseCase.OnPickerCloseEvent -> {
                _brandDialogState.value = false
                _fuelTypeDialogState.value = false
                _modelDialogState.value = false
            }
            is AppUseCase.OnVehicleNumberChange -> {
                _vehicleNumber.value = event.value
            }
            is AppUseCase.OnYearOfPurschaseChange -> {
                _yearOfPurchase.value = event.value
            }
            is AppUseCase.OnOwnersNameChange -> {
                _ownersName.value = event.value
            }
            is AppUseCase.OnAddVehicleEvent -> {
                if (
                    _selectedBrand.value.isNotEmpty() &&
                    _selectedModel.value.isNotEmpty() &&
                    _selectedFuelType.value.isNotEmpty() &&
                    _vehicleNumber.value.isNotEmpty() &&
                    _yearOfPurchase.value.isNotEmpty() &&
                    _ownersName.value.isNotEmpty()
                    )
                {
                    _errorField.value = true
                    vehicleInfoList.add(
                        VehicleInfo(
                            vId = System.currentTimeMillis(),
                            vBrand = _selectedBrand.value,
                            vModel = _selectedModel.value,
                            vFuelType = _selectedFuelType.value,
                            vNumber = _vehicleNumber.value,
                            otherDetails = VehicleInfo.VehicleOtherDetails(yearOP = _yearOfPurchase.value, ownerName = _ownersName.value)
                        )
                    )
                    clearInputFields()
                }
            }
        }
    }

    private fun clearInputFields() {
        _selectedBrand.value  = ""
        _selectedModel.value = ""
        _selectedFuelType.value = ""
        _vehicleNumber.value = ""
        _yearOfPurchase.value = ""
        _ownersName.value = ""
        _errorField.value = false
    }

}
