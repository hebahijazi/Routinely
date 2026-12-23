package com.example.routinely

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.routinely.navigation.RoutinelyApp
import com.example.routinely.ui.theme.RoutinelyTheme

/**
 * Single activity that hosts the whole app.
 *
 * @author Heba Hijazi
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val lightBars = SystemBarStyle.light(Color.TRANSPARENT, Color.TRANSPARENT)
        enableEdgeToEdge(statusBarStyle = lightBars, navigationBarStyle = lightBars)
        setContent {
            RoutinelyTheme {
                RoutinelyApp()
            }
        }
    }
}