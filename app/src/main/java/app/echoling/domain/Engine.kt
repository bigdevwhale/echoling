package app.echoling.domain

import java.time.DayOfWeek
import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId
import kotlin.random.Random

/** What a finished lesson brought, for the result screen. */
data class Outcome(
    val food: Int,
    val shells: Int,
    val egg: String? = null,
    val eggWhy: String = "",
    val grew: List<Long> = emptyList(),
    val flameLit: Boolean = false,
    /** A flame rest kept last week's flame. */
    val rested: Boolean = false,
    /** Pets that reached a new level: id → level. */
    val levels: List<Pair<Long, Int>> = emptyList(),
    /** What the leader found after the day's first lesson, and how much. */
    val find: Find? = null,
    val findN: Int = 0,
    val wagerWon: Boolean = false,
    /** A blitz: its score, and whether it beat the record. */
    val blitz: Int? = null,
    val record: Boolean = false,
    val chapterDone: String? = null,
    val testPassed: Boolean? = null,
    val learned: Int = 0,
    /** The year's festive lesson done, and whether it brought the festive view of the town. */
    val fest: Boolean = false,
    val festScene: Boolean = false,
    /** A placement test: the level to begin from. */
    val placed: String? = null,
    /** The chapters a placement test or a level exam opened. */
    val placedOpened: Int = 0,
    /** A level exam: its level (passed or not is [testPassed]). */
    val levelExam: String? = null,
    /** A section's test: the section's key (passed or not is [testPassed]); whether it counted the section's lessons done. */
    val sectionExam: String? = null,
    val sectionOpened: Boolean = false,
)

/** The rules of the game, as pure functions of the world. */
object Engine {
    /**
     * «Start from this level»: chapters of [level] and the levels after it that a test opened (a placement test or a chapter test)
     * close again and wait for their lessons; chapters finished lesson by lesson stay done.
     */
    fun startFrom(course: Course, p: Progress, level: String): Progress {
        val from = Tips.LEVELS.indexOf(level).coerceAtLeast(0)
        val back = course.chapters.filter { Tips.LEVELS.indexOf(it.level) >= from && it.id in p.tested }.map { it.id }.toSet()
        if (back.isEmpty()) return p
        return p.copy(tested = p.tested - back, gold = p.gold - back, done = p.done - back)
    }

    /** «Take this chapter again» (#63): its lessons, test and gold are undone, so it is the next one to study; words and pets stay. */
    fun restart(p: Progress, chapter: String): Progress =
        p.copy(tested = p.tested - chapter, gold = p.gold - chapter, done = p.done - chapter, passed = p.passed.filterNot { it.startsWith("$chapter|") }.toSet())

    /** Chapters [startFrom] would close. */
    fun openedByTest(course: Course, p: Progress, level: String): Int {
        val from = Tips.LEVELS.indexOf(level).coerceAtLeast(0)
        return course.chapters.count { Tips.LEVELS.indexOf(it.level) >= from && it.id in p.tested }
    }

    const val LESSON_FOOD = 12
    const val LESSON_SHELLS = 5
    const val QUEST_SHELLS = 30

