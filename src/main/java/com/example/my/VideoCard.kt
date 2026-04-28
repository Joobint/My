package com.example.my

import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.clickable
import androidx.compose.foundation.focusable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage


@Composable
fun VideoCard(video: Video, onFocus:(Video)-> Unit, onClick: (Video) -> Unit) {

    var focused by remember { mutableStateOf(false) }

    Card(
        modifier = Modifier
            .padding(10.dp)
            .scale(if (focused) 1.15f else 1f)
            .animateContentSize()
            .onFocusChanged { focused = it.isFocused
                if (it.isFocused) onFocus(video)
            }
            .focusable()
            .clickable { onClick(video) }
    ) {

        Column {

            AsyncImage(
                model = video.thumbnail,
                contentDescription = null,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(130.dp)
            )
            Text(
                text = video.title,
                color = if(focused)Color.Black else Color.DarkGray,
                modifier = Modifier
                    .padding(8.dp)
            )
        }
    }
}

