package com.devsneha.vehicle.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.devsneha.vehicle.domain.model.Vehicle
import com.devsneha.vehicle.domain.usecase.AddVehicleUseCase
import com.devsneha.vehicle.domain.usecase.GetVehiclesUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

open class VehicleViewModel(
    getVehicles: GetVehiclesUseCase,
    private val addVehicle: AddVehicleUseCase
) : ViewModel() {

    val vehicles = getVehicles()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun add(
        brand: String,
        model: String,
        number: String,
        fuelType: String,
        yearOfPurchase: Int,
        ownerName: String
    ) {
        viewModelScope.launch {
            addVehicle(
                Vehicle(
                    brand = brand.trim(),
                    model = model.trim(),
                    number = number.trim().uppercase(),
                    fuelType = fuelType.trim(),
                    yearOfPurchase = yearOfPurchase,
                    ownerName = ownerName.trim()
                )
            )
        }
    }
}