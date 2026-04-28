package com.example.my

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class VideoViewModel : ViewModel()
{
    var videos = mutableStateOf<List<Video>>(emptyList())
        private set

    init {
        loadVideos()
    }

    private fun loadVideos() {
        viewModelScope.launch {
            try {
                videos.value = RetrofitClient.api.getVideos()
            } catch (e: Exception) {
                videos.value = emptyList()
            }
        }
    }
}