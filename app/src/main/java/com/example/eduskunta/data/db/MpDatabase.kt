package com.example.eduskunta.data.db

import androidx.room.Database
import androidx.room.RoomDatabase


@Database(entities = [MpEntity::class, RatingEntity::class], version = 1)
abstract class MpDatabase : RoomDatabase() {
    abstract fun mpDao(): MpDao
}
