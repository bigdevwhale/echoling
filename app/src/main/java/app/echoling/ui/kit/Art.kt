package app.echoling.ui.kit

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.ColorMatrix
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/** Screens are drawn still (no breathing) for renders and screenshots. */
object Still { @Volatile var on = false }

/** Pictures from res/drawable-nodpi by name, decoded once. */
object Art {
    private val cache = HashMap<String, ImageBitmap?>()
    private val raw = HashMap<String, Bitmap?>()
    private val tops = HashMap<String, Pair<Float, Float>>()

    @SuppressLint("DiscouragedApi")
    fun id(ctx: Context, name: String) = ctx.resources.getIdentifier(name, "drawable", ctx.packageName)

    @Synchronized fun bitmap(ctx: Context, name: String): Bitmap? = raw.getOrPut(name) {
        val id = id(ctx, name)
        if (id == 0) null else BitmapFactory.decodeResource(ctx.resources, id, BitmapFactory.Options().apply { inScaled = false })
    }

    @Synchronized fun get(ctx: Context, name: String): ImageBitmap? = cache.getOrPut(name) { bitmap(ctx, name)?.asImageBitmap() }

    // small copies for strips and cards, at half size; kept apart from the lock above so a background decode never blocks a frame
    private val thumbs = java.util.concurrent.ConcurrentHashMap<String, ImageBitmap>()

    fun thumbNow(name: String): ImageBitmap? = thumbs[name]

    fun thumb(ctx: Context, name: String): ImageBitmap? = thumbs[name] ?: run {
        val id = id(ctx, name)
        if (id == 0) null
        else BitmapFactory.decodeResource(ctx.resources, id, BitmapFactory.Options().apply { inScaled = false; inSampleSize = 2 })
            ?.asImageBitmap()?.also { thumbs[name] = it }
    }

    /**
     * Where a hat sits: the top of the head, found from the picture itself – the centre of the highest opaque row,
     * as fractions of the picture (x, y). Pictures are fitted into a square, so the caller maps them.
     */
    @Synchronized fun top(ctx: Context, name: String): Pair<Float, Float> = tops.getOrPut(name) {
        val b = bitmap(ctx, name) ?: return@getOrPut 0.5f to 0.1f
        val w = b.width; val h = b.height
        val row = IntArray(w)
        for (y in 0 until h) {
            b.getPixels(row, 0, w, 0, y, w, 1)
            val xs = row.indices.filter { (row[it] ushr 24) > 120 }
            if (xs.size >= w / 20) return@getOrPut ((xs.first() + xs.last()) / 2f / w) to (y.toFloat() / h)
        }
        0.5f to 0.1f
    }

    fun pet(species: String, pose: Int) = "pet_${species}_$pose"
}

@Composable
fun Pic(name: String, modifier: Modifier = Modifier, scale: ContentScale = ContentScale.Fit, alpha: Float = 1f, filter: ColorFilter? = null, align: Alignment = Alignment.Center) {
    val ctx = LocalContext.current
    val img = remember(name) { Art.get(ctx, name) } ?: return
    Image(img, null, modifier, contentScale = scale, alpha = alpha, colorFilter = filter, alignment = align)
}

val Shadow = ColorFilter.tint(Color(0xFF5B5243), BlendMode.SrcIn)

/** Old paper: faded and warm. */
val Pressed: ColorFilter = run {
    val m = ColorMatrix().apply { setToSaturation(0.45f) }
    val v = m.values.copyOf()
    v[0] *= 1.05f; v[6] *= 0.98f; v[12] *= 0.82f
    v[4] += 12f; v[9] += 6f
    ColorFilter.colorMatrix(ColorMatrix(v))
}

/**
 * A resident from its sheet, with its hat on; it breathes slowly unless the screen is still.
 * The picture is fitted into a [size] square, standing on the bottom edge.
 */
@Composable
fun Critter(
    species: String, pose: Int, size: Dp, modifier: Modifier = Modifier, hat: String = "",
    silhouette: Boolean = false, alpha: Float = 1f, breathe: Boolean = true, flip: Boolean = false,
) {
    val k = if (breathe && !Still.on) {
        val t = rememberInfiniteTransition(label = "breath")
        val v by t.animateFloat(1f, if (pose == 5) 1.035f else 1.02f, infiniteRepeatable(tween(if (pose == 5) 2800 else 1900, easing = FastOutSlowInEasing), RepeatMode.Reverse), label = "k")
        v
    } else 1f
    val ctx = LocalContext.current
    val name = Art.pet(species, pose)
    val bmp = remember(name) { Art.bitmap(ctx, name) }
    Box(modifier.size(size), contentAlignment = Alignment.BottomCenter) {
        Pic(
            name,
            Modifier.size(size).alpha(alpha).graphicsLayer { scaleY = k; scaleX = if (flip) -1f else 1f; transformOrigin = TransformOrigin(0.5f, 1f) },
            filter = if (silhouette) Shadow else null, align = Alignment.BottomCenter,
        )
        if (hat.isNotEmpty() && !silhouette && bmp != null) {
            // where the picture lands in the square (fit, bottom-centred), then the top of its head
            val (fx, fy) = remember(name) { Art.top(ctx, name) }
            val r = bmp.width.toFloat() / bmp.height
            val pw = if (r >= 1f) size else size * r
            val ph = if (r >= 1f) size / r else size
            val hx = (size - pw) / 2 + pw * (if (flip) 1 - fx else fx)
            val hy = size - ph + ph * fy
            val hs = size * 0.36f
            Pic(hat, Modifier.align(Alignment.TopStart).offset(hx - hs / 2, hy - hs * 0.72f - (size * (k - 1f))).size(hs))
        }
    }
}

/** Which frame of a pet's sheet to show: babies and the young have one each; the grown sit, show off, cheer or sleep. */
/** SAD: teary, pleading (pose 6, drawn on its own) – the quit dialog. */
enum class Mood { IDLE, SIG, CHEER, SLEEP, SAD }

fun frameOf(stage: Int, mood: Mood): Int = when (stage) {
    0 -> 0
    1 -> 1
    else -> when (mood) { Mood.IDLE -> 2; Mood.SIG -> 3; Mood.CHEER -> 4; Mood.SLEEP -> 5; Mood.SAD -> 6 }
}
