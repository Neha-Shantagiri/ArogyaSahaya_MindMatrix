package com.example.arogyasahaya.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.arogyasahaya.data.local.dao.MedicineDao
import com.example.arogyasahaya.data.local.dao.ProfileDao
import com.example.arogyasahaya.data.local.dao.VitalDao
import com.example.arogyasahaya.data.local.entity.Medicine
import com.example.arogyasahaya.data.local.entity.Profile
import com.example.arogyasahaya.data.local.entity.Vital

@Database(entities = [Profile::class, Medicine::class, Vital::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun profileDao(): ProfileDao
    abstract fun medicineDao(): MedicineDao
    abstract fun vitalDao(): VitalDao

    companion object {
        @Volatile
        private var Instance: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, AppDatabase::class.java, "arogyasahaya_database")
                    .build()
                    .also { Instance = it }
            }
        }
    }
}
