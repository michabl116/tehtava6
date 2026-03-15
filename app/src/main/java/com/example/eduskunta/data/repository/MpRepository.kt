package com.example.eduskunta.data.repository

import com.example.eduskunta.data.api.MpApiService
import com.example.eduskunta.data.db.MpDao
import com.example.eduskunta.data.db.MpEntity
import com.example.eduskunta.data.db.RatingEntity
import kotlinx.coroutines.flow.Flow


class MpRepository(
    private val api: MpApiService,
    private val dao: MpDao
) {

    val allMps: Flow<List<MpEntity>> = dao.getAllMps()

    suspend fun refreshMps() {
        val remote = api.getMps()
        val entities = remote.map {
            MpEntity(
                personNumber = it.personNumber,
                firstname = it.firstname,
                lastname = it.lastname,
                party = it.party,
                constituency = it.constituency,
                twitter = it.twitter,
                bornYear = it.bornYear
            )
        }
        dao.insertAll(entities)
    }

    fun getRatings(mpId: Int) = dao.getRatings(mpId)

    suspend fun addRating(mpId: Int, positive: Boolean, comment: String) {
        dao.insertRating(
            RatingEntity(
                mpId = mpId,
                date = System.currentTimeMillis(),
                isPositive = positive,
                comment = comment
            )
        )
    }
}
