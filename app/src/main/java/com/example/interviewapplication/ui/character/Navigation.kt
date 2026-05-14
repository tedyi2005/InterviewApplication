package com.example.interviewapplication.ui.character

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.interviewapplication.data.model.Character


@Composable
fun AppNavigation(){
    val navController = rememberNavController()

    var selectedCharacter by remember {
        mutableStateOf<Character?>(null)
    }

    NavHost(
        navController = navController,
        startDestination = "characters"
    ){
        composable ("characters"){
            CharacterListScreen{  character ->
                selectedCharacter = character
                navController.navigate("episode")
            }
        }
        composable ("episode"){
            selectedCharacter?.let { character ->
                EpisodeScreen(character = character)
            }
        }
    }

}