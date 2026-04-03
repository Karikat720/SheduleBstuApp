package ru.example.shedulebstuapp
import androidx.compose.runtime.mutableStateOf
import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import ru.example.shedulebstuapp.ClassPair
import android.util.Log

class JsoupParser {
    fun parsePairs(doc: Document): Pair <Map<Int, List<ClassPair>>, Int> {

        val result = mutableMapOf<Int, List<ClassPair>>()

        val days = doc.select(".week__day").take(7)

        var activeIndex = 0

        for ((index, day) in days.withIndex()) {
            if(day.hasClass("active")) {
                activeIndex = index
            }

            val listOfPairs = mutableListOf<ClassPair>()

            val pairElements = day.select(".pair") ?: emptyList()

            for (pairElement in pairElements) {
                val number = pairElement
                    .selectFirst(".pair__number")
                    ?.text()
                    ?: ""

                val subject = pairElement
                    .selectFirst(".pair__name")
                    ?.text()
                    ?: "---"

                val cabinet = pairElement
                    .selectFirst(".pair__cabinet")
                    ?.text()
                    ?: ""

                val teacher = pairElement
                    .selectFirst(".pair__teacher-name")
                    ?.text()
                    ?: ""

                val time = pairElement
                    .selectFirst(".pair__time")
                    ?.text()
                    ?: ""

                val pair = ClassPair(
                    number = number,
                    subject = subject,
                    cabinet = cabinet,
                    teacher = teacher,
                    time = time
                )

                listOfPairs.add(pair)
            }

            Log.d("PARSER", "Размер списка: ${listOfPairs.size}")
            Log.d("PARSER", "Всего дней: ${days.size}")

            result[index] = listOfPairs
        }

        return Pair(result, activeIndex)
    }
}