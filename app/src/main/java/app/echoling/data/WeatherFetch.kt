package app.echoling.data

import app.echoling.domain.Weather
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

/**
 * Real weather for the eggs that come with it (sun, rain, frost), from Open-Meteo, for a town the learner names.
 * Only the town's coordinates are sent; nothing when no town is set. Kept for half an hour.
 */
object WeatherFetch {
    private var cached: Pair<Long, Weather>? = null

    suspend fun now(lat: Double, lon: Double): Weather? = withContext(Dispatchers.IO) {
        cached?.takeIf { System.currentTimeMillis() - it.first < 30 * 60_000 }?.let { return@withContext it.second }
        runCatching {
            val url = "https://api.open-meteo.com/v1/forecast?latitude=$lat&longitude=$lon&current=temperature_2m,weather_code,is_day&daily=precipitation_sum&forecast_days=1&timezone=auto"
            val j = JSONObject(get(url))
            val cur = j.getJSONObject("current")
            val rain = j.optJSONObject("daily")?.optJSONArray("precipitation_sum")?.optDouble(0, 0.0) ?: 0.0
            Weather(cur.getDouble("temperature_2m"), cur.getInt("weather_code"), rain >= 0.5, cur.optInt("is_day", 1) == 1)
        }.getOrNull()?.also { cached = System.currentTimeMillis() to it }
    }

    /** Towns by name: (label, lat, lon). */
    suspend fun towns(name: String, lang: String): List<Triple<String, Double, Double>> = withContext(Dispatchers.IO) {
        runCatching {
            val q = URLEncoder.encode(name.trim(), "UTF-8")
            val j = JSONObject(get("https://geocoding-api.open-meteo.com/v1/search?name=$q&count=6&language=$lang&format=json"))
            val arr = j.optJSONArray("results") ?: return@runCatching emptyList()
            (0 until arr.length()).map { i ->
                val o = arr.getJSONObject(i)
                val label = listOf(o.optString("name"), o.optString("admin1"), o.optString("country")).filter { it.isNotBlank() }.distinct().joinToString(", ")
                Triple(label, o.getDouble("latitude"), o.getDouble("longitude"))
            }
        }.getOrDefault(emptyList())
    }

    private fun get(url: String): String {
        val c = URL(url).openConnection() as HttpURLConnection
        c.connectTimeout = 8000; c.readTimeout = 8000
        c.setRequestProperty("User-Agent", "Echoling")
        return c.inputStream.bufferedReader().use { it.readText() }.also { c.disconnect() }
    }
}