    fun finish(w0: World, r: LessonResult, course: Course?, now: Long, today: Long, weather: Weather?, rnd: Random = Random(now)): Pair<World, Outcome> {
        var w = w0
        val ab = Abilities.of(w)
        // memory
        val cards = w.cards.toMutableMap()
        val mistakes = w.mistakes.toMutableMap()
        var learned = 0
        var oldWords = 0
        var wrongThenRight = false
        for ((key, g) in r.grades) {
            val old = cards[key]
            if (old == null) {
                // a word is learned in a lesson that brings it; practice of words met before (a test may have opened them) is not that
                if (key.contains("|w|") && r.kind != LessonKind.REVIEW) learned++
                cards[key] = Memory.first(g, now).let { Card(it.stability, it.difficulty, now) }
            } else {
                if (now - old.at > 30 * Memory.DAY) oldWords++
                if (old.lapses > 0 && g >= Grade.GOOD) wrongThenRight = true
                val t = Memory.review(old.trace(), g, now)
                cards[key] = Card(t.stability, t.difficulty, now, old.n + 1, old.lapses + if (g == Grade.AGAIN) 1 else 0)
            }
            if (g == Grade.AGAIN) mistakes[key] = (mistakes[key] ?: 0) + 1
            else if (mistakes.containsKey(key) && g >= Grade.GOOD) mistakes[key] = (mistakes[key]!! - 1).takeIf { it > 0 } ?: 0
        }
        w = w.copy(cards = cards, mistakes = mistakes.filterValues { it > 0 })
        val r2 = r.copy(oldWords = oldWords)

        // progress in the course
        var chapterDone: String? = null
        var testPassed: Boolean? = null
        var sectionExam: String? = null
        var sectionOpened = false
        // words of chapters a test opened: known without a lesson, so they count in the vocabulary too (#11)
        var knownByTest = 0
        fun unmet(cs: List<Chapter>) = cs.flatMap { it.words }.distinctBy { it.id }.count { Keys.word(r.lang, it.id) !in w.cards }
        if (course != null && r.chapter != null) {
            val p = w.courses[r.lang] ?: Progress(r.lang, started = today)
            val c = course.chapter(r.chapter)
            val plans = c?.let { course.lessons(it) }.orEmpty()
            // a section's test: passed while the section is the one in hand, its lessons count as done
            val np = if (r.kind == LessonKind.TEST && r.section.isNotEmpty()) {
                val sec = c?.let { course.section(it, r.section) }
                val pass = r.wrong <= ab.testSlack
                testPassed = pass
                sectionExam = r.section
                if (pass && sec != null && sec.plans.isNotEmpty()) {
                    val end = sec.plans.last().n + 1
                    val cur = p.lessonsDone(r.chapter)
                    sectionOpened = cur >= sec.plans.first().n && cur < end
                    if (sectionOpened) {
                        if (end >= plans.size) chapterDone = r.chapter
                        knownByTest += sec.words.distinctBy { it.id }.count { Keys.word(r.lang, it.id) !in w.cards }
                    }
                    p.copy(done = if (sectionOpened) p.done + (r.chapter to end) else p.done, passed = p.passed + "${r.chapter}|${r.section}")
                } else p
            } else when (r.kind) {
                LessonKind.TEST -> {
                    val pass = r.wrong <= ab.testSlack
                    testPassed = pass
                    if (pass) {
                        val wasDone = p.lessonsDone(r.chapter) >= plans.size || r.chapter in p.tested
                        if (!wasDone) { chapterDone = r.chapter; if (c != null) knownByTest += unmet(listOf(c)) }
                        p.copy(tested = p.tested + r.chapter, done = p.done + (r.chapter to plans.size), gold = if (wasDone && r.wrong == 0) p.gold + r.chapter else p.gold)
                    } else p
                }
                else -> if (r.lessonN == p.lessonsDone(r.chapter)) {
                    val n = r.lessonN + 1
                    if (n >= plans.size && plans.isNotEmpty()) chapterDone = r.chapter
                    p.copy(done = p.done + (r.chapter to n))
                } else p
            }
            w = w.copy(courses = w.courses + (r.lang to np))
        }

        // a level exam opens every chapter of its level not done yet
        var levelExam: String? = null
        var examOpened = 0
        if (course != null && r.kind == LessonKind.TEST && r.level.isNotEmpty()) {
            levelExam = r.level
            val pass = r.wrong <= ab.levelSlack
            testPassed = pass
            val p = w.courses[r.lang] ?: Progress(r.lang, started = today)
            val open = course.chapters.filter { it.level == r.level && it.id !in p.tested && p.lessonsDone(it.id) < course.lessons(it).size }
            if (pass && open.isNotEmpty()) {
                examOpened = open.size
                knownByTest += unmet(open)
                w = w.copy(courses = w.courses + (r.lang to p.copy(
                    tested = p.tested + open.map { it.id }, done = p.done + open.associate { it.id to course.lessons(it).size })))
            }
        }

        // a placement test opens every level passed in a row from A1: at most one mistake there
        var placed: String? = null
        var placedOpened = 0
        if (course != null && r.placeAsked.isNotEmpty()) {
            val passed = Tips.LEVELS.takeWhile { lv -> (r.placeAsked[lv] ?: 0) >= 4 && (r.placeWrong[lv] ?: 0) <= 1 }
            placed = Tips.LEVELS.getOrElse(passed.size) { Tips.LEVELS.last() }
            val p = w.courses[r.lang] ?: Progress(r.lang, started = today)
            val open = course.chapters.filter { it.level in passed && it.id !in p.tested }
            placedOpened = open.size
            knownByTest += unmet(open)
            if (open.isNotEmpty()) w = w.copy(courses = w.courses + (r.lang to p.copy(
                tested = p.tested + open.map { it.id }, done = p.done + open.associate { it.id to course.lessons(it).size })))
        }

        // the day
        val hour = Abilities.hour(now)
        val d0 = w.day(today)
        val d = d0.copy(
            seconds = d0.seconds + r.seconds, lessons = d0.lessons + 1, newWords = d0.newWords + learned,
            reviews = d0.reviews + r.grades.count { w0.cards.containsKey(it.key) }, spoke = d0.spoke + r.spoke, heard = d0.heard + r.heard,
            typed = d0.typed + r.typed, right = d0.right + r.right, wrong = d0.wrong + r.wrong, perfect = d0.perfect + if (r.perfect) 1 else 0,
        )
        val lastDay = w.days.keys.filter { it < today && (w.days[it]?.lessons ?: 0) > 0 }.maxOrNull()

        // counters
        val counts = w.counts.toMutableMap()
        fun add(k: String, n: Int) { if (n != 0) counts[k] = (counts[k] ?: 0) + n }
        add("lessons", 1); add("wrong", r.wrong); add("right", r.right); add("heard", r.heard); add("spoke", r.spoke)
        add("typed", r.typed); add("pairs", r.pairs); add("asked", r.asked); add("learned", learned + knownByTest)
        if (r.kind == LessonKind.GRAMMAR || r.grammar) add("grammar", 1)
        if (chapterDone != null) add("chapters", 1)
        if (d0.lessons == 0) add("studyDays", 1)
        w = w.copy(counts = counts)

        // food and shells
        var food = ((LESSON_FOOD + r.right + if (r.perfect) 5 else 0) * ab.food(hour, r2, weather)).toInt()
        if (ab.has(Ability.HARD) && r.wrong >= 3) food += 5
        var shells = LESSON_SHELLS + (if (r.perfect) 5 else 0) + (if (chapterDone != null) 20 else 0)
        if (ab.has(Ability.LUCK) && rnd.nextInt(10) == 0) shells *= 2
        if (ab.has(Ability.FINDS) && rnd.nextInt(6) == 0) shells += 8
        if (ab.has(Ability.DEBT) && r.kind == LessonKind.REVIEW && dueCount(w0, r.lang, now) > 50) shells += 5
        if (ab.has(Ability.BALANCE) && (d.minutes - w.settings.goal) in -1..1) shells += 5
        // a blitz: a feather for each right answer, more for a new record
        var blitz: Int? = null
        var record = false
        if (r.blitz) {
            blitz = r.right
            val best = w.records[r.lang] ?: 0
            shells += r.right
            if (r.right > best) { record = best > 0; if (record) shells += 20; w = w.copy(records = w.records + (r.lang to r.right)) }
        }
        // the year's festive lesson: feathers, and the festive view of the town the first time
        var fest = false
        var festScene = false
        if (r.fest.isNotEmpty()) {
            val key = Festivals.key(r.lang, r.fest, today)
            if (key !in w.fests) {
                fest = true
                shells += Festivals.FEATHERS
                val sk = "${r.lang}/festival"
                if (sk !in w.scenes) { festScene = true; w = w.copy(scenes = w.scenes + sk, scene = w.scene + (r.lang to "festival")) }
                w = w.copy(fests = w.fests + key)
            }
        }
        val before = w.pets.associate { it.id to it.level }
        val (fed, grew) = feed(w.pets, food, learned)
        // levels never end: each new one brings feathers home
        val levels = fed.mapNotNull { p -> p.level.takeIf { it > (before[p.id] ?: it) }?.let { p.id to it } }
        shells += levels.sumOf { Levels.reward(it.second) }
        w = w.copy(pets = fed, shells = w.shells + shells, days = w.days + (today to d.copy(food = d.food + food)))

        // the day's first lesson: the leader brings something back from town
        var find: Find? = null
        var findN = 0
        if (d0.lessons == 0 && w.pets.isNotEmpty()) {
            val roll = rnd.nextInt(100)
            find = when {
                roll < 12 && w.rests < Scenes.REST_MAX -> Find.REST
                roll < 35 && w.coupon == 0 -> Find.COUPON
                else -> Find.FEATHERS
            }
            when (find) {
                Find.REST -> { findN = 1; w = w.copy(rests = w.rests + 1) }
                Find.COUPON -> { findN = 30; w = w.copy(coupon = 30) }
                Find.FEATHERS -> { findN = 10 + rnd.nextInt(21); w = w.copy(shells = w.shells + findN) }
            }
        }
        // a bet left on a past week is lost
        if (w.wager != 0L && w.wager < monday(today)) w = w.copy(wager = 0)
        w = w.copy(eggs = w.eggs.map { it.copy(warmth = it.warmth + 1) })

        // the weekly flame; a rest in store lights last week if it fell short (only for one who has lit flames before)
        val mon = monday(today)
        var rested = false
        if (w.rests > 0 && mon - 7 !in w.flames && w.flames.any { it < mon - 7 }) {
            w = w.copy(flames = w.flames + (mon - 7), rests = w.rests - 1); rested = true
        }
        var flameLit = false
        if (mon !in w.flames) {
            val studied = (0..6).count { (w.days[mon + it]?.lessons ?: 0) > 0 }
            if (studied >= ab.flameTarget) { w = w.copy(flames = w.flames + mon); flameLit = true }
        }
        var wagerWon = false
        if (flameLit && w.wager == mon) { w = w.copy(wager = 0, shells = w.shells + Wager.WIN); wagerWon = true }

        // eggs
        var egg: Pair<String, String>? = null
        if (chapterDone != null) egg = chapterEgg(w, r.lang, rnd)?.let { it to "CHAPTER" }
        if (egg == null && eggsToday(w, today) == 0) {
            val ctx = EggContext(w, r2, today, now, hour, weather, lastDay, wrongThenRight, testPassed, chapterDone != null, course?.lang ?: r.lang)
            egg = Eggs.find(ctx, rnd)
        }
        if (egg != null) w = w.copy(eggs = w.eggs + Egg(w.nextId, egg.first, today, why = egg.second), eggDay = today, nextId = w.nextId + 1)

        return w to Outcome(food, shells, egg?.first, egg?.second?.let { Eggs.why(it) }.orEmpty(), grew, flameLit, rested, levels, find, findN, wagerWon, blitz, record, chapterDone, testPassed, learned, fest, festScene, placed, placedOpened + examOpened, levelExam, sectionExam, sectionOpened)
    }

