package app.echoling.ui.pets

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import app.echoling.data.Courses
import app.echoling.data.Store
import app.echoling.domain.Ability
import app.echoling.domain.Catalog
import app.echoling.domain.Egg
import app.echoling.domain.Eggs
import app.echoling.domain.Pet
import app.echoling.domain.Studied
import app.echoling.domain.Talk
import app.echoling.domain.Tongue
import app.echoling.domain.World
import app.echoling.domain.Walks
import app.echoling.domain.tr
import app.echoling.ui.Ui
import app.echoling.ui.kit.Bar
import app.echoling.ui.kit.Btn
import app.echoling.ui.kit.C
import app.echoling.ui.kit.Chip
import app.echoling.ui.kit.Critter
import app.echoling.ui.kit.Field
import app.echoling.ui.kit.Ghost
import app.echoling.ui.kit.Mood
import app.echoling.ui.kit.Pic
import app.echoling.ui.kit.Section
import app.echoling.ui.kit.Sheet
import app.echoling.ui.kit.T
import app.echoling.ui.kit.card
import app.echoling.ui.kit.tinted
import app.echoling.ui.kit.Icon
import app.echoling.ui.kit.Ic
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import app.echoling.ui.kit.frameOf
import app.echoling.ui.shore.petName

/** What each ability does, in a line. */
fun abilityText(a: Ability): String = when (a) {
    Ability.MORNING -> tr("Утром еды больше: слова до 11 часов запоминаются крепче", "More food in the morning: words learned before 11 stick better")
    Ability.NIGHT -> tr("Ночное повторение кормит вдвойне", "Night reviews feed double")
    Ability.DAWN -> tr("На рассвете еды вдвое больше", "Double food at dawn")
    Ability.MIDDAY -> tr("В полдень и после еды больше", "More food at midday")
    Ability.CALM -> tr("Вечерние уроки кормят сытнее", "Evening lessons feed more")
    Ability.SPEAK -> tr("Больше заданий на говорение, за них больше еды", "More speaking tasks, and more food for them")
    Ability.LISTEN -> tr("Больше заданий на слух, за них больше еды", "More listening tasks, and more food for them")
    Ability.DEBT -> tr("Когда повторений накопилось много, за повторение дают пёрышки", "When reviews pile up, reviewing earns feathers")
    Ability.MISTAKES -> tr("Работа над ошибками кормит вдвойне", "Fixing mistakes feeds double")
    Ability.MISTAKES_SOFT -> tr("Учит не бояться ошибок: ошибки не портят настроение команде", "Teaches not to fear mistakes")
    Ability.NEW_WORDS -> tr("Новые слова сытнее, и в уроке появляется задание напечатать слово", "New words feed more, plus a typing task for them")
    Ability.COLD_DAY -> tr("В холод еды больше", "More food on cold days")
    Ability.OUTINGS -> tr("Вылазки приносят вдвое больше пёрышек", "Outings bring double feathers")
    Ability.GRAMMAR -> tr("Чувствует грамматику: после ошибки всегда можно спросить «почему»", "Feels grammar: after a mistake you can always ask «why»")
    Ability.OLD_WORDS -> tr("Радуется старым словам: за давно не виденные больше еды", "Loves old words: more food for long-unseen ones")
    Ability.SECOND_TRY -> tr("Даёт вторую попытку один раз за урок", "Gives a second try once per lesson")
    Ability.SHORT -> tr("Не торопит: короткие уроки на две минуты в практике", "No hurry: two-minute lessons in practice")
    Ability.REVIEW -> tr("Повторение кормит сытнее", "Reviews feed more")
    Ability.CHOICE_HINT -> tr("Раз за урок убирает лишний вариант ответа", "Once a lesson, drops a wrong option")
    Ability.BOND -> tr("Вся команда ест больше", "The whole team eats more")
    Ability.PLACEMENT -> tr("На экзамене главы можно ошибиться три раза, а не два", "Three mistakes allowed in a chapter test, not two")
    Ability.PAIRS -> tr("Пары кормят сытнее", "Pairs feed more")
    Ability.REMIND -> tr("Пишет напоминания сама – отказать невозможно", "Writes the reminders – impossible to refuse")
    Ability.FLAME -> tr("Огонёк недели загорается за четыре дня, а не пять", "The week's flame lights after four days, not five")
    Ability.TYPE -> tr("Прощает две опечатки, и печатать сытнее", "Forgives two typos, and typing feeds more")
    Ability.SAD_DAY -> tr("В тяжёлый день – лёгкое повторение знакомого", "On a hard day – an easy review of the known")
    Ability.LUCK -> tr("Иногда пёрышек вдвое больше", "Sometimes double feathers")
    Ability.EXPLAIN -> tr("Объясняет ошибки", "Explains mistakes")
    Ability.FINDS -> tr("Иногда находит пёрышки после урока", "Sometimes finds feathers after a lesson")
    Ability.SHIELD -> tr("Укрывает пледом: можно не спешить", "Wraps you in a blanket: no hurry")
    Ability.BALANCE -> tr("Пёрышки за урок, когда цель дня выполнена ровно", "Feathers when the day's goal is met just right")
    Ability.HARD -> tr("Тяжёлые уроки кормят больше", "Hard lessons feed more")
}

