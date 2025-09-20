package com.devsneha.vehicle.domain.usecase

import com.devsneha.vehicle.domain.model.Vehicle
import com.devsneha.vehicle.domain.repository.VehicleRepository
import kotlinx.coroutines.flow.Flow

open class GetVehiclesUseCase(private val repository: VehicleRepository) {
    operator fun invoke(): Flow<List<Vehicle>> = repository.getVehicles()
}