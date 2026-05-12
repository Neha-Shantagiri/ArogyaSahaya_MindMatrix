package com.example.arogyasahaya.data.local.dao

import androidx.room.*
import com.example.arogyasahaya.data.local.entity.Vital
import kotlinx.coroutines.flow.Flow

@Dao
interface VitalDao {
    @Query("SELECT * FROM vitals ORDER BY timestamp DESC")
    fun getAllVitals(): Flow<List<Vital>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVital(vital: Vital)
}
