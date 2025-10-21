package com.example.meu_carro
import com.example.meu_carro.data.local.FuelLogDao
import com.example.meu_carro.data.local.FuelLogEntity
import com.example.meu_carro.data.local.MaintenanceDao
import com.example.meu_carro.data.local.MaintenanceEntity
import com.example.meu_carro.data.local.PartDao
import com.example.meu_carro.data.local.PartEntity
import com.example.meu_carro.data.local.VehicleDao
import com.example.meu_carro.data.local.VehicleEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Repositório principal do aplicativo.
 * Abstrai o acesso às fontes de dados (no caso, os DAOs do Room).
 * É a única fonte de verdade para os ViewModels.
 */
@Singleton // 1. Garante que haverá apenas uma instância deste repositório no app.
class MainRepository @Inject constructor(
    // 2. O Hilt injetará os DAOs que aprendemos a prover no DatabaseModule.
    private val vehicleDao: VehicleDao,
    private val partDao: PartDao,
    private val maintenanceDao: MaintenanceDao,
    private val fuelLogDao: FuelLogDao
) {

    // --- Funções do VehicleDao ---

    /**
     * Insere ou atualiza um veículo no banco de dados.
     */
    suspend fun insertVehicle(vehicle: VehicleEntity) {
        vehicleDao.insert(vehicle)
    }

    /**
     * Busca um veículo específico pelo seu ID.
     */
    suspend fun getVehicleById(id: Long): VehicleEntity? {
        return vehicleDao.getVehicleById(id)
    }

    /**
     * Retorna um Flow (fluxo) reativo com a lista de todos os veículos.
     * O ViewModel pode "observar" este Flow para receber atualizações automáticas.
     */
    fun getAllVehicles(): Flow<List<VehicleEntity>> {
        return vehicleDao.getAllVehicles()
    }

    // --- Funções do PartDao ---

    /**
     * Insere uma nova peça no banco de dados.
     */
    suspend fun insertPart(part: PartEntity) {
        partDao.insert(part)
    }

    // --- Funções do MaintenanceDao ---

    /**
     * Insere um novo registro de manutenção.
     */
    suspend fun insertMaintenance(maintenance: MaintenanceEntity) {
        maintenanceDao.insert(maintenance)
    }

    // --- Funções do FuelLogDao ---

    /**
     * Insere um novo registro de abastecimento.
     */
    suspend fun insertFuelLog(log: FuelLogEntity) {
        fuelLogDao.insert(log)
    }

    /**
     * Busca o último abastecimento de um veículo (baseado no hodômetro).
     * Usado para o cálculo de média.
     */
    suspend fun getLatestFuelLog(vehicleId: Long): FuelLogEntity? {
        return fuelLogDao.getLatestFuelLog(vehicleId)
    }
}