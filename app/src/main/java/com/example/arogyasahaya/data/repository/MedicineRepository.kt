package com.example.arogyasahaya.data.repository

import com.example.arogyasahaya.data.local.dao.MedicineDao
import com.example.arogyasahaya.data.local.entity.Medicine
import kotlinx.coroutines.flow.Flow

class MedicineRepository(private val medicineDao: MedicineDao) {
    val allMedicines: Flow<List<Medicine>> = medicineDao.getAllMedicines()

    suspend fun addMedicine(medicine: Medicine) {
        medicineDao.insertMedicine(medicine)
    }

    suspend fun deleteMedicine(medicine: Medicine) {
        medicineDao.deleteMedicine(medicine)
    }
}
