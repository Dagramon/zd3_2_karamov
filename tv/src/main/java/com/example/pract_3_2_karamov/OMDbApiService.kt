package com.example.pract_3_2_karamov

import retrofit2.http.GET
import retrofit2.http.Query

interface OMDbApiService {
    @GET("/")
    suspend fun searchMovies(
        @Query("s") searchQuery:String,
        @Query ("apikey") apiKey:String="5d7eec32"
    ): MovieSearch

}