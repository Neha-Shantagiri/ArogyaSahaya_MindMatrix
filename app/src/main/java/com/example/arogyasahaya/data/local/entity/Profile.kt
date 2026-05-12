package com.example.arogyasahaya.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "profiles")
data class Profile(
    @PrimaryKey val id: Int = 1, // Single profile
    val name: String,
    val age: Int,
    val conditions: String
)
