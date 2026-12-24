package app.echoling.data

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.net.Uri
import android.provider.OpenableColumns
import app.echoling.domain.DeckMeta
import io.airlift.compress.zstd.ZstdInputStream
import kotlinx.serialization.Serializable
import org.json.JSONObject
import java.io.File
import java.util.zip.ZipInputStream

/** A note of the learner's own deck: front (the foreign side), back (the meaning), an example and a picture file. */
@Serializable
data class Note(val front: String, val back: String, val example: String = "", val picture: String = "")

@Serializable
data class Deck(val id: Long, val name: String, val lang: String, val notes: List<Note>)

/** Own decks: imported from Anki or a table, or «My words» gathered with «Share». Each is a JSON file in filesDir/decks. */
object Decks {
    const val MINE = 1L
    /** Not a deck: the page that makes a new one. */
    const val NEW = -1L

    private fun dir(ctx: Context) = File(ctx.filesDir, "decks").apply { mkdirs() }
    fun media(ctx: Context, id: Long) = File(dir(ctx), "$id").apply { mkdirs() }

    fun load(ctx: Context, id: Long): Deck? = runCatching {
        Store.JSON.decodeFromString(Deck.serializer(), File(dir(ctx), "$id.json").readText())
    }.getOrNull()

    fun save(ctx: Context, d: Deck) {
        File(dir(ctx), "${d.id}.json").writeText(Store.JSON.encodeToString(Deck.serializer(), d))
    }

    fun delete(ctx: Context, id: Long) {
        File(dir(ctx), "$id.json").delete()
        File(dir(ctx), "$id").deleteRecursively()
    }

    /** Where [front] already is in «My words», or -1: the same word, case and spaces aside (#70). */
    fun findMine(ctx: Context, front: String): Int {
        val key = front.trim().lowercase()
        if (key.isEmpty()) return -1
        return load(ctx, MINE)?.notes?.indexOfFirst { it.front.trim().lowercase() == key } ?: -1
    }

    /** Adds a word to «My words» (made on first use) and returns the deck's new size. */
    fun addMine(ctx: Context, store: Store, front: String, back: String, example: String): Int {
        val lang = store.now().settings.course
        val d = load(ctx, MINE) ?: Deck(MINE, "", lang, emptyList())
        val nd = d.copy(notes = d.notes + Note(front.trim(), back.trim(), example.trim()))
        save(ctx, nd)
        store.addDeck(DeckMeta(MINE, "", lang, nd.notes.size, store.today(), "mine"))
        return nd.notes.size
    }

    // ——— decks made by hand ———

    /** A new empty deck named [name] (a topic: a book, a trip) for the course being learnt. */
    fun create(ctx: Context, store: Store, name: String): Long {
        val id = store.newId()
        val lang = store.now().settings.course
        save(ctx, Deck(id, name.trim(), lang, emptyList()))
        store.addDeck(DeckMeta(id, name.trim(), lang, 0, store.today(), "own"))
        return id
    }

    /** Puts [note] at [index] (or at the end when -1). */
    fun put(ctx: Context, store: Store, id: Long, index: Int, note: Note) {
        val d = load(ctx, id) ?: return
        val notes = d.notes.toMutableList()
        if (index in notes.indices) notes[index] = note.copy(picture = notes[index].picture) else notes += note
        keepMeta(ctx, store, d.copy(notes = notes))
    }

    /** Takes a card out; the memory of the cards after it moves up with them. */
    fun remove(ctx: Context, store: Store, id: Long, index: Int) {
        val d = load(ctx, id) ?: return
        if (index !in d.notes.indices) return
        keepMeta(ctx, store, d.copy(notes = d.notes.filterIndexed { i, _ -> i != index }))
        store.shiftDeck(id, index)
    }

    fun rename(ctx: Context, store: Store, id: Long, name: String) {
        val d = load(ctx, id) ?: return
        keepMeta(ctx, store, d.copy(name = name.trim()))
    }

    fun drop(ctx: Context, store: Store, id: Long) {
        delete(ctx, id)
        store.removeDeck(id)
    }

    private fun keepMeta(ctx: Context, store: Store, d: Deck) {
        save(ctx, d)
        val old = store.now().decks.firstOrNull { it.id == d.id }
        store.addDeck((old ?: DeckMeta(d.id, d.name, d.lang, 0, store.today(), "own")).copy(name = d.name, size = d.notes.size))
    }

    // ——— Anki and tables ———

    /** A package read and waiting to be mapped (which field is the front, which the back). */
    class Raw(val name: String, val fieldNames: List<String>, val rows: List<List<String>>, val pictures: List<String?>, val dir: File) {
        val filled: List<Float> = fieldNames.indices.map { i -> rows.count { it.getOrNull(i).orEmpty().isNotBlank() } / rows.size.coerceAtLeast(1).toFloat() }
        fun sample(i: Int): String = rows.firstNotNullOfOrNull { r -> r.getOrNull(i)?.takeIf { it.isNotBlank() } }.orEmpty()
    }

