package com.example.eduskunta.data.api

import com.example.eduskunta.data.model.Mp
import retrofit2.http.GET

interface MpApiService {
    @GET("mps.json")
    suspend fun getMps(): List<Mp>
}
