package com.example.meu_carro.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "fuel_log",
    foreignKeys = [
        ForeignKey(
            entity = VehicleEntity::class,
            parentColumns = ["id"],
            childColumns = ["vehicleId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class FuelLogEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val vehicleId: Long, // O 'link' para o veículo

    val data: Long,         // Data (timestamp) do abastecimento
    val hodometro: Int,     // Hodômetro no momento do abastecimento
    val litros: Double,
    val valor: Double?      // Valor total (opcional, pode ser usado para média R$/km)
)