package ru.example.shedulebstuapp

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.jsoup.Jsoup
import android.util.Log

class ScheduleViewModel : ViewModel() {

    val pairs = mutableStateOf<List<ClassPair>>(emptyList())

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

                val result = parser.parsePairs(doc)

                pairs.value = result
            } catch (e: Exception) {
                Log.d("ERROR", e.message.toString())
            }

        }
    }
}