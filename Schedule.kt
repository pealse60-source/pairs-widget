package com.example.pairs

import java.time.DayOfWeek
import java.time.LocalTime

enum class Weeks { ALL, ODD, EVEN }

data class Para(
    val start: LocalTime,
    val end: LocalTime,
    val title: String,
    val room: String = "",
    val weeks: Weeks = Weeks.ALL
)

object Schedule {
    private fun t(h: Int, m: Int) = LocalTime.of(h, m)

    // Времена пар — поменяй под свой вуз
    private val p1 = t(8, 30) to t(10, 0)
    private val p2 = t(10, 10) to t(11, 40)
    private val p3 = t(12, 0) to t(13, 30)
    private val p4 = t(13, 40) to t(15, 10)
    private val p5 = t(15, 20) to t(16, 50)

    private fun para(
        slot: kotlin.Pair<LocalTime, LocalTime>,
        title: String,
        room: String = "",
        weeks: Weeks = Weeks.ALL
    ) = Para(slot.first, slot.second, title, room, weeks)

    // ВПИШИ СВОИ ПАРЫ ТУТ. weeks = Weeks.ODD (нечётная) / Weeks.EVEN (чётная) / не указывать (каждую)
    val week: Map<DayOfWeek, List<Para>> = mapOf(
        DayOfWeek.MONDAY to listOf(
            para(p1, "Матанализ", "305"),
            para(p2, "Программирование", "412", Weeks.ODD),
            para(p2, "Физика", "218", Weeks.EVEN),
            para(p3, "Английский", "101"),
        ),
        DayOfWeek.TUESDAY to listOf(
            para(p2, "Алгебра", "305"),
            para(p3, "История", "Акт. зал", Weeks.ODD),
            para(p4, "Базы данных", "410"),
        ),
        DayOfWeek.WEDNESDAY to listOf(
            para(p1, "Базы данных", "410", Weeks.EVEN),
            para(p2, "Физика", "218"),
        ),
        DayOfWeek.THURSDAY to listOf(
            para(p1, "Матанализ", "305"),
            para(p3, "Английский", "101", Weeks.ODD),
            para(p4, "Программирование", "412"),
        ),
        DayOfWeek.FRIDAY to listOf(
            para(p2, "Базы данных", "410"),
            para(p3, "Физкультура", "Спортзал", Weeks.EVEN),
        ),
    )

    fun forDay(d: DayOfWeek, odd: Boolean): List<Para> = week[d].orEmpty().filter {
        it.weeks == Weeks.ALL || (it.weeks == Weeks.ODD) == odd
    }
}
