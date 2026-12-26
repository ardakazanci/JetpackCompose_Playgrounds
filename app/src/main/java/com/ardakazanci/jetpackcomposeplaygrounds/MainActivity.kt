package com.ardakazanci.jetpackcomposeplaygrounds

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ardakazanci.jetpackcomposeplaygrounds.ui.theme.JetpackComposePlaygroundsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            JetpackComposePlaygroundsTheme {
                SampleGallery()
            }
        }
    }
}