@Composable
fun PetsScreen(store: Store, w: World) {
    Column(Modifier.fillMaxSize().statusBarsPadding().padding(horizontal = 16.dp)) {
        Text(tr("Питомцы", "Pets"), style = T.title, modifier = Modifier.padding(vertical = 10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Chip(tr("Мои", "Mine") + " · ${w.pets.size}", Ui.petsTab == 0) { Ui.petsTab = 0 }
            Chip(tr("Мой путь", "Journey"), Ui.petsTab == 2) { Ui.petsTab = 2 }
            Chip(tr("Книга", "Book") + " · ${w.pets.map { it.species }.toSet().size}/${Catalog.ALL.size}", Ui.petsTab == 1) { Ui.petsTab = 1 }
        }
        Spacer(Modifier.height(8.dp))
        when (Ui.petsTab) { 0 -> Mine(w, store); 2 -> app.echoling.ui.stats.Journey(store, w); else -> Book(w) }
    }
}

@Composable
private fun Mine(w: World, store: Store) {
    LazyVerticalGrid(GridCells.Fixed(3), Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        if (w.eggs.isNotEmpty()) {
            item(span = { GridItemSpan(3) }) { Section(tr("Яйца", "Eggs")) }
            items(w.eggs, key = { "e" + it.id }) { e -> EggCell(e) }
        }
        item(span = { GridItemSpan(3) }) { WalksBlock(w, store) }
        item(span = { GridItemSpan(3) }) { Section(tr("Команда и домашние", "Team and home")) }
        items(w.pets.sortedWith(compareBy({ if (it.team == 0) 9 else it.team }, { -it.food })), key = { it.id }) { p -> PetCell(p, Walks.of(w, p.id) != null) }
    }
}

@Composable
private fun EggCell(e: Egg) {
    Column(Modifier.card(14.dp).clickable { Ui.egg = e.id }.padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Pic("egg_${e.species}", Modifier.size(72.dp))
        Text(if (e.ready) tr("Вылупить!", "Hatch!") else tr("ещё ", "") + app.echoling.domain.count(Egg.HATCH - e.warmth, "урок", "урока", "уроков", "lesson", "lessons") + tr("", " more"),
            style = T.small.copy(color = if (e.ready) C.moss else C.ink2), maxLines = 1)
    }
}

@Composable
private fun PetCell(p: Pet, out: Boolean = false) {
    Column(Modifier.card(14.dp).clickable { Ui.pet = p.id }.padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Critter(p.species, frameOf(p.stage, Mood.IDLE), 80.dp, breathe = false)
        Text(petName(p), style = T.name, maxLines = 1, overflow = TextOverflow.Ellipsis)
        app.echoling.ui.shore.petSaid(p).takeIf { it.isNotEmpty() }?.let { Text(it, style = T.tiny.copy(fontStyle = androidx.compose.ui.text.font.FontStyle.Italic), maxLines = 1, overflow = TextOverflow.Ellipsis) }
        Text(tr("ур. ", "lv ") + p.level + " · " + when (p.team) { 1 -> tr("вожак", "leader"); 2, 3 -> tr("спутник", "companion"); else -> if (out) tr("гуляет", "out") else tr("дома", "at home") }, style = T.tiny, maxLines = 1)
        // how far to the next level: pets never stop growing
        app.echoling.ui.kit.Bar(app.echoling.domain.Levels.part(p.food), Modifier.fillMaxWidth().padding(top = 4.dp, start = 6.dp, end = 6.dp), C.moss)
    }
}

@Composable
private fun Book(w: World) {
    val have = w.pets.map { it.species }.toSet()
    val groups = Catalog.ALL.groupBy { it.lang }
    LazyVerticalGrid(GridCells.Fixed(3), Modifier.fillMaxSize(), horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        for ((lang, list) in groups) {
            item(span = { GridItemSpan(3) }) { Section(if (lang.isEmpty()) tr("Странники", "Wanderers") else Tongue.of(lang).title) }
            items(list, key = { it.key }) { s ->
                val met = s.key in have
                Column(Modifier.card(14.dp).clickable { Ui.species = s.key }.padding(8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Critter(s.key, 2, 72.dp, silhouette = !met, alpha = if (met) 1f else 0.5f, breathe = false)
                    Text(if (met) s.word else "?", style = T.name, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    if (met) app.echoling.ui.shore.petSaid(s).takeIf { it.isNotEmpty() }?.let { Text(it, style = T.tiny.copy(fontStyle = androidx.compose.ui.text.font.FontStyle.Italic), maxLines = 1, overflow = TextOverflow.Ellipsis) }
                }
            }
        }
    }
}

/** A pet's card: its word and meaning, its ability, its growth, its words; the team places. */
@Composable
fun BoxScope.PetSheet(w: World, store: Store) {
    val p = w.pets.firstOrNull { it.id == Ui.pet }
    val ctx = LocalContext.current
    var naming by remember(Ui.pet) { mutableStateOf(false) }
    var name by remember(Ui.pet) { mutableStateOf(p?.name.orEmpty()) }
    Sheet(p != null, { Ui.pet = null }, scroll = true) {
        p ?: return@Sheet
        val s = Catalog.of(p.species) ?: return@Sheet
        val lv = p.level
        // the pet at home: standing in its language's town, its level on a tag
        Box(Modifier.fillMaxWidth().height(200.dp).clip(RoundedCornerShape(20.dp)).background(C.sage)) {
            if (s.lang.isNotEmpty()) Pic(w.sceneArt(s.lang), Modifier.fillMaxSize(), scale = ContentScale.Crop, align = androidx.compose.ui.BiasAlignment(0f, 0.1f))
            Box(Modifier.fillMaxSize().background(Brush.verticalGradient(0.45f to Color.Transparent, 1f to Color.Black.copy(alpha = 0.35f))))
            Critter(p.species, frameOf(p.stage, Mood.SIG), 150.dp, Modifier.align(Alignment.BottomCenter).padding(bottom = 4.dp))
            Text(tr("ур. $lv", "lv $lv"), style = T.uiM.copy(color = C.white, fontWeight = FontWeight.Bold),
                modifier = Modifier.align(Alignment.TopStart).padding(10.dp).clip(RoundedCornerShape(12.dp)).background(C.moss).padding(horizontal = 10.dp, vertical = 4.dp))
            if (p.shiny) Text(tr("✦ редкий окрас", "✦ rare colours"), style = T.tiny.copy(color = C.ink),
                modifier = Modifier.align(Alignment.TopEnd).padding(10.dp).clip(RoundedCornerShape(12.dp)).background(C.gold.copy(alpha = 0.9f)).padding(horizontal = 10.dp, vertical = 4.dp))
        }
        Spacer(Modifier.height(10.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f)) {
                Text(petName(p), style = T.title)
                val sub = listOfNotNull(s.word.takeIf { p.name.isNotBlank() }, s.roman.ifEmpty { null }).joinToString(" · ")
                if (sub.isNotEmpty()) Text(sub, style = T.italic)
            }
            Text(if (s.lang.isEmpty()) tr("странник", "wanderer") else Tongue.of(s.lang).title, style = T.tiny.copy(color = C.moss),
                modifier = Modifier.clip(RoundedCornerShape(10.dp)).background(C.sage).padding(horizontal = 8.dp, vertical = 3.dp))
        }
        // the word's meaning, said by the pet
        Text("«${s.meaning}»", style = T.body.copy(color = C.ink),
            modifier = Modifier.padding(vertical = 10.dp).fillMaxWidth().card(16.dp, C.bubble).padding(horizontal = 14.dp, vertical = 10.dp))
        // three small facts side by side
        val course = remember(w.settings.course) { Courses.get(ctx, w.settings.course) }
        val words = course?.let { Studied(it, w.progress).words.size } ?: 0
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Fact(Ic.STAR, tr("Уровень $lv", "Level $lv"), app.echoling.domain.Levels.bond(lv), Modifier.weight(1f))
            Fact(Ic.MICP, tr("Речь", "Speech"), Talk.Level.of(words).title, Modifier.weight(1f))
            Fact(Ic.BOOK, tr("Слов", "Words"), "${p.words}", Modifier.weight(1f))
        }
        Spacer(Modifier.height(10.dp))
        // the ability, on a warm card
        Row(Modifier.fillMaxWidth().tinted(C.gold, 16.dp).padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Ic.BOLT, C.gold, 24.dp)
            Spacer(Modifier.width(10.dp))
            Column {
                Text(tr("Способность", "Ability"), style = T.uiM)
                Text(abilityText(s.ability), style = T.small.copy(color = C.ink))
            }
        }
        Spacer(Modifier.height(12.dp))
        // growth: the three forms, the one it has now lit
        Text(tr("Рост", "Growth"), style = T.h3)
        Row(Modifier.fillMaxWidth().padding(top = 6.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            for (st in 0..2) {
                val now = st == p.stage
                Column(
                    Modifier.weight(1f).then(if (now) Modifier.tinted(C.moss, 14.dp) else Modifier.card(14.dp)).padding(6.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Critter(p.species, frameOf(st, Mood.IDLE), 56.dp, breathe = false, silhouette = st > p.stage, alpha = if (st > p.stage) 0.35f else 1f)
                    Text(when (st) { 0 -> tr("малыш", "baby"); 1 -> tr("подросток", "young"); else -> tr("взрослый", "grown") },
                        style = T.tiny.copy(color = if (now) C.moss else C.ink2))
                }
            }
        }
        val next = when (p.stage) { 0 -> Pet.YOUNG; 1 -> Pet.GROWN; else -> 0 }
        if (next > 0) Text(tr("Следующий облик – на $next сытости, сейчас ${p.food}.", "Next form at $next food, now ${p.food}."), style = T.tiny, modifier = Modifier.padding(top = 4.dp))
        Spacer(Modifier.height(10.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(tr("До уровня ${lv + 1}", "To level ${lv + 1}"), style = T.uiM, modifier = Modifier.weight(1f))
            Text("+${app.echoling.domain.Levels.reward(lv + 1)}", style = T.uiM.copy(color = C.gold))
            Pic("ic_feather", Modifier.size(20.dp))
        }
        Bar(app.echoling.domain.Levels.part(p.food), Modifier.fillMaxWidth().padding(vertical = 6.dp))
        Text(tr("ещё ${app.echoling.domain.Levels.need(lv + 1) - p.food} сытости – питомцы едят выученное", "${app.echoling.domain.Levels.need(lv + 1) - p.food} food to go – pets eat what you learn"), style = T.tiny)
        Spacer(Modifier.height(12.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            if (p.team != 1) Ghost(tr("Вожак", "Leader"), Modifier.weight(1f)) { store.place(p.id, 1) }
            if (p.team == 0 && Walks.of(w, p.id) == null) {
                val free = (2..3).firstOrNull { sl -> w.pets.none { it.team == sl } } ?: 2
                Ghost(tr("В команду", "To the team"), Modifier.weight(1f)) { store.place(p.id, free) }
            }
            if (p.team in 2..3) Ghost(tr("Домой", "Home"), Modifier.weight(1f)) { store.place(p.id, 0) }
        }
        Spacer(Modifier.height(8.dp))
        WalkButton(w, store, p)
        Spacer(Modifier.height(8.dp))
        if (naming) {
            Field(name, { name = it }, tr("Имя", "Name"), Modifier.fillMaxWidth()) { store.rename(p.id, name); naming = false }
            Spacer(Modifier.height(6.dp))
            Btn(tr("Сохранить", "Save"), Modifier.fillMaxWidth()) { store.rename(p.id, name); naming = false }
        } else Ghost(tr("Дать имя", "Name it"), Modifier.fillMaxWidth()) { naming = true }
        Spacer(Modifier.height(8.dp))
        Ghost(tr("Открытка с питомцем", "Share a card"), Modifier.fillMaxWidth()) { Ui.share = app.echoling.ui.stats.ShareReq(app.echoling.ui.stats.CardKind.PET, pet = p.id) }
    }
}

@Composable
private fun Fact(ic: Ic, title: String, value: String, modifier: Modifier) {
    Column(modifier.card(14.dp).padding(horizontal = 8.dp, vertical = 8.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(ic, C.moss, 20.dp)
        Text(title, style = T.tiny, maxLines = 1, overflow = TextOverflow.Ellipsis)
        Text(value, style = T.uiM, maxLines = 1, overflow = TextOverflow.Ellipsis, textAlign = TextAlign.Center)
    }
}

/** A page of the book: the pet if met, else its silhouette and riddle. */
@Composable
fun BoxScope.SpeciesSheet(w: World) {
    val s = Ui.species?.let { Catalog.of(it) }
    Sheet(s != null, { Ui.species = null }) {
        s ?: return@Sheet
        val met = w.pets.any { it.species == s.key }
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Critter(s.key, if (met) 3 else 2, 150.dp, silhouette = !met, alpha = if (met) 1f else 0.5f)
            Text(if (met) s.word else "?", style = T.title)
            if (met && s.roman.isNotEmpty()) Text(s.roman, style = T.italic)
            if (met) Text("«${s.meaning}»", style = T.body, textAlign = TextAlign.Center)
            Spacer(Modifier.height(8.dp))
            Text(Eggs.riddle(s.egg), style = T.italic, textAlign = TextAlign.Center)
            if (!met) {
                val egg = w.eggs.firstOrNull { it.species == s.key }
                val today = java.time.LocalDate.now().toEpochDay()
                val got = egg == null && app.echoling.domain.Engine.eggCameToday(w, today)
                val prog = Eggs.progress(s.egg, w, today)
                val lines = when {
                    egg != null -> listOf(tr("Его яйцо уже у тебя и греется – вылупится через ", "Its egg is already yours and warming – it hatches in ") +
                        app.echoling.domain.count(maxOf(0, Egg.HATCH - egg.warmth), "урок", "урока", "уроков", "lesson", "lessons"))
                    prog != null && prog.first < prog.second -> listOfNotNull(Eggs.progressText(s.egg, prog.first, prog.second))
                    // one egg a day: say so, or «after the next lesson» is a promise the day can't keep (#49)
                    prog != null && got -> listOf(tr("Условие выполнено. Но сегодня яйцо уже было – в день приходит одно, это придёт завтра после урока.",
                        "Done. But an egg came today already – one a day, so this one comes tomorrow after a lesson."))
                    prog != null -> listOf(tr("Условие выполнено – яйцо придёт после ближайшего урока.", "Done – the egg comes after your next lesson."))
                    got -> listOf(tr("Сегодня яйцо уже было – в день приходит одно.", "An egg came today already – one a day."))
                    else -> emptyList()
                }
                for (line in lines) Text(line, style = T.small, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 8.dp))
            }
            if (met) Text(abilityText(s.ability), style = T.small, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 8.dp))
        }
    }
}

/** An egg: why it came, how warm it is, and the hatching. */
@Composable
fun BoxScope.EggSheet(w: World, store: Store) {
    val e = w.eggs.firstOrNull { it.id == Ui.egg }
    var hatched by remember { mutableStateOf<Pet?>(null) }
    Sheet(e != null || hatched != null, { Ui.egg = null; hatched = null }) {
        val h = hatched
        if (h != null) {
            val s = Catalog.of(h.species)
            Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                Critter(h.species, 0, 150.dp)
                Text(tr("Вылупился ", "Hatched: ") + s?.word.orEmpty(), style = T.title, textAlign = TextAlign.Center)
                Text("«${s?.meaning.orEmpty()}»", style = T.italic, textAlign = TextAlign.Center)
                s?.let { Text(abilityText(it.ability), style = T.small, textAlign = TextAlign.Center, modifier = Modifier.padding(top = 8.dp)) }
                Spacer(Modifier.height(12.dp))
                Btn(tr("Привет!", "Hello!"), Modifier.fillMaxWidth()) { hatched = null; Ui.egg = null }
            }
            return@Sheet
        }
        e ?: return@Sheet
        Column(Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
            Pic("egg_${e.species}", Modifier.size(140.dp).alpha(1f))
            Text(app.echoling.domain.Eggs.why(e.why), style = T.italic, textAlign = TextAlign.Center)
            Spacer(Modifier.height(10.dp))
            if (e.ready) Btn(tr("Вылупить", "Hatch"), Modifier.fillMaxWidth()) { app.echoling.ui.kit.Sfx.play("hatch"); hatched = store.hatch(e.id) }
            else {
                Bar(e.warmth / Egg.HATCH.toFloat(), Modifier.fillMaxWidth())
                Text(tr("Яйцо греется. Вылупится через ", "The egg is warming. It hatches in ") + app.echoling.domain.count(Egg.HATCH - e.warmth, "урок", "урока", "уроков", "lesson", "lessons"), style = T.small, modifier = Modifier.padding(top = 6.dp))
            }
        }
    }
}
