package com.example.a05122025_dev_3.service

import com.example.a05122025_dev_3.models.DataModel
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {

    @GET("jokes/random")
    suspend fun getJokes(): Response<DataModel>
}