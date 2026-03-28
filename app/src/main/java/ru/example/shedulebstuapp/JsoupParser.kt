package ru.example.shedulebstuapp
import androidx.compose.runtime.mutableStateOf
import org.jsoup.Jsoup
import org.jsoup.nodes.Document
import ru.example.shedulebstuapp.ClassPair
import android.util.Log

class JsoupParser {
    fun parsePairs(doc: Document): List<ClassPair> {
        val listOfPairs = mutableListOf<ClassPair>()

        val activeDay = doc.selectFirst(".week__day.active")

        val pairElements = activeDay?.select(".pair") ?: emptyList()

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
        if (activeDay == null) {
            Log.d("PARSER", "Активный день не найден")
        }
        Log.d("PARSER", "Размер списка: ${listOfPairs.size}")

        return listOfPairs
    }
}