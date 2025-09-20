package com.devsneha.vehicle.domain.usecase

import com.devsneha.vehicle.domain.model.Vehicle
import com.devsneha.vehicle.domain.repository.VehicleRepository

class AddVehicleUseCase(private val repository: VehicleRepository) {
    suspend operator fun invoke(vehicle: Vehicle) = repository.addVehicle(vehicle)
}