    /** The team eats: the leader all, each companion half. Returns the pets and the ids that grew a stage. */
    fun feed(pets: List<Pet>, food: Int, learned: Int): Pair<List<Pet>, List<Long>> {
        val grew = mutableListOf<Long>()
        val out = pets.map { p ->
            val share = when (p.team) { 1 -> food; 2, 3 -> food / 2; else -> 0 }
            if (share == 0) p else {
                val np = p.copy(food = p.food + share, words = p.words + learned)
                if (np.stage > p.stage) grew += p.id
                np
            }
        }
        return out to grew
    }

    fun dueCount(w: World, lang: String, now: Long) = w.cards.count { (k, c) -> k.startsWith("$lang|") && c.due() <= now }

    // hatching an egg that came on an earlier day is not today's egg: it used to block the day's egg (the noon one, say)
    /** An egg came today already: one a day, the next one tomorrow. */
    fun eggCameToday(w: World, today: Long) = eggsToday(w, today) > 0

    private fun eggsToday(w: World, today: Long) = if (w.eggDay == today || w.eggs.any { it.got == today }) 1 else 0

    /** A chapter's egg: a pet of that language not met yet, else a wanderer, else none. */
    fun chapterEgg(w: World, lang: String, rnd: Random): String? {
        val have = w.pets.map { it.species }.toSet() + w.eggs.map { it.species }
        return (Catalog.ofLang(lang).filter { it.key !in have }.ifEmpty { Catalog.ofLang("").filter { it.key !in have } }).randomOrNull(rnd)?.key
    }

