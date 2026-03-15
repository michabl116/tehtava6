package com.example.eduskunta.data.api

import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory

object ApiClient {
     const val BASE_URL = "https://users.metropolia.fi/~peterh/"

    val api: MpApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(MoshiConverterFactory.create())
            .build()
            .create(MpApiService::class.java)
    }
}
