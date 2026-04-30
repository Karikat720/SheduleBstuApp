package ru.example.shedulebstuapp.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.key.Key.Companion.R
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ru.example.shedulebstuapp.ClassPair

@Composable
fun PairItem(pair: ClassPair) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(10.dp),
        shape = RoundedCornerShape(15.dp),
        elevation = CardDefaults.cardElevation(5.dp)
    ){
        Row (
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column(modifier = Modifier
                .weight(1f)
                .padding(start = 30.dp))  {
                Text(pair.number)

                Text(
                    pair.subject,
                    fontWeight = FontWeight.Bold
                )

                Text(pair.cabinet,
                        modifier = Modifier.padding(start = 20.dp))

            }
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(end = 60.dp, top = 25.dp),
                horizontalAlignment = Alignment.End
            ){

                Text(
                    pair.time,
                    textAlign = TextAlign.End,
                )

                Text(
                    pair.teacher,
                    textAlign = TextAlign.End
                    )


            }
        }
    }

}