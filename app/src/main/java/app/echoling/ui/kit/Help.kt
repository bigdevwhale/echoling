package app.echoling.ui.kit

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.foundation.clickable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import app.echoling.domain.tr

/** The first look at each screen: one short word from the leader, once. Settings can bring them all back. */
object Coach {
    private const val PREFS = "coach"
    /** Bumped to repaint the hints after a reset. */
    var epoch by mutableStateOf(0)

    fun seen(ctx: android.content.Context, key: String) = ctx.getSharedPreferences(PREFS, 0).getBoolean(key, false)
    fun close(ctx: android.content.Context, key: String) = ctx.getSharedPreferences(PREFS, 0).edit().putBoolean(key, true).apply()
    fun reset(ctx: android.content.Context) { ctx.getSharedPreferences(PREFS, 0).edit().clear().apply(); epoch++ }

    val HOME get() = tr("Это твоя терраса в городе языка, питомцы ждут тут. «Продолжить» ведёт к следующему уроку, а в «Лавке» за пёрышки есть новые виды города.",
        "This is your terrace in the language's town, where the pets wait. «Continue» takes you to the next lesson, and the shop has new views of the town for feathers.")
    val COURSE get() = tr("Курс – прогулка по городу, каждая остановка – глава. Нажми на главу, чтобы увидеть уроки. Знакомую главу можно сразу сдать проверкой.",
        "The course is a walk through the town; each stop is a chapter. Tap one to see its lessons. A chapter you already know can be passed with a test at once.")
    val PRACTICE get() = tr("Здесь всё, что пора освежить: повторение, ошибки, слух и речь. Огонёк недели загорается за пять дней занятий из семи.",
        "Here is all that wants refreshing: review, mistakes, listening and speaking. The week's flame lights after five days of study out of seven.")
    val PETS get() = tr("Каждый питомец – это слово, которое трудно перевести на другие языки. Питомцы едят выученное и растут. Во вкладке «Мой путь» – твоя статистика, и любой её кусочек можно отправить друзьям открыткой.",
        "Each pet is an untranslatable word; pets eat what you learn and grow. «Journey» holds your progress, and any part of it can go to friends as a card.")
    val LESSON get() = tr("Нажми на ответ – он проверится сразу. Ошибаться не страшно: слово вернётся в конце урока.",
        "Tap an answer and it is checked at once. Mistakes are fine: the word comes back at the end of the lesson.")
}

/** A small card at the bottom of a screen: the leader and one or two lines, closed with «Понятно» and never shown again. */
@Composable
fun BoxScope.CoachMark(key: String, text: String, species: String?, stage: Int = 2, bottom: androidx.compose.ui.unit.Dp = 0.dp) {
    if (Still.on) return
    val ctx = LocalContext.current
    var open by remember(key, Coach.epoch) { mutableStateOf(!Coach.seen(ctx, key)) }
    AnimatedVisibility(open, Modifier.align(Alignment.BottomCenter).padding(bottom = bottom), enter = fadeIn() + slideInVertically { it / 2 }, exit = fadeOut() + slideOutVertically { it / 2 }) {
        // the leader stands on the card's bottom edge; the text beside it, «Got it» small under the last line
        Row(
            Modifier.fillMaxWidth().padding(horizontal = 12.dp, vertical = 8.dp).card(18.dp).padding(start = 4.dp, end = 6.dp, top = 10.dp),
            verticalAlignment = Alignment.Bottom,
        ) {
            if (species != null) Critter(species, frameOf(stage, Mood.IDLE), 58.dp, breathe = false) else Spacer(Modifier.width(8.dp))
            Spacer(Modifier.width(4.dp))
            Column(Modifier.weight(1f)) {
                Text(text, style = T.small.copy(color = C.ink), modifier = Modifier.padding(end = 6.dp))
                Text(
                    tr("Понятно", "Got it"), style = T.uiM.copy(color = C.moss, fontWeight = androidx.compose.ui.text.font.FontWeight.Bold),
                    modifier = Modifier.align(Alignment.End).clip(androidx.compose.foundation.shape.RoundedCornerShape(10.dp))
                        .clickable { Coach.close(ctx, key); open = false }.padding(horizontal = 10.dp, vertical = 8.dp),
                )
            }
        }
    }
}
