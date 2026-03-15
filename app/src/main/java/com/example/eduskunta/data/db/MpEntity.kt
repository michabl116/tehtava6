package com.example.eduskunta.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "mps")
data class MpEntity(
    @PrimaryKey val personNumber: Int,
    val firstname: String,
    val lastname: String,
    val party: String,
    val constituency: String,
    val twitter: String?,
    val bornYear: Int
)

