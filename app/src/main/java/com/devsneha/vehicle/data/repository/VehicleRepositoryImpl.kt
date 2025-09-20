package com.devsneha.vehicle.data.repository

import com.devsneha.vehicle.data.local.VehicleDao
import com.devsneha.vehicle.data.local.VehicleEntity
import com.devsneha.vehicle.domain.model.Vehicle
import com.devsneha.vehicle.domain.repository.VehicleRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class VehicleRepositoryImpl(
    private val dao: VehicleDao
) : VehicleRepository {

    override fun getVehicles(): Flow<List<Vehicle>> =
        dao.observeVehicles().map { list -> list.map { it.toDomain() } }

    override suspend fun addVehicle(vehicle: Vehicle) {
        dao.upsert(vehicle.toEntity())
    }
}

// Mappers
private fun VehicleEntity.toDomain() = Vehicle(
    id = id,
    brand = brand,
    model = model,
    number = number,
    fuelType = fuelType,
    yearOfPurchase = yearOfPurchase,
    ownerName = ownerName
)

private fun Vehicle.toEntity() = VehicleEntity(
    id = id,
    brand = brand,
    model = model,
    number = number,
    fuelType = fuelType,
    yearOfPurchase = yearOfPurchase,
    ownerName = ownerName
)