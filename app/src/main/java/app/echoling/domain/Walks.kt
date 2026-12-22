package app.echoling.domain

import kotlinx.serialization.Serializable
import kotlin.random.Random

/** A pet out in the town of [lang] since [from] (epoch ms), back at [until]. */
@Serializable
data class Walk(val pet: Long, val lang: String, val from: Long, val until: Long)

/** A find a pet brought home: "<lang>/<id>" of a [WalkFind], the pet, the day. */
@Serializable
data class Found(val key: String, val pet: Long, val day: Long)

/** What a walk can bring (assets/walks/<lang>.json): an idiom with an example, a recipe, or town gossip – true, told as overheard. */
@Serializable
data class WalkFind(
    val id: String, val kind: String, val s: String, val r: String = "",
    val t: Map<String, String> = emptyMap(), val note: Map<String, String> = emptyMap(), val ex: Example? = null,
    /** An idiom's sense, short, for a card's back; [t] is word for word («быть съеденным хлебом» for «ser pan comido»). */
    val m: Map<String, String> = emptyMap(),
) {
    fun mean(base: String) = t[base] ?: t.values.firstOrNull().orEmpty()
    /** What the find means: the sense when there is one, else the translation. */
    fun sense(base: String) = m[base] ?: m.values.firstOrNull() ?: mean(base)
    fun about(base: String) = note[base] ?: note.values.firstOrNull().orEmpty()
}

/** Pets at home go for walks in the town of the language (#16): once a day each, a few hours, home with a find. */
object Walks {
    const val HOURS = 3
    const val SHELLS = 8
    val KINDS = listOf("idiom", "recipe", "rumor")

    fun kindTitle(kind: String) = when (kind) {
        "idiom" -> tr("Крылатые выражения", "Sayings")
        "recipe" -> tr("Рецепты", "Recipes")
        else -> tr("Слухи", "Gossip")
    }

    private val cache = mutableMapOf<String, List<WalkFind>>()
    fun of(ctx: android.content.Context, lang: String): List<WalkFind> = cache.getOrPut(lang) {
        runCatching { Course.JSON.decodeFromString<List<WalkFind>>(ctx.assets.open("walks/$lang.json").bufferedReader().readText()) }.getOrDefault(emptyList())
    }

    fun of(w: World, petId: Long) = w.walks.firstOrNull { it.pet == petId }
    fun walkedToday(w: World, petId: Long, today: Long) = w.finds.any { it.pet == petId && it.day == today }
    /** Only a pet resting at home, not out already, not out earlier today. */
    fun canGo(w: World, p: Pet, today: Long) = p.team == 0 && of(w, p.id) == null && !walkedToday(w, p.id, today)

    /** Finds of a town not brought home yet, less those the pets out there now will bring; 0: only feathers are left in it (#58). */
    fun left(w: World, lang: String, finds: List<WalkFind>): Int {
        val have = w.finds.map { it.key }.toSet()
        return (finds.count { "$lang/${it.id}" !in have } - w.walks.count { it.lang == lang }).coerceAtLeast(0)
    }

    /** Where else a pet can go when the town of the course is searched through: the learner's other languages first, then the rest; never the base language. */
    fun towns(w: World, finds: (String) -> List<WalkFind>): List<Tongue> = Tongue.entries
        .filter { it.code != w.settings.course && it.code != base() }
        .sortedBy { if (it.code in w.courses) 0 else 1 }
        .filter { left(w, it.code, finds(it.code)) > 0 }

    fun go(w: World, petId: Long, lang: String, now: Long, today: Long): World {
        val p = w.pets.firstOrNull { it.id == petId } ?: return w
        if (!canGo(w, p, today)) return w
        return w.copy(walks = w.walks + Walk(petId, lang, now, now + HOURS * 3600_000L))
    }

    /**
     * The pet is home: a find not brought before, of the kind met least so far, and a few feathers.
     * When every find of the language is in, the feathers alone. Returns the find's id.
     */
    fun back(w: World, petId: Long, finds: List<WalkFind>, now: Long, today: Long, rnd: Random): Pair<World, WalkFind?> {
        val walk = of(w, petId) ?: return w to null
        if (now < walk.until) return w to null
        val have = w.finds.map { it.key }.toSet()
        val left = finds.filter { "${walk.lang}/${it.id}" !in have }
        val kind = left.groupBy { it.kind }.keys.minByOrNull { k -> w.finds.count { f -> finds.any { "${walk.lang}/${it.id}" == f.key && it.kind == k } } }
        val find = left.filter { it.kind == kind }.randomOrNull(rnd)
        val found = Found(if (find != null) "${walk.lang}/${find.id}" else "", petId, today)
        return w.copy(walks = w.walks - walk, finds = w.finds + found, shells = w.shells + SHELLS) to find
    }
}
