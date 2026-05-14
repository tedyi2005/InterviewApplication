package com.example.interviewapplication.repos

import com.example.interviewapplication.data.api.RetrofitInstance
import com.example.interviewapplication.data.model.Character
import com.example.interviewapplication.data.model.Episodes

class RickRepository {

    suspend fun getCharacters() : List<Character> {
        return RetrofitInstance.api.getCharacters().results ?: emptyList()
    }

    suspend fun getEpisodes(urls: List<String>) : List<Episodes> {
       return urls.map { url ->
           try {
               RetrofitInstance.api.getEpisode(url)
           } catch (e: Exception) {
               e.printStackTrace()
               null
           }
       }.filterNotNull()
    }
}