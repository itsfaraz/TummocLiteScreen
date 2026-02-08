package com.farazsheikh.tummoclite.domain.usecase

sealed class AppUseCase {
//    Home Screen
    object OnFilterDialog : AppUseCase()
    object OnFilterApply : AppUseCase()
    object OnFilterClear : AppUseCase()
    data class OnBrandFilterTagChange(val value : String) : AppUseCase()
    data class OnFuelTypeFilterTagChange(val value : String) : AppUseCase()


//    Vehicle Screen
    object OnAddVehicleEvent : AppUseCase()

    object OnBrandDialogState : AppUseCase()

    object OnFuelTypeDialogState : AppUseCase()

    object OnModelDialogState : AppUseCase()
    data class OnBrandItemPicked(val value : String) : AppUseCase()
    data class OnModelItemPicked(val value : String) : AppUseCase()
    data class OnFuelTypeItemPicked(val value : String) : AppUseCase()
    object OnPickerCloseEvent : AppUseCase()
    data class OnVehicleNumberChange(val value : String) : AppUseCase()
    data class OnYearOfPurschaseChange(val value : String) : AppUseCase()
    data class OnOwnersNameChange(val value : String) : AppUseCase()

}