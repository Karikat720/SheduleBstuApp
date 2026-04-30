package ru.example.shedulebstuapp.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.material3.Text
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Spacer
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Button
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import ru.example.shedulebstuapp.ScheduleViewModel

@Composable
fun ScheduleScreen(viewModel: ScheduleViewModel = viewModel()) {

    val week = viewModel.pairsOnWeek.value
    val selected = viewModel.selectedDay.value

    val pairs = week[selected] ?: emptyList()

    LaunchedEffect(Unit) {
        viewModel.loadSchedule()
    }

    Column(
        modifier = Modifier.statusBarsPadding()
    ) {

        DaysRow(
            selectedDay = selected,
            onDayClick = { viewModel.selectDay(it) }
        )
        LazyColumn {
            items(pairs) { pair ->
                PairItem(pair)
            }
        }
    }
}
@Composable
@Preview(showBackground = true, showSystemUi = true)
private fun ScheduleScreenPreview() {
    ScheduleScreen()
}