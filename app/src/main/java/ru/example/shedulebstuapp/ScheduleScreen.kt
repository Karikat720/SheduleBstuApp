package ru.example.shedulebstuapp

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.material3.Text
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.layout.Spacer
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.height
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ScheduleScreen(viewModel: ScheduleViewModel = androidx.lifecycle.viewmodel.compose.viewModel()) {

    val pairs = viewModel.pairs.value

    LaunchedEffect(Unit) {
            viewModel.loadSchedule()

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