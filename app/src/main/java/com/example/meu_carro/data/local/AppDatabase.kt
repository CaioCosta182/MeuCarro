package com.example.meu_carro.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

// 1. Anotação @Database
@Database(
    // 2. Lista todas as classes de Entidade
    entities = [
        VehicleEntity::class,
        PartEntity::class,
        MaintenanceEntity::class,
        FuelLogEntity::class
    ],
    // 3. Define a versão do banco
    version = 1,
    // 4. (Opcional, mas recomendado) Desativa a exportação de schemas
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() { // 5. Herda de RoomDatabase

    // 6. Declara funções abstratas para cada DAO
    // O Room usará isso para gerar o código necessário.

    abstract fun vehicleDao(): VehicleDao
    abstract fun partDao(): PartDao
    abstract fun maintenanceDao(): MaintenanceDao
    abstract fun fuelLogDao(): FuelLogDao


}