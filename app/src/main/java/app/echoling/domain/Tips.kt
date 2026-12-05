package app.echoling.domain

import kotlinx.serialization.Serializable

/** Advice for living with the language outside the app: what to watch, listen to, read, how to speak and write. */
@Serializable
data class Tip(val level: String = "A1", val kind: String = "habit", val text: Map<String, String> = emptyMap(), val find: String = "") {
    val key get() = (text["en"] ?: text["ru"] ?: "").hashCode().toString()
}

@Serializable
data class TipFile(val tips: List<Tip> = emptyList())

object Tips {
    val LEVELS = listOf("A1", "A2", "B1", "B2", "C1")

    /** The learner's level in a course: that of the next chapter, or of the last one when all are done. */
    fun level(course: Course, p: Progress): String {
        val next = course.chapters.firstOrNull { c -> c.id !in p.tested && p.lessonsDone(c.id) < course.lessons(c).size }
        return (next ?: course.chapters.lastOrNull())?.level ?: "A1"
    }

    /** Today's tip for the level: not yet done ones first; [shift] gives another. */
    fun today(all: List<Tip>, level: String, day: Long, done: Set<String>, shift: Int = 0): Tip? {
        val here = all.filter { it.level == level }.ifEmpty { all.filter { LEVELS.indexOf(it.level) <= LEVELS.indexOf(level) } }
        if (here.isEmpty()) return null
        val fresh = here.filter { it.key !in done }.ifEmpty { here }
        return fresh[((day + shift) % fresh.size).toInt().let { if (it < 0) it + fresh.size else it }]
    }

    fun kindTitle(kind: String) = when (kind) {
        "watch" -> tr("Посмотри", "Watch")
        "listen" -> tr("Послушай", "Listen")
        "read" -> tr("Почитай", "Read")
        "speak" -> tr("Поговори", "Speak")
        "write" -> tr("Напиши", "Write")
        else -> tr("Привычка", "Habit")
    }
}
