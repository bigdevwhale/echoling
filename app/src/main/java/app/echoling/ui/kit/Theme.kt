package app.echoling.ui.kit

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import app.echoling.R

/** A bright, calm game look: warm white, flat colours, light borders. [dark] is read in composition, so a switch repaints all. */
object C {
    var dark by androidx.compose.runtime.mutableStateOf(false)
    val paper get() = if (dark) Color(0xFF1D1B19) else Color(0xFFFAF7F2)
    val paper2 get() = if (dark) Color(0xFF282521) else Color(0xFFF2EDE5)
    val paper3 get() = if (dark) Color(0xFF34302A) else Color(0xFFE9E2D6)
    val edge get() = if (dark) Color(0xFF3D3831) else Color(0xFFE6DED1)
    val ink get() = if (dark) Color(0xFFF2ECE2) else Color(0xFF3A3530)
    val ink2 get() = if (dark) Color(0xFFC2B9AC) else Color(0xFF6E665C)
    val faint get() = if (dark) Color(0xFF8A8276) else Color(0xFFA39A8E)
    val moss get() = if (dark) Color(0xFF4DB3A3) else Color(0xFF34998A)
    val moss2 get() = if (dark) Color(0xFF7CCABD) else Color(0xFF6FBFB2)
    val sage get() = if (dark) Color(0xFF213B37) else Color(0xFFDDF1EC)
    val right get() = if (dark) Color(0xFF6CC27A) else Color(0xFF45A257)
    val rightBg get() = if (dark) Color(0xFF1F3323) else Color(0xFFE3F4E5)
    val wrong get() = if (dark) Color(0xFFF0915A) else Color(0xFFDA6E30)
    val wrongBg get() = if (dark) Color(0xFF3E2A1D) else Color(0xFFFDEBDD)
    val gold get() = if (dark) Color(0xFFEDB64F) else Color(0xFFE5A43A)
    val butter get() = if (dark) Color(0xFFF0CB62) else Color(0xFFF4C84E)
    val rose get() = if (dark) Color(0xFFE79A8E) else Color(0xFFE58A7C)
    val sky get() = if (dark) Color(0xFF76A6CC) else Color(0xFF8CBBE0)
    val dew get() = if (dark) Color(0xFF7FB6D8) else Color(0xFF4C9ED6)
    val white get() = if (dark) Color(0xFFFFFCF6) else Color(0xFFFFFCF6)
    val scrim get() = if (dark) Color(0xAA0C0A08) else Color(0x66302818)
    val bubble get() = if (dark) Color(0xF2282521) else Color(0xF7FFFFFF)
    val card get() = if (dark) Color(0xFF262320) else Color(0xFFFFFFFF)
    /** Borders of cards and the thick edge under them. */
    val frame get() = if (dark) Color(0xFF3D3831) else Color(0xFFE3DACC)
    val hi get() = Color.Transparent
    val shade get() = if (dark) Color(0x99000000) else Color(0x40302818)
}

/** Headings: the sans face in bold, plain and friendly. */
val Display = FontFamily(Font(R.font.sans_bold, FontWeight.Normal))
val Sans = FontFamily(
    Font(R.font.sans_regular, FontWeight.Normal),
    Font(R.font.sans_medium, FontWeight.Medium),
    Font(R.font.sans_bold, FontWeight.Bold),
)

// each paragraph takes its direction from its first letter: Hebrew and Arabic run right to left (#71)
object T {
    val big get() = TextStyle(textDirection = TextDirection.Content, fontFamily = Display, fontSize = 30.sp, lineHeight = 36.sp, color = C.ink)
    val title get() = TextStyle(textDirection = TextDirection.Content, fontFamily = Display, fontSize = 24.sp, lineHeight = 29.sp, color = C.ink)
    val h3 get() = TextStyle(textDirection = TextDirection.Content, fontFamily = Display, fontSize = 19.sp, lineHeight = 24.sp, color = C.ink)
    val name get() = TextStyle(textDirection = TextDirection.Content, fontFamily = Display, fontSize = 15.sp, lineHeight = 18.sp, color = C.ink)
    val body get() = TextStyle(textDirection = TextDirection.Content, fontFamily = Sans, fontSize = 16.5.sp, lineHeight = 24.sp, color = C.ink)
    val italic get() = TextStyle(textDirection = TextDirection.Content, fontFamily = Sans, fontSize = 15.sp, lineHeight = 22.sp, color = C.ink2)
    val ui get() = TextStyle(textDirection = TextDirection.Content, fontFamily = Sans, fontSize = 15.5.sp, lineHeight = 20.sp, color = C.ink)
    val uiM get() = TextStyle(textDirection = TextDirection.Content, fontFamily = Sans, fontWeight = FontWeight.Medium, fontSize = 15.5.sp, lineHeight = 20.sp, color = C.ink)
    val small get() = TextStyle(textDirection = TextDirection.Content, fontFamily = Sans, fontSize = 13.5.sp, lineHeight = 18.sp, color = C.ink2)
    val tiny get() = TextStyle(textDirection = TextDirection.Content, fontFamily = Sans, fontSize = 12.sp, lineHeight = 15.sp, color = C.ink2)
    val btn get() = TextStyle(textDirection = TextDirection.Content, fontFamily = Sans, fontWeight = FontWeight.Bold, fontSize = 16.sp, letterSpacing = 0.3.sp)
}

@Composable
fun EchoTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (C.dark) darkColorScheme(
            primary = C.moss, onPrimary = C.white, background = C.paper, surface = C.paper, onSurface = C.ink, onBackground = C.ink,
            surfaceContainerHigh = C.paper2, surfaceContainerHighest = C.paper2, secondaryContainer = C.sage, onSecondaryContainer = C.ink,
            primaryContainer = C.sage, onPrimaryContainer = C.ink,
        ) else lightColorScheme(
            primary = C.moss, onPrimary = C.white, background = C.paper, surface = C.paper, onSurface = C.ink, onBackground = C.ink,
            surfaceContainerHigh = C.paper2, surfaceContainerHighest = C.paper2, secondaryContainer = C.sage, onSecondaryContainer = C.ink,
            primaryContainer = C.sage, onPrimaryContainer = C.ink,
        ),
        content = content,
    )
}
