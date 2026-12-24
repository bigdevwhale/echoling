package app.echoling.bridge

import android.annotation.SuppressLint
import android.content.ContentProvider
import android.content.ContentValues
import android.content.Context
import android.content.pm.PackageManager
import android.database.Cursor
import android.net.Uri
import android.os.Bundle
import android.os.ParcelFileDescriptor
import app.echoling.App
import app.echoling.BuildConfig
import app.echoling.data.Store
import app.echoling.domain.Catalog
import app.echoling.domain.Lang
import app.echoling.domain.Pet
import app.echoling.domain.Tongue
import app.echoling.domain.World
import org.json.JSONArray
import org.json.JSONObject
import java.time.LocalDate
import java.time.ZoneId

/**
 * The bridge to Lingvale, the village where the pets of all the -ling apps live together.
 *
 * Lingvale asks through ContentResolver.call() and nobody else gets an answer: the caller must be Lingvale signed
 * with its release key (a debug or demo build also answers a Lingvale built with the same debug key).
 * Protocol v2, the same in every -ling app:
 *  - "hello"    → {v}
 *  - "snapshot" → {json}: the residents, the species, the study days (minutes) and the last week's lessons as events
 *  - "art"      → {bytes}: pet_<species>_<frame>, town_<lang>, bld_<lang>_<place>
 *  - "backup"   (extras {fd}) → {ok, name}; "restore" (extras {fd}) → {ok, error}
 */
class VillageProvider : ContentProvider() {
    override fun onCreate() = true

    override fun call(method: String, arg: String?, extras: Bundle?): Bundle? {
        val ctx = context ?: return null
        if (!trusted(ctx)) throw SecurityException("Only Lingvale may ask")
        return when (method) {
            "hello" -> Bundle().apply { putInt("v", VERSION) }
            "snapshot" -> Bundle().apply { putString("json", snapshot(store(ctx).now(), LocalDate.now().toEpochDay()).toString()) }
            "art" -> art(ctx, arg)
            "backup" -> backup(ctx, extras)
            "restore" -> restore(ctx, extras)
            else -> null
        }
    }

    @Suppress("DEPRECATION")
    private fun fd(extras: Bundle?): ParcelFileDescriptor? = extras?.getParcelable("fd")

    private fun backup(ctx: Context, extras: Bundle?): Bundle {
        val fd = fd(extras) ?: return Bundle().apply { putBoolean("ok", false) }
        val ok = runCatching {
            val text = store(ctx).export()
            ParcelFileDescriptor.AutoCloseOutputStream(fd).use { it.write(text.toByteArray()) }
        }.onFailure { runCatching { fd.close() } }.isSuccess
        return Bundle().apply { putBoolean("ok", ok); putString("name", "echoling.json") }
    }

    private fun restore(ctx: Context, extras: Bundle?): Bundle {
        val fd = fd(extras) ?: return Bundle().apply { putBoolean("ok", false); putString("error", "bad") }
        val ok = try {
            val text = ParcelFileDescriptor.AutoCloseInputStream(fd).use { it.readBytes().toString(Charsets.UTF_8) }
            isOurs(text) && store(ctx).import(text)
        } catch (e: Exception) {
            runCatching { fd.close() }; false
        }
        return Bundle().apply { putBoolean("ok", ok); if (!ok) putString("error", "bad") }
    }

    private fun trusted(ctx: Context): Boolean {
        val pkg = callingPackage ?: return false
        if (pkg != HUB && !pkg.startsWith("$HUB.")) return false
        val pm = ctx.packageManager
        if (HUB_CERTS.any { pm.hasSigningCertificate(pkg, it, PackageManager.CERT_INPUT_SHA256) }) return true
        return BuildConfig.DEBUG && pm.checkSignatures(pkg, ctx.packageName) == PackageManager.SIGNATURE_MATCH
    }

    @SuppressLint("DiscouragedApi")
    private fun art(ctx: Context, name: String?): Bundle? {
        if (name == null || !ART.matches(name)) return null
        val id = ctx.resources.getIdentifier(name, "drawable", ctx.packageName)
        if (id == 0) return null
        return Bundle().apply { putByteArray("bytes", ctx.resources.openRawResource(id).use { it.readBytes() }) }
    }

    private fun store(ctx: Context): Store {
        repeat(100) {
            runCatching { return (ctx.applicationContext as App).store }
            Thread.sleep(30)
        }
        error("not ready")
    }

    override fun query(uri: Uri, projection: Array<out String>?, selection: String?, selectionArgs: Array<out String>?, sortOrder: String?): Cursor? = null
    override fun getType(uri: Uri): String? = null
    override fun insert(uri: Uri, values: ContentValues?): Uri? = null
    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<out String>?) = 0
    override fun update(uri: Uri, values: ContentValues?, selection: String?, selectionArgs: Array<out String>?) = 0

    companion object {
        const val VERSION = 2
        const val HUB = "app.lingvale"
        private val HUB_CERTS = listOf(
            hex("CEF40A1786896D829CFA53115693AC9A53FC0349EAB84BAF64EFA648592D1ABF"),
            hex("6C264B7D86407B8DD761F54A065D5EE47815209358E9A7D448737E0AE1535752"),
        )
        private val ART = Regex("""pet_[a-z]+_[0-5]|town_[a-z]{2}|bld_[a-z]{2}_[a-z]+""")
        private fun hex(s: String) = ByteArray(s.length / 2) { s.substring(it * 2, it * 2 + 2).toInt(16).toByte() }

        fun isOurs(text: String): Boolean {
            val o = runCatching { JSONObject(text) }.getOrNull() ?: return false
            val known = setOf("courses", "cards", "pets", "settings", "nextId")
            return o.length() == 0 || o.keys().asSequence().any { it in known }
        }

        private fun at(day: Long) = LocalDate.ofEpochDay(day).atTime(19, 0).atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()

        /** A colour per language, for its pets' names in the village; the wanderers are grey-blue. */
        private val COLORS = mapOf(
            "ja" to "#C4706A", "es" to "#D19A3A", "de" to "#6F7F5A", "fr" to "#6A7FA8", "it" to "#B4743A",
            "ko" to "#5E8A8E", "zh" to "#B4573A", "pt" to "#3E7AA0", "tr" to "#B5443F", "ru" to "#8A6AA8", "en" to "#7E8A4E",
            "ar" to "#B98A4A", "hi" to "#C2693E", "nl" to "#D0813A", "pl" to "#A8484E", "sv" to "#4E77A6", "el" to "#3F78B0",
            "he" to "#5A82B4", "th" to "#B07A2E", "" to "#7F8FA4",
        )

        /** Everything Lingvale shows: the residents (the team first), every species, minutes per study day, the last week's lessons. */
        fun snapshot(w: World, today: Long): JSONObject {
            val pets = JSONArray()
            for (p in w.pets.sortedWith(compareBy<Pet> { if (it.team == 0) 9 else it.team }.thenByDescending { it.food })) {
                val next = when (p.stage) { 0 -> Pet.YOUNG; 1 -> Pet.GROWN; else -> 0 }
                val from = when (p.stage) { 0 -> 0; 1 -> Pet.YOUNG; else -> Pet.GROWN }
                pets.put(JSONObject()
                    .put("id", p.id).put("species", p.species).put("name", p.name.ifBlank { Catalog.of(p.species)?.word.orEmpty() })
                    .put("stage", p.stage + 1)
                    .put("progress", if (next == 0) 1.0 else (p.food - from).toDouble() / (next - from))
                    .put("slot", p.team - 1).put("shiny", p.shiny)
                    .put("frame", p.stage)
                    .put("found", at(p.born)).put("hatched", at(p.born)))
            }
            val species = JSONArray()
            for (s in Catalog.ALL) species.put(JSONObject().put("id", s.key).put("ru", s.word).put("en", s.word).put("color", COLORS[s.lang] ?: "#7F8FA4")
                .put("aboutRu", s.ru).put("aboutEn", s.en).put("rare", s.lang.isEmpty()))
            val days = JSONArray()
            for ((d, day) in w.days.toSortedMap()) {
                if (d <= today - 400 || day.lessons == 0) continue
                days.put(JSONObject().put("d", d).put("n", day.lessons).put("min", day.minutes).put("good", true))
            }
            val events = JSONArray()
            val lang = Tongue.of(w.settings.course)
            for ((d, day) in w.days) if (d > today - 8 && day.lessons > 0) {
                events.put(JSONObject().put("at", at(d)).put("min", day.minutes)
                    .put("ru", "${lang.ru}: уроков ${day.lessons}, новых слов ${day.newWords}").put("en", "${lang.en}: ${day.lessons} lessons, ${day.newWords} new words"))
            }
            return JSONObject()
                .put("v", VERSION).put("app", "echoling").put("version", BuildConfig.VERSION_NAME)
                .put("ru", Lang.ru).put("scene", w.sceneArt(w.settings.course))
                .put("pets", pets).put("species", species).put("days", days).put("events", events)
        }
    }
}
