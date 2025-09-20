package com.devsneha.vehicle.domain.repository

import com.devsneha.vehicle.domain.model.Vehicle
import kotlinx.coroutines.flow.Flow

interface VehicleRepository {
    fun getVehicles(): Flow<List<Vehicle>>
    suspend fun addVehicle(vehicle: Vehicle)
}