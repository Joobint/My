package com.example.my

import CategoryRow
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.my.ui.theme.NetflixRed
import com.example.my.utils.groupVideos

@Composable
fun HomeScreen(
    viewModel: VideoViewModel,
    onPlay: (Video) -> Unit
) {

    val videos = viewModel.videos.value
    var query by remember { mutableStateOf("") }
    var selected by remember { mutableStateOf<Video?>(null) }
    var showDialog by remember { mutableStateOf(false) }


    val categories = remember(query, videos) {

        val filteredVideos = if (query.isBlank()) {
            videos
        } else {
            videos.filter {
                it.title.contains(query, ignoreCase = true)
            }
        }

        groupVideos(filteredVideos)
    }



    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(NetflixRed.copy(alpha = 0.22f))
    ) {

        Column {

            //  SEARCH BAR
            TextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text("Search movies, shows...") },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            )


// CATEGORY LIST
            LazyColumn {

                items(categories) { category ->

                    CategoryRow(
                        category = category,
                        onFocus = { selected = it },
                        onClick = {
                            selected = it
                            showDialog = true
                        }
                    )
                }
            }

        }
        //  DIALOG MODEL PREVIEW SCREEN
        if (showDialog && selected != null) {

            Dialog(
                onDismissRequest = {
                    showDialog = false
                },
                properties = DialogProperties(
                    usePlatformDefaultWidth = false
                )
            ) {

                FrontPreview(
                    video = selected!!,

                    // play full player
                    onPlay = {
                        showDialog = false
                        onPlay(it)
                    }
                )
            }
        }
    }
}
