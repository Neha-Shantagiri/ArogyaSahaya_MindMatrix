package com.example.arogyasahaya.data.repository

import com.example.arogyasahaya.data.local.dao.ProfileDao
import com.example.arogyasahaya.data.local.entity.Profile
import kotlinx.coroutines.flow.Flow

class ProfileRepository(private val profileDao: ProfileDao) {
    val profile: Flow<Profile?> = profileDao.getProfile()

    suspend fun saveProfile(profile: Profile) {
        profileDao.insertOrUpdate(profile)
    }
}
