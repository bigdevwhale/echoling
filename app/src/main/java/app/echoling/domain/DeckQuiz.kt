package app.echoling.domain

import kotlin.random.Random

/**
 * A quiz over the learner's own cards: choose the meaning, choose the word, match pairs, type the word.
 * Every answer grades the card's memory like any other lesson.
 */
object DeckQuiz {
    /** Fewer cards than this cannot give three wrong choices. */
    const val MIN = 4
    private const val SIZE = 10

    /** A card that can be asked: its place in the deck, the foreign side, the meaning. */
    data class Item(val n: Int, val front: String, val back: String)

    private fun key(s: String) = s.trim().lowercase()

    /** The cards with both sides filled, one per word and per meaning: two cards «bank – банк» would make two right answers. */
    fun usable(items: List<Item>): List<Item> {
        val seenF = HashSet<String>(); val seenB = HashSet<String>()
        return items.filter { it.front.isNotBlank() && it.back.isNotBlank() && seenF.add(key(it.front)) && seenB.add(key(it.back)) }
    }

    /**
     * Up to ten questions for deck [deck]: cards due first, then new ones, then any. [due] and [seen] are card places.
     * Returns null when the deck has fewer than [MIN] usable cards.
     */
    fun make(deck: Long, all: List<Item>, due: Set<Int>, seen: Set<Int>, spaces: Boolean, rnd: Random): List<Task>? {
        val items = usable(all)
        if (items.size < MIN) return null
        val pick = (items.filter { it.n in due }.shuffled(rnd) + items.filter { it.n !in seen }.shuffled(rnd) + items.shuffled(rnd))
            .distinctBy { it.n }.take(SIZE)
        val out = mutableListOf<Task>()
        pick.forEachIndexed { k, it ->
            out += when (k % 3) {
                0 -> choose(deck, it, items, rnd, meaning = true)
                1 -> choose(deck, it, items, rnd, meaning = false)
                else -> Type(it.back, null, listOf(it.front), true, false, spaces, Keys.deck(deck, it.n))
            }
        }
        // the pairs halfway through, over cards of this quiz
        val pairs = pick.shuffled(rnd).take(5)
        if (pairs.size >= 3) out.add(out.size / 2, Pairs(pairs.map { it.front to it.back }, pairs.map { Keys.deck(deck, it.n) }))
        return out
    }

    private fun choose(deck: Long, it: Item, items: List<Item>, rnd: Random, meaning: Boolean): Pick {
        val side: (Item) -> String = if (meaning) Item::back else Item::front
        val wrong = items.filter { o -> o.n != it.n }.shuffled(rnd).take(3).map(side)
        val opts = listOf(side(it)) + wrong
        val order = opts.indices.shuffled(rnd)
        return Pick(
            if (meaning) PickKind.MEANING else PickKind.WORD, if (meaning) it.front else it.back, "", null, "",
            order.map { opts[it] }, order.indexOf(0), !meaning, Keys.deck(deck, it.n),
        )
    }
}