    data class Mapping(val front: Int, val back: Int, val example: Int = -1)

    fun read(ctx: Context, uri: Uri): Raw {
        val name = displayName(ctx, uri)
        val lower = name.lowercase()
        val head = ctx.contentResolver.openInputStream(uri)?.use { s -> ByteArray(4).also { s.read(it) } } ?: error("Can't read that")
        val zip = head[0] == 'P'.code.toByte() && head[1] == 'K'.code.toByte()
        return if (zip || lower.endsWith(".apkg") || lower.endsWith(".colpkg")) anki(ctx, uri, name.substringBeforeLast('.')) else table(ctx, uri, name.substringBeforeLast('.'))
    }

    /** CSV / TSV: the separator is whichever of tab, semicolon or comma splits the first lines most evenly. */
    private fun table(ctx: Context, uri: Uri, name: String): Raw {
        val text = ctx.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() } ?: error("Can't read that")
        val lines = text.lines().filter { it.isNotBlank() && !it.startsWith("#") }
        val sep = listOf('\t', ';', ',').maxBy { c -> lines.take(20).count { it.contains(c) } }
        val rows = lines.map { l -> split(l, sep).map { it.trim().trim('"') } }
        val cols = rows.maxOfOrNull { it.size } ?: 0
        val dir = File(ctx.cacheDir, "import").apply { deleteRecursively(); mkdirs() }
        return Raw(name, (1..cols).map { "#$it" }, rows, rows.map { null }, dir)
    }

    private fun split(line: String, sep: Char): List<String> {
        val out = mutableListOf<String>()
        val sb = StringBuilder()
        var quoted = false
        for (ch in line) {
            when {
                ch == '"' -> quoted = !quoted
                ch == sep && !quoted -> { out += sb.toString(); sb.clear() }
                else -> sb.append(ch)
            }
        }
        out += sb.toString()
        return out
    }

    private fun anki(ctx: Context, uri: Uri, name: String): Raw {
        val dir = File(ctx.cacheDir, "import").apply { deleteRecursively(); mkdirs() }
        try {
            ctx.contentResolver.openInputStream(uri)?.use { input ->
                ZipInputStream(input).use { zip ->
                    while (true) {
                        val e = zip.nextEntry ?: break
                        val n = File(e.name).name
                        if (e.isDirectory || n.isEmpty()) continue
                        if (n.startsWith("collection") || n == "media") { File(dir, n).outputStream().use { zip.copyTo(it) }; continue }
                        val head = ByteArray(12)
                        var got = 0
                        while (got < 12) { val r = zip.read(head, got, 12 - got); if (r <= 0) break; got += r }
                        if (isPicture(head, got)) File(dir, n).outputStream().use { it.write(head, 0, got); zip.copyTo(it) }
                    }
                }
            } ?: error("Can't read that")
            val db = File(dir, "collection.anki21b").takeIf { it.exists() }?.let { packed ->
                File(dir, "collection.unpacked").also { out -> ZstdInputStream(packed.inputStream()).use { z -> out.outputStream().use { z.copyTo(it) } } }
            } ?: File(dir, "collection.anki21").takeIf { it.exists() } ?: File(dir, "collection.anki2").takeIf { it.exists() }
                ?: throw IllegalArgumentException("Not an Anki package")
            val media = runCatching { JSONObject(File(dir, "media").readText()) }.getOrNull()
            val byName = media?.let { m -> m.keys().asSequence().associateBy { m.getString(it) } }.orEmpty()
            val rows = mutableListOf<List<String>>()
            val pics = mutableListOf<String?>()
            var names = emptyList<String>()
            SQLiteDatabase.openDatabase(db.path, null, SQLiteDatabase.OPEN_READONLY).use { sql ->
                var topModel = 0L
                runCatching { sql.rawQuery("SELECT mid, count(*) c FROM notes GROUP BY mid ORDER BY c DESC LIMIT 1", null).use { c -> if (c.moveToFirst()) topModel = c.getLong(0) } }
                names = fieldNames(sql, topModel)
                sql.rawQuery("SELECT flds FROM notes ORDER BY id", null).use { c ->
                    while (c.moveToNext()) {
                        val fields = c.getString(0).split('\u001f')
                        val src = fields.firstNotNullOfOrNull { f -> Regex("<img[^>]+src=\"([^\"]+)\"").find(f)?.groupValues?.get(1) }
                        pics += src?.let { byName[it] }?.takeIf { File(dir, it).exists() }
                        rows += fields.map { plain(cloze(it)) }
                    }
                }
            }
            val count = maxOf(names.size, rows.maxOfOrNull { it.size } ?: 0)
            return Raw(name, (0 until count).map { i -> names.getOrNull(i)?.takeIf { it.isNotBlank() } ?: "#${i + 1}" }, rows, pics, dir)
        } catch (e: Throwable) {
            dir.deleteRecursively()
            throw e
        }
    }

    private fun fieldNames(sql: SQLiteDatabase, model: Long): List<String> {
        runCatching {
            sql.rawQuery("SELECT name FROM fields WHERE ntid = ? ORDER BY ord", arrayOf(model.toString())).use { c ->
                val out = mutableListOf<String>()
                while (c.moveToNext()) out += c.getString(0)
                if (out.isNotEmpty()) return out
            }
        }
        return runCatching {
            sql.rawQuery("SELECT models FROM col", null).use { c ->
                if (!c.moveToFirst()) return emptyList()
                val models = JSONObject(c.getString(0))
                val m = models.optJSONObject(model.toString()) ?: models.optJSONObject(models.keys().next())
                val flds = m!!.getJSONArray("flds")
                (0 until flds.length()).map { flds.getJSONObject(it).optString("name") }
            }
        }.getOrDefault(emptyList())
    }

    /** The first two well-filled fields are the front and the back; a third is the example. */
    fun guess(r: Raw): Mapping {
        val good = r.filled.indices.filter { r.filled[it] >= 0.5f }.ifEmpty { r.filled.indices.filter { r.filled[it] > 0f } }
        val front = good.firstOrNull() ?: 0
        val back = good.firstOrNull { it != front } ?: (if (r.fieldNames.size > 1) 1 else 0)
        return Mapping(front, back, good.firstOrNull { it != front && it != back } ?: -1)
    }

    /** Saves a mapped package as a deck for [lang]. Returns its meta. */
    fun keep(ctx: Context, r: Raw, m: Mapping, id: Long, lang: String, today: Long): DeckMeta {
        try {
            val mediaDir = media(ctx, id)
            val notes = r.rows.mapIndexedNotNull { i, row ->
                fun f(k: Int) = if (k < 0) "" else row.getOrNull(k).orEmpty()
                val front = f(m.front)
                if (front.isBlank()) return@mapIndexedNotNull null
                val pic = r.pictures.getOrNull(i)?.let { File(r.dir, it) }?.takeIf { it.exists() }?.let { src ->
                    val dst = File(mediaDir, src.name); src.copyTo(dst, overwrite = true); dst.name
                }.orEmpty()
                Note(front, if (m.back == m.front) "" else f(m.back), if (m.example == m.front || m.example == m.back) "" else f(m.example), pic)
            }
            save(ctx, Deck(id, r.name, lang, notes))
            return DeckMeta(id, r.name, lang, notes.size, today, "Anki")
        } finally {
            r.dir.deleteRecursively()
        }
    }

    /** "{{c1::Paris::capital}} is…" → "[Paris] is…". */
    fun cloze(s: String): String = s.replace(Regex("\\{\\{c\\d+::(.*?)(::[^}]*)?\\}\\}")) { "[" + it.groupValues[1] + "]" }

    fun plain(html: String): String = html
        .replace(Regex("(?i)<br\\s*/?>|</div>|</p>"), "\n")
        .replace(Regex("\\[sound:[^]]*]"), "")
        .replace(Regex("<[^>]+>"), "")
        .replace("&nbsp;", " ").replace("&amp;", "&").replace("&lt;", "<").replace("&gt;", ">").replace("&quot;", "\"").replace("&#39;", "'")
        .lines().map { it.trim() }.filter { it.isNotEmpty() }.joinToString("\n")

    private fun isPicture(b: ByteArray, n: Int): Boolean = n >= 4 && (
        (b[0] == 0xFF.toByte() && b[1] == 0xD8.toByte()) ||
            (b[0] == 0x89.toByte() && b[1] == 'P'.code.toByte() && b[2] == 'N'.code.toByte()) ||
            (b[0] == 'G'.code.toByte() && b[1] == 'I'.code.toByte() && b[2] == 'F'.code.toByte()) ||
            (n >= 12 && b[0] == 'R'.code.toByte() && b[8] == 'W'.code.toByte() && b[9] == 'E'.code.toByte() && b[10] == 'B'.code.toByte())
        )

    private fun displayName(ctx: Context, uri: Uri): String = runCatching {
        ctx.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)?.use { c -> if (c.moveToFirst()) c.getString(0) else null }
    }.getOrNull().orEmpty().ifBlank { uri.lastPathSegment.orEmpty() }.substringAfterLast('/').replace('_', ' ').trim().ifBlank { "Anki" }

    /** Exports a deck as a plain tab-separated table (Anki imports it: front, back, example). */
    fun exportTsv(d: Deck): String = d.notes.joinToString("\n") { n -> listOf(n.front, n.back, n.example).joinToString("\t") { it.replace('\t', ' ').replace('\n', ' ') } }
}
