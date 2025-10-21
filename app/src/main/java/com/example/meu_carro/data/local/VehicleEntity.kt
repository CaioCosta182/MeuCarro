package com.example.meu_carro.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "vehicles") // Define o nome da tabela no banco
data class VehicleEntity(
    @PrimaryKey(autoGenerate = true) // Faz o ID ser gerado automaticamente
    val id: Long = 0,
    val nome: String,          // Ex: "Meu Gol"
    val marca: String,         // Ex: "Volkswagen"
    val ano: Int,
    val hodometro: Int         // Hodômetro atual do veículo
)