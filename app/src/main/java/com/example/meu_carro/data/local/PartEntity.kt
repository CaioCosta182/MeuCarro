package com.example.meu_carro.data.local

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "parts",
    // Esta seção (foreignKeys) garante que um 'part' só pode existir
    // se o 'vehicleId' corresponder a um 'id' na tabela 'vehicles'.
    // Se um veículo for deletado, todas as suas peças também serão (onDelete = CASCADE).
    foreignKeys = [
        ForeignKey(
            entity = VehicleEntity::class,
            parentColumns = ["id"],
            childColumns = ["vehicleId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class PartEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    // Este é o 'link' para a VehicleEntity
    val vehicleId: Long,

    val nome: String,               // Ex: "Óleo do Motor"
    val vidaUtilKm: Int?,           // Vida útil em KM (ex: 10000)
    val vidaUtilMeses: Int?,        // Vida útil em Meses (ex: 6)
    val dataInstalacao: Long,       // Data (em timestamp Long) que a peça foi instalada
    val kmInstalacao: Int           // Hodômetro no momento da instalação
)