package ru.example.shedulebstuapp.ui.screen

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp



@Composable
fun DaysRow(
    selectedDay: Int,
    onDayClick: (Int) -> Unit
) {
    val days = listOf("пн", "вт", "ср", "чт", "пт", "Сб", "вс")

    Row {
        days.forEachIndexed { index, day ->

            Button(
                onClick = {onDayClick(index)},
                modifier = Modifier.weight(1f),
                shape  = RectangleShape

            ) {
                Text(text = day, fontSize = 8.sp)
            }

        }
    }
}


