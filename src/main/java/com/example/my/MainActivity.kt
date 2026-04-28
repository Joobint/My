package com.example.my

import PlayerScreen
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.tv.material3.ExperimentalTvMaterial3Api
import com.example.my.Splash.AnimatedSplashScreen
import com.example.my.ui.theme.MyTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalTvMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContent {

            MyTheme {

                val viewModel: VideoViewModel = viewModel()


                var selected by remember { mutableStateOf<Video?>(null) }
                var showSplash by remember { mutableStateOf(true) }


                when {

                    //  SPLASH FIRST
                    showSplash -> {
                        AnimatedSplashScreen {
                            showSplash = false
                        }
                    }


                    //  HOME SCREEN
                    selected == null -> {
                        HomeScreen(viewModel) {
                            selected = it
                        }
                    }

                    //  PLAYER SCREEN
                    else -> {
                        PlayerScreen(
                            video = selected!!) {

                            selected = null
                        }

                    }
                }
            }
        }
    }
}

