package com.example.meu_carro.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "maintenance_log",
    foreignKeys = [
        ForeignKey(
            entity = VehicleEntity::class,
            parentColumns = ["id"],
            childColumns = ["vehicleId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class MaintenanceEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val vehicleId: Long, // O 'link' para o veículo

    val descricao: String,  // Ex: "Troca de óleo e filtro"
    val data: Long,         // Data (timestamp) da manutenção
    val hodometro: Int,     // Hodômetro no momento da manutenção
    val custo: Double?      // Custo (opcional)
)