    // ——— pets ———

    fun start(w: World, course: String, species: String, today: Long, rnd: Random = Random(today)): World {
        val pet = Pet(w.nextId, species, born = today, team = 1, shiny = rnd.nextInt(16) == 0)
        return w.copy(
            settings = w.settings.copy(onboarded = true, course = course), pets = w.pets + pet, nextId = w.nextId + 1,
            courses = if (w.courses.containsKey(course)) w.courses else w.courses + (course to Progress(course, started = today)),
        )
    }

    fun hatch(w: World, eggId: Long, today: Long, rnd: Random = Random(today + eggId)): Pair<World, Pet?> {
        val e = w.eggs.firstOrNull { it.id == eggId && it.ready } ?: return w to null
        val slot = (1..3).firstOrNull { s -> w.pets.none { it.team == s } } ?: 0
        val pet = Pet(w.nextId, e.species, born = today, team = slot, shiny = rnd.nextInt(16) == 0)
        return w.copy(eggs = w.eggs - e, pets = w.pets + pet, nextId = w.nextId + 1) to pet
    }

    /** Puts a pet into a team place (1 leader, 2–3 companions) or home (0); whoever was there swaps with it. */
    fun place(w: World, petId: Long, slot: Int): World {
        val p = w.pets.firstOrNull { it.id == petId } ?: return w
        if (slot == 0 && p.team == 1) return w   // the team always has a leader
        if (slot != 0 && Walks.of(w, petId) != null) return w   // out for a walk: it joins when it is back
        return w.copy(pets = w.pets.map {
            when {
                it.id == petId -> it.copy(team = slot)
                slot != 0 && it.team == slot -> it.copy(team = p.team)
                else -> it
            }
        })
    }

    fun rename(w: World, petId: Long, name: String) = w.copy(pets = w.pets.map { if (it.id == petId) it.copy(name = name.trim().take(24)) else it })

    // ——— shop, outings, quests ———

    /** Buys a background for a language's town and puts it up at once. */
    fun buyScene(w: World, lang: String, v: String): World {
        val sc = Scenes.of(v) ?: return w
        val price = sc.price * (100 - w.coupon) / 100
        if ("$lang/$v" in w.scenes || w.shells < price) return w
        return w.copy(shells = w.shells - price, coupon = 0, scenes = w.scenes + "$lang/$v", scene = w.scene + (lang to v))
    }

    fun chooseScene(w: World, lang: String, v: String) =
        if (v.isEmpty() || "$lang/$v" in w.scenes) w.copy(scene = w.scene + (lang to v)) else w

    /** The leader eats a treat at once. */
    fun treat(w: World, pic: String): World {
        val t = Treats.of(pic) ?: return w
        val leader = w.leader ?: return w
        if (w.shells < t.price) return w
        return w.copy(shells = w.shells - t.price, pets = w.pets.map { if (it.id == leader.id) it.copy(food = it.food + t.food) else it })
    }

    fun bet(w: World, today: Long): World {
        val mon = monday(today)
        if (w.wager == mon || mon in w.flames || w.shells < Wager.STAKE) return w
        return w.copy(wager = mon, shells = w.shells - Wager.STAKE)
    }

    fun claim(w: World, b: Badge): World {
        val got = w.badges[b.key] ?: 0
        val tier = b.tier(w)
        if (tier <= got) return w
        return w.copy(badges = w.badges + (b.key to tier), shells = w.shells + (got until tier).sumOf { Badge.REWARD[it] })
    }

    /** A random postcard of the language not yet in the album. */
    fun buyPostcard(w: World, lang: String, ids: List<String>, rnd: Random): Pair<World, String?> {
        val left = ids.filter { "$lang/$it" !in w.postcards }
        if (left.isEmpty() || w.shells < Postcards.PRICE) return w to null
        val id = left.random(rnd)
        return w.copy(shells = w.shells - Postcards.PRICE, postcards = w.postcards + "$lang/$id") to id
    }

    fun buyRest(w: World) = if (w.rests >= Scenes.REST_MAX || w.shells < Scenes.REST_PRICE) w else w.copy(shells = w.shells - Scenes.REST_PRICE, rests = w.rests + 1)

    /** A tip done outside the app: a few shells and a snack for the team. */
    fun tip(w: World, lang: String, key: String, today: Long): Pair<World, Outcome> {
        val shells = 10
        val (fed, grew) = feed(w.pets, 10, 0)
        return w.copy(tips = w.tips + ("$lang|$key" to today), shells = w.shells + shells, pets = fed,
            counts = w.counts + ("tips" to w.count("tips") + 1)) to Outcome(10, shells, grew = grew)
    }

    fun outing(w: World, key: String, today: Long, rnd: Random = Random(today)): Pair<World, Outcome> {
        val ab = Abilities.of(w)
        val shells = 15 * (if (ab.has(Ability.OUTINGS)) 2 else 1)
        var nw = w.copy(stamps = w.stamps + Stamp(key, today, w.settings.course), shells = w.shells + shells,
            counts = w.counts + ("outings" to w.count("outings") + 1))
        val (fed, grew) = feed(nw.pets, 20, 0)
        nw = nw.copy(pets = fed)
        var egg: String? = null
        if (nw.count("outings") == 1) {
            egg = Catalog.ALL.firstOrNull { it.egg == EggWhen.FIRST_OUTING && nw.pets.none { p -> p.species == it.key } && nw.eggs.none { e -> e.species == it.key } }?.key
            if (egg != null) nw = nw.copy(eggs = nw.eggs + Egg(nw.nextId, egg, today, why = EggWhen.FIRST_OUTING.name), eggDay = today, nextId = nw.nextId + 1)
        }
        return nw to Outcome(20, shells, egg, if (egg != null) tr("Первая вылазка", "First outing") else "", grew)
    }

    /** This week's errands: a fresh three on Monday. */
    fun quests(w: World, today: Long): World {
        val mon = monday(today)
        if (w.quests.week == mon) return w
        val keys = Quest.ALL.shuffled(Random(mon)).take(3).map { it.key }
        return w.copy(quests = Quests(mon, keys, emptySet()))
    }

    fun claim(w: World, key: String, today: Long): World {
        val q = Quest.of(key) ?: return w
        if (key in w.quests.claimed || q.progress(w, today) < q.need) return w
        return w.copy(quests = w.quests.copy(claimed = w.quests.claimed + key), shells = w.shells + QUEST_SHELLS)
    }

    fun monday(day: Long): Long = LocalDate.ofEpochDay(day).with(DayOfWeek.MONDAY).toEpochDay()

    fun dayOf(ms: Long): Long = Instant.ofEpochMilli(ms).atZone(ZoneId.systemDefault()).toLocalDate().toEpochDay()

    /** Days in a row (up to today or yesterday) with at least one lesson. */
    fun streak(w: World, today: Long): Int {
        var d = if ((w.days[today]?.lessons ?: 0) > 0) today else today - 1
        var n = 0
        while ((w.days[d]?.lessons ?: 0) > 0) { n++; d-- }
        return n
    }
}

/** A weekly errand: what to do and how far it has got this week. */
data class Quest(val key: String, val need: Int, val ru: String, val en: String, val of: (Day) -> Int) {
    val title get() = tr(ru, en)
    fun progress(w: World, today: Long): Int {
        val mon = Engine.monday(today)
        return (0..6).sumOf { w.days[mon + it]?.let(of) ?: 0 }.coerceAtMost(need)
    }

    companion object {
        val ALL = listOf(
            Quest("lessons", 15, "Пройди 15 уроков", "Finish 15 lessons") { it.lessons },
            Quest("words", 25, "Выучи 25 новых слов", "Learn 25 new words") { it.newWords },
            Quest("reviews", 60, "Повтори 60 карточек", "Review 60 cards") { it.reviews },
            Quest("spoke", 20, "Скажи вслух 20 фраз", "Say 20 phrases aloud") { it.spoke },
            Quest("heard", 30, "Выполни 30 заданий на слух", "Do 30 listening tasks") { it.heard },
            Quest("perfect", 5, "Пройди 5 уроков без ошибок", "Finish 5 lessons with no mistakes") { it.perfect },
            Quest("minutes", 60, "Позанимайся 60 минут", "Study for 60 minutes") { it.minutes },
            Quest("typed", 25, "Напечатай 25 ответов", "Type 25 answers") { it.typed },
            Quest("right", 200, "Дай 200 верных ответов", "Give 200 right answers") { it.right },
        )
        fun of(key: String) = ALL.firstOrNull { it.key == key }
    }
}

/** The town of each language in another season or hour, bought with feathers; Codex repainted each from the town itself (town_<lang>_<key>). */
data class SceneKind(val key: String, val price: Int, val ru: String, val en: String) {
    val title get() = tr(ru, en)
}

object Scenes {
    val ALL = listOf(
        SceneKind("spring", 150, "Весна", "Spring"),
        SceneKind("autumn", 150, "Осень", "Autumn"),
        SceneKind("rain", 180, "Дождь", "Rain"),
        SceneKind("fog", 180, "Туман", "Fog"),
        SceneKind("dawn", 200, "Рассвет", "Dawn"),
        SceneKind("evening", 220, "Вечер", "Evening"),
        SceneKind("winter", 220, "Зима", "Winter"),
        SceneKind("night", 250, "Ночь", "Night"),
        SceneKind("snowlights", 280, "Зимний вечер", "Winter evening"),
        SceneKind("festival", 320, "Праздник", "Festival"),
    )
    const val REST_PRICE = 100
    const val REST_MAX = 2
    fun of(key: String) = ALL.firstOrNull { it.key == key }
    fun art(lang: String, key: String) = if (of(key) == null) "town_$lang" else "town_${lang}_$key"
}
