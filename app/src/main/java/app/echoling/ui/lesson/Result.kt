package app.echoling.ui.lesson

import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import app.echoling.data.Store
import app.echoling.domain.LessonKind
import app.echoling.domain.Catalog
import app.echoling.domain.World
import app.echoling.domain.tr
import app.echoling.ui.Ui
import app.echoling.ui.kit.Btn
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Critter
import app.echoling.ui.kit.Ic
import app.echoling.ui.kit.Icon
import app.echoling.ui.kit.Mood
import app.echoling.ui.kit.Pic
import app.echoling.ui.kit.T
import app.echoling.ui.kit.card
import app.echoling.ui.kit.frameOf

/** After a lesson: the leader cheers, and what the lesson brought is listed. */
@Composable
fun ResultScreen(store: Store, w: World) {
    // while the screens cross-fade this one is still drawn with no outcome: going back again then would also close the page under it
    val o = Ui.outcome ?: run { if (Ui.screen == app.echoling.ui.Screen.Result) Ui.back(); return }
    val leader = w.leader
    androidx.compose.runtime.LaunchedEffect(o) {
        // the fanfare, then the feathers, then whatever grew
        app.echoling.ui.kit.Sfx.play(when {
            o.testPassed == false -> "fail"
            o.testPassed == true || o.chapterDone != null || o.record -> "perfect"
            else -> "lesson_done"
        })
        kotlinx.coroutines.delay(1500)
        if (o.shells > 0) app.echoling.ui.kit.Sfx.play("coin", 0.8f)
        if (o.grew.isNotEmpty()) { kotlinx.coroutines.delay(700); app.echoling.ui.kit.Sfx.play("evolve", 0.8f) }
        if (o.egg != null) { kotlinx.coroutines.delay(700); app.echoling.ui.kit.Sfx.play("unlock", 0.8f) }
    }
    Column(
        Modifier.fillMaxSize().background(C.paper).statusBarsPadding().navigationBarsPadding().verticalScroll(androidx.compose.foundation.rememberScrollState()).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center,
    ) {
        if (leader != null) Critter(leader.species, frameOf(leader.stage, Mood.CHEER), 170.dp)
        Spacer(Modifier.height(12.dp))
        Text(
            when {
                o.placed != null -> tr("Твой уровень – ${o.placed}", "Your level: ${o.placed}")
                o.blitz != null -> tr("Блиц: ${o.blitz}", "Blitz: ${o.blitz}")
                o.levelExam != null && o.testPassed == true -> tr("Уровень ${o.levelExam} сдан!", "Level ${o.levelExam} passed!")
                o.sectionExam != null && o.testPassed == true -> tr("Раздел сдан!", "Section passed!")
                o.testPassed == true -> tr("Экзамен сдан!", "Test passed!")
                o.testPassed == false -> tr("В этот раз не вышло", "Not this time")
                o.chapterDone != null -> tr("Глава пройдена!", "Chapter finished!")
                else -> tr("Урок пройден", "Lesson done")
            }, style = T.big, textAlign = TextAlign.Center,
        )
        if (o.record) Text(tr("Новый рекорд!", "A new record!"), style = T.h3.copy(color = C.gold))
        else if (o.blitz != null) Text(tr("Рекорд: ${w.records[w.settings.course] ?: o.blitz}", "Record: ${w.records[w.settings.course] ?: o.blitz}"), style = T.small)
        if (o.placed != null) Text(
            if (o.placedOpened > 0) tr("Открыто глав: ${o.placedOpened}, их слова – в словаре. Начинай с уровня ${o.placed} – а пройденное всегда можно повторить. Слишком высоко? Нажми на уровень на карте курса – и начни с него.",
                "Chapters opened: ${o.placedOpened}, their words are in your vocabulary. Start from ${o.placed}; the earlier ones are always there to revise. Too high? Tap a level on the course map to start from it.")
            else tr("Начнём с самого начала – так слова лягут крепче.", "Let's start from the very beginning: the words will stick better."),
            style = T.small, textAlign = TextAlign.Center)
        if (o.levelExam != null) Text(
            if (o.testPassed == false) tr("Главы уровня ждут тебя: можно пройти их по порядку или попробовать снова.", "The level's chapters are waiting: take them in turn or try again.")
            else if (o.placedOpened > 0) tr("Открыто глав: ${o.placedOpened}, их слова – в словаре.", "Chapters opened: ${o.placedOpened}, their words are in your vocabulary.")
            else tr("Все главы этого уровня уже были пройдены.", "Every chapter of this level was done already."),
            style = T.small, textAlign = TextAlign.Center)
        else if (o.sectionExam != null) Text(
            if (o.testPassed == false) tr("Уроки раздела ждут тебя: пройди их или попробуй снова.", "The section's lessons are waiting: take them or try again.")
            else if (o.sectionOpened) tr("Уроки раздела засчитаны – можно идти дальше.", "The section's lessons count as done – on you go.")
            else tr("Раздел и так пройден – хорошая проверка.", "The section was done already – a good check."),
            style = T.small, textAlign = TextAlign.Center)
        else if (o.testPassed == false) Text(tr("Глава остаётся открытой: можно пройти её уроки или попробовать снова.", "The chapter stays open: take its lessons or try again."), style = T.small, textAlign = TextAlign.Center)
        Spacer(Modifier.height(18.dp))
        Column(Modifier.fillMaxWidth().card(18.dp).padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Line(Ic.PAW, tr("Команда съела", "The team ate"), "+${o.food}")
            Line(Ic.SHELL, tr("Пёрышки", "Feathers"), "+${o.shells}")
            if (o.learned > 0) Line(Ic.BOOK, tr("Новых слов", "New words"), "+${o.learned}")
            if (o.fest) Line(Ic.STAR, tr("Праздничный урок года", "The year's festive lesson"), "+${app.echoling.domain.Festivals.FEATHERS}")
            if (o.festScene) Line(Ic.STAR, tr("Новый вид города: праздник", "New town view: festival"), "")
            if (o.rested) Line(Ic.FLAME, tr("Отдых огонька сберёг прошлую неделю", "A flame rest kept last week's flame"), "")
            if (o.flameLit) Line(Ic.FLAME, tr("Огонёк недели зажжён", "The week's flame is lit"), "")
            if (o.wagerWon) Line(Ic.STAR, tr("Ставка на неделю сыграла", "The week's bet paid off"), "+${app.echoling.domain.Wager.WIN}")
            o.levels.forEach { (id, lv) ->
                val p = w.pets.firstOrNull { it.id == id } ?: return@forEach
                val name = p.name.ifBlank { Catalog.of(p.species)?.word.orEmpty() }
                Line(Ic.PAW, tr("$name: уровень $lv", "$name: level $lv"), "+${app.echoling.domain.Levels.reward(lv)}")
            }
        }
        // the day's first lesson: the leader brings a find from town
        o.find?.let { f ->
            Row(Modifier.padding(top = 14.dp).fillMaxWidth().card(18.dp).padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Pic(when (f) { app.echoling.domain.Find.FEATHERS -> "ic_feather"; app.echoling.domain.Find.COUPON -> "ic_letter"; app.echoling.domain.Find.REST -> "ic_flame" }, Modifier.size(48.dp))
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(tr("Находка из города", "A find from town"), style = T.h3)
                    Text(when (f) {
                        app.echoling.domain.Find.FEATHERS -> tr("Пёрышки: +${o.findN}", "Feathers: +${o.findN}")
                        app.echoling.domain.Find.COUPON -> tr("Скидка ${o.findN}% на следующий вид города", "${o.findN}% off the next view of the town")
                        app.echoling.domain.Find.REST -> tr("Отдых огонька", "A flame rest")
                    }, style = T.small)
                }
            }
        }
        o.grew.forEach { id ->
            val p = w.pets.firstOrNull { it.id == id } ?: return@forEach
            val s = Catalog.of(p.species)
            Text(tr("${p.name.ifBlank { s?.word.orEmpty() }} подрос!", "${p.name.ifBlank { s?.word.orEmpty() }} has grown!"), style = T.h3.copy(color = C.moss), modifier = Modifier.padding(top = 12.dp))
        }
        o.egg?.let { sp ->
            Row(Modifier.padding(top = 14.dp).fillMaxWidth().card(18.dp).padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                Pic("egg_$sp", Modifier.size(56.dp))
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(tr("Найдено яйцо!", "An egg!"), style = T.h3)
                    Text(o.eggWhy, style = T.small)
                }
            }
        }
        Spacer(Modifier.height(24.dp))
        Btn(tr("Дальше", "Continue"), Modifier.fillMaxWidth()) {
            Ui.outcome = null; Ui.back()
            // back to the section the lesson came from, so its new tick is seen (not after a failed test)
            Ui.lesson?.plan?.let { p -> if (p.section.isNotEmpty()) { if (p.kind != LessonKind.TEST) Ui.justDone = "${p.chapter}|${p.n}"; Ui.section = "${p.chapter}|${p.section}" } }
        }
    }
}

@Composable
private fun Line(ic: Ic, label: String, value: String) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(ic, C.ink, 22.dp)
        Spacer(Modifier.width(12.dp))
        Text(label, style = T.ui, modifier = Modifier.weight(1f))
        Text(value, style = T.h3)
    }
}
