package com.example.eduskunta.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ratings")
data class RatingEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val mpId: Int,
    val date: Long,
    val isPositive: Boolean,
    val comment: String
)

