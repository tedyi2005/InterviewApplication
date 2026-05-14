package com.example.interviewapplication.data.api

import com.example.interviewapplication.data.model.CharacterResponse
import com.example.interviewapplication.data.model.Episodes
import retrofit2.http.GET
import retrofit2.http.Url

interface RickApi {

    @GET("character")
    suspend fun getCharacters() : CharacterResponse

    @GET
    suspend fun getEpisode(@Url url: String) : Episodes


}