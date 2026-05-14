package com.example.interviewapplication.data.model

data class CharacterResponse(
    val results: List<Character>? = emptyList()
)
data class Character (
    val id : Int,
    val name: String,
    val species: String,
    val image: String,
    val episode: List<String>? = emptyList()
)


