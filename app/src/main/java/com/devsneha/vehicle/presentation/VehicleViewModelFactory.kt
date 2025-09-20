package com.devsneha.vehicle.presentation

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.devsneha.vehicle.data.local.DatabaseProvider
import com.devsneha.vehicle.data.repository.VehicleRepositoryImpl
import com.devsneha.vehicle.domain.usecase.AddVehicleUseCase
import com.devsneha.vehicle.domain.usecase.GetVehiclesUseCase

class VehicleViewModelFactory(
    context: Context
) : ViewModelProvider.Factory {

    private val repository by lazy {
        val db = DatabaseProvider.get(context)
        VehicleRepositoryImpl(db.vehicleDao())
    }

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        val get = GetVehiclesUseCase(repository)
        val add = AddVehicleUseCase(repository)
        return VehicleViewModel(get, add) as T
    }
}