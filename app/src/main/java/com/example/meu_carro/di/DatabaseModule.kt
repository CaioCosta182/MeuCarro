package com.example.meu_carro.di

import android.content.Context
import androidx.room.Room
import com.example.meu_carro.data.local.AppDatabase
import com.example.meu_carro.data.local.FuelLogDao
import com.example.meu_carro.data.local.MaintenanceDao
import com.example.meu_carro.data.local.PartDao
import com.example.meu_carro.data.local.VehicleDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class) // Define que as dependências viverão enquanto o app viver
object DatabaseModule {

    // Provedor para o AppDatabase
    @Provides
    @Singleton // Garante que só existirá UMA instância do banco
    fun provideAppDatabase(
        @ApplicationContext context: Context // Pede o contexto do app ao Hilt
    ): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "meu_carro_db" // Nome do arquivo do banco de dados
        )
            .fallbackToDestructiveMigration() // (Opcional, mas útil em dev)
            .build()
    }

    // --- Provedores para os DAOs ---
    // O Hilt sabe como criar o AppDatabase (função acima),
    // então ele pode usá-lo para prover os DAOs.

    @Provides
    fun provideVehicleDao(appDatabase: AppDatabase): VehicleDao {
        return appDatabase.vehicleDao()
    }

    @Provides
    fun providePartDao(appDatabase: AppDatabase): PartDao {
        return appDatabase.partDao()
    }

    @Provides
    fun provideMaintenanceDao(appDatabase: AppDatabase): MaintenanceDao {
        return appDatabase.maintenanceDao()
    }

    @Provides
    fun provideFuelLogDao(appDatabase: AppDatabase): FuelLogDao {
        return appDatabase.fuelLogDao()
    }
}