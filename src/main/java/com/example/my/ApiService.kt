package com.example.my

import retrofit2.http.GET

interface ApiService {
    @GET("videos.json")
    suspend fun getVideos(): List<Video>
}