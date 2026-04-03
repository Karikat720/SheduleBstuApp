package ru.example.shedulebstuapp

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.jsoup.Jsoup
import android.util.Log

class ScheduleViewModel : ViewModel() {

    val pairsOnWeek = mutableStateOf<Map<Int, List<ClassPair>>>(emptyMap())
    val selectedDay = mutableStateOf(0)

    fun loadSchedule() {
        viewModelScope.launch(Dispatchers.IO) {

            try {
                val url = "https://t.bstu.ru/raspisaniya/gruppy/isk-233-73"

                val doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                    .get()

/*                Log.d("CHECK", "pair: ${doc.select(".pair").size}")
                Log.d("CHECK", "pair__name: ${doc.select(".pair__name").size}")
                Log.d("CHECK", "mobile: ${doc.select(".week-mobile__pair-name").size}")*/

                val parser = JsoupParser()

                val (week, activeIndex) = parser.parsePairs(doc)

                pairsOnWeek.value = week
                selectedDay.value = activeIndex

            } catch (e: Exception) {
                Log.d("ERROR", e.message.toString())
            }
            Log.d("VM", "loadschedule вызван")
        }
    }

    fun selectDay(index: Int) {
        selectedDay.value = index
        Log.d("VM", "Выбран день: $index")
    }
}