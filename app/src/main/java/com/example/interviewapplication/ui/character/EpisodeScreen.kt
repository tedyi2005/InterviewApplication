package com.example.interviewapplication.ui.character

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.interviewapplication.data.model.Character
import com.example.interviewapplication.viewmodels.EpisodeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EpisodeScreen(
      character: Character,
      viewModel: EpisodeViewModel= viewModel()
){
     val episodes by viewModel.episodes.collectAsState()
     val loading by viewModel.loading.collectAsState()

    LaunchedEffect(character.id) {
        viewModel.loadEpisodes(character.episode)
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(character.name) })
        }
    ) { padding ->
         if( loading){
             Box(
                 modifier = Modifier
                     .fillMaxSize()
                     .padding(padding),
                 contentAlignment = androidx.compose.ui.Alignment.Center
             ){
                 CircularProgressIndicator()
             }
         } else {
             LazyColumn(
                 modifier = Modifier
                     .fillMaxWidth()
                     .padding(padding)
             ) {
                 items(episodes){ episode ->
                     Card(
                         modifier = Modifier
                             .fillMaxWidth()
                             .padding(8.dp)
                     ) {
                         Column(modifier = Modifier.padding(12.dp)) {
                             Text(
                                 text = episode.name,
                                 style = MaterialTheme.typography.titleMedium
                             )
                             Text(
                                 text = "air date: ${episode.air_date}",
                                 style = MaterialTheme.typography.bodyMedium
                             )
                         }
                     }

                 }
             }
         }

    }

}