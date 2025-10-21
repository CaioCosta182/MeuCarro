package com.example.meu_carro.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface FuelLogDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(fuelLog: FuelLogEntity)

    @Query("SELECT * FROM fuel_log WHERE vehicleId = :vehicleId ORDER BY hodometro DESC LIMIT 1")
    suspend fun getLatestFuelLog(vehicleId: Long): FuelLogEntity?

    // Adicione outras consultas (queries) aqui
    // Ex: Buscar o último abastecimento de um veículo
    // @Query("SELECT * FROM fuel_log WHERE vehicleId = :vehicleId ORDER BY hodometro DESC LIMIT 1")
    // suspend fun getLatestFuelLog(vehicleId: Long): FuelLogEntity?
}