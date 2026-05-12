package com.example.arogyasahaya

import android.app.Application
import com.example.arogyasahaya.data.local.AppDatabase
import com.example.arogyasahaya.data.repository.MedicineRepository
import com.example.arogyasahaya.data.repository.ProfileRepository
import com.example.arogyasahaya.data.repository.VitalRepository

class ArogyaSahayaApplication : Application() {
    val database: AppDatabase by lazy { AppDatabase.getDatabase(this) }
    val profileRepository: ProfileRepository by lazy { ProfileRepository(database.profileDao()) }
    val medicineRepository: MedicineRepository by lazy { MedicineRepository(database.medicineDao()) }
    val vitalRepository: VitalRepository by lazy { VitalRepository(database.vitalDao()) }
}
