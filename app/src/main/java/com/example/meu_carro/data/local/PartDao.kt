package com.example.meu_carro.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy

@Dao
interface PartDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(part: PartEntity)

    // Adicione outras consultas (queries) que você precisar aqui
    // Ex: Buscar todas as peças de um veículo específico
    // @Query("SELECT * FROM parts WHERE vehicleId = :vehicleId")
    // fun getPartsForVehicle(vehicleId: Long): kotlinx.coroutines.flow.Flow<List<PartEntity>>
}