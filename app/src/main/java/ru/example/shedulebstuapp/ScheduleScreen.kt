package ru.example.shedulebstuapp

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.Text
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Spacer
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ScheduleScreen(viewModel: ScheduleViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {

    val week = viewModel.pairsOnWeek.value
    val selected = viewModel.selectedDay.value

    val pairs = week[selected] ?: emptyList()

    val days = listOf("пн", "вт", "ср", "чт", "пт", "Сб", "вс")

    LaunchedEffect(Unit) {
            viewModel.loadSchedule()
    }

    Row {
        days.forEachIndexed { index, day ->

            Button(
                onClick = {viewModel.selectDay(index)},
                modifier = Modifier.weight(1f)
            ) {
                Text(text = day, fontSize = 16.sp)
            }

        }
    }

    LazyColumn {

        items(pairs) { pair ->

            Text(pair.number)

            Text(pair.subject)

            Text(pair.time)

            Text(pair.teacher)

            Spacer(Modifier.height(16.dp))

        }
    }
}