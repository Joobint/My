package com.example.my.utils


import com.example.my.Video
import com.example.my.VideoCategory

fun groupVideos(videos: List<Video>): List<VideoCategory> {

    val safeList = videos.map { video ->

        val safeCategory = video.category
            ?.trim()                      //  space remove ചെയ്യുന്നു
            ?.takeIf { it.isNotEmpty() }  //  empty check
            ?: "Others"                   //  fallback category

        video.copy(category = safeCategory)
    }
    return safeList.groupBy { it.category }
        .map { (name, list) ->
            VideoCategory(
                name = name,
                videos = list
            )
        }
}