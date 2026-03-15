package com.example.eduskunta.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface MpDao {

    @Query("SELECT * FROM mps ORDER BY lastname")
    fun getAllMps(): Flow<List<MpEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(mps: List<MpEntity>)

    // Ratings
    @Query("SELECT * FROM ratings WHERE mpId = :mpId ORDER BY date DESC")
    fun getRatings(mpId: Int): Flow<List<RatingEntity>>

    @Insert
    suspend fun insertRating(rating: RatingEntity)
}
