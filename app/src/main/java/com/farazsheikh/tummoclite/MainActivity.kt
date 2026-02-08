package com.farazsheikh.tummoclite

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.farazsheikh.tummoclite.domain.usecase.AppUseCase
import com.farazsheikh.tummoclite.presentation.screen.HomeScreen
import com.farazsheikh.tummoclite.presentation.screen.VehicleAddScreen
import com.farazsheikh.tummoclite.presentation.viewmodel.MainViewmodel
import com.farazsheikh.tummoclite.presentation.viewmodel.MainViewmodelFactory
import com.farazsheikh.tummoclite.ui.theme.TummocLiteTheme
import com.farazsheikh.tummoclite.utils.AppRouting

class MainActivity : ComponentActivity() {

    private lateinit var viewmodel: MainViewmodel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val factory = MainViewmodelFactory()
        viewmodel = ViewModelProvider(this,factory)[MainViewmodel::class.java]
        enableEdgeToEdge()
        setContent {
            TummocLiteTheme {
                val controller = rememberNavController()
                val userInfo = viewmodel.userInfo.value
                val filterDialogState = viewmodel.filterDialogState.value
                val vehiclesInfo = if (viewmodel.listFilteredState.value) viewmodel.filteredVehicleList else viewmodel.vehicleInfoList
                val filterBrandList = viewmodel.brandFilterMap
                val filterFuelTypeList = viewmodel.fuelTypeFilterMap

                val selectedBrand = viewmodel.selectedBrand.value
                val selectedModel = viewmodel.selectedModel.value
                val selectedFuelType = viewmodel.selectedFuelType.value
                val brandDialogState = viewmodel.brandDialogState.value
                val modelDialogState = viewmodel.modelDialogState.value
                val fuelTypeDialogState = viewmodel.fuelTypeDialogState.value
                val vehicleNumber = viewmodel.vehicleNumber.value
                val yearOfPurchase = viewmodel.yearOfPurchase.value
                val ownersName = viewmodel.ownersName.value
                val errorField = viewmodel.errorField.value


                NavHost(navController = controller, startDestination = AppRouting.HOME_sCREEN.name){
                    composable(route = AppRouting.HOME_sCREEN.name) {
                        HomeScreen(
                            filterBrandList = filterBrandList.value,
                            filterFuelTypeList = filterFuelTypeList.value,
                            userInfo = userInfo,
                            vehicleInfoList = vehiclesInfo,
                            onFuelTypeFilterEvent = {
                                viewmodel.onEvent(AppUseCase.OnFuelTypeFilterTagChange(it))
                            },
                            onBrandFilterEvent = {
                                viewmodel.onEvent(AppUseCase.OnBrandFilterTagChange(it))
                            },
                            addVehicleEvent = {
                                controller.navigate(AppRouting.ADD_VEHICLE_SCREEN.name)
                                              },
                            filterDialogState = filterDialogState,
                            onFilterClickEvent = { viewmodel.onEvent(AppUseCase.OnFilterDialog) },
                            onApplyEvent = {
                                viewmodel.onEvent(AppUseCase.OnFilterApply)
                                viewmodel.onEvent(AppUseCase.OnFilterDialog)
                                           },
                            onClearEvent = {
                                viewmodel.onEvent(AppUseCase.OnFilterClear)
                                viewmodel.onEvent(AppUseCase.OnFilterDialog)
                            }
                        )
                    }
                    composable(route = AppRouting.ADD_VEHICLE_SCREEN.name) {
                        VehicleAddScreen(
                            brandList = viewmodel.vehicleInfoList.map { it.vBrand }.toSet().toList(),
                            vehicleModelList = viewmodel.vehicleInfoList.map { it.vModel }.toSet().toList(),
                            fuelTypeList = viewmodel.vehicleInfoList.map { it.vFuelType }.toSet().toList(),
                            onArrowClickEvent = {
                                controller.navigate(AppRouting.HOME_sCREEN.name)
                            },
                            onBrandEvent = {
                                viewmodel.onEvent(AppUseCase.OnBrandDialogState)
                            },
                            onModelEvent = {
                                viewmodel.onEvent(AppUseCase.OnModelDialogState)
                            },
                            onFuelTypeEvent = {
                                viewmodel.onEvent(AppUseCase.OnFuelTypeDialogState)
                            },
                            brandDialogState = brandDialogState,
                            modelDialogState = modelDialogState,
                            fuelTypeDialogState = fuelTypeDialogState,
                            inValidField = !errorField,
                            selectedBrand = selectedBrand,
                            onSelectedBrandEvent = {
                                viewmodel.onEvent(AppUseCase.OnBrandItemPicked(it))
                            },
                            selectedModel = selectedModel,
                            onSelectedModelEvent = {
                                viewmodel.onEvent(AppUseCase.OnModelItemPicked(it))
                            },
                            selectedFuelType = selectedFuelType,
                            onSelectedFuelTypeEvent = {
                                viewmodel.onEvent(AppUseCase.OnFuelTypeItemPicked(it))
                            },
                            vehicleNumberValue = vehicleNumber,
                            onVehicleNumberEvent = {
                                viewmodel.onEvent(AppUseCase.OnVehicleNumberChange(it))
                            },
                            yearOfPurschaseValue = yearOfPurchase,
                            onYearOfPurchaseEvent = {
                                viewmodel.onEvent(AppUseCase.OnYearOfPurschaseChange(it))
                            },
                            ownerNameValue = ownersName,
                            onOwnerNameEvent = {
                                viewmodel.onEvent(AppUseCase.OnOwnersNameChange(it))
                            },
                            onAddVehicleEvent = {
                                viewmodel.onEvent(AppUseCase.OnAddVehicleEvent)
                                if (viewmodel.errorField.value){
                                    controller.navigate(AppRouting.HOME_sCREEN.name)
                                }
                            },
                            onCloseEvent = {
                                viewmodel.onEvent(AppUseCase.OnPickerCloseEvent)
                            }
                        )
                    }
                }
            }
        }
    }
}
