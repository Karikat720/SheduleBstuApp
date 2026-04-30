package ru.example.shedulebstuapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import ru.example.shedulebstuapp.ui.screen.ScheduleScreen
import ru.example.shedulebstuapp.ui.theme.SheduleBstuAppTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SheduleBstuAppTheme {
                ScheduleScreen()
            }
        }
    }
}



