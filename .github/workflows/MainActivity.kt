package com.chemix.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private data class Element(val z: Int, val symbol: String, val name: String, val mass: String)
private val elements = listOf(
Element(1,"H","Водород","1.008"),Element(2,"He","Гелий","4.0026"),Element(3,"Li","Литий","6.94"),Element(4,"Be","Бериллий","9.0122"),
Element(5,"B","Бор","10.81"),Element(6,"C","Углерод","12.011"),Element(7,"N","Азот","14.007"),Element(8,"O","Кислород","15.999"),
Element(9,"F","Фтор","18.998"),Element(10,"Ne","Неон","20.180"),Element(11,"Na","Натрий","22.990"),Element(12,"Mg","Магний","24.305"),
Element(13,"Al","Алюминий","26.982"),Element(14,"Si","Кремний","28.085"),Element(15,"P","Фосфор","30.974"),Element(16,"S","Сера","32.06"),
Element(17,"Cl","Хлор","35.45"),Element(18,"Ar","Аргон","39.948"),Element(19,"K","Калий","39.098"),Element(20,"Ca","Кальций","40.078"),
Element(21,"Sc","Скандий","44.956"),Element(22,"Ti","Титан","47.867"),Element(23,"V","Ванадий","50.942"),Element(24,"Cr","Хром","51.996"),
Element(25,"Mn","Марганец","54.938"),Element(26,"Fe","Железо","55.845"),Element(27,"Co","Кобальт","58.933"),Element(28,"Ni","Никель","58.693"),
Element(29,"Cu","Медь","63.546"),Element(30,"Zn","Цинк","65.38"),Element(31,"Ga","Галлий","69.723"),Element(32,"Ge","Германий","72.630"),
Element(33,"As","Мышьяк","74.922"),Element(34,"Se","Селен","78.971"),Element(35,"Br","Бром","79.904"),Element(36,"Kr","Криптон","83.798"),
Element(37,"Rb","Рубидий","85.468"),Element(38,"Sr","Стронций","87.62"),Element(39,"Y","Иттрий","88.906"),Element(40,"Zr","Цирконий","91.224"),
Element(41,"Nb","Ниобий","92.906"),Element(42,"Mo","Молибден","95.95"),Element(43,"Tc","Технеций","98"),Element(44,"Ru","Рутений","101.07"),
Element(45,"Rh","Родий","102.91"),Element(46,"Pd","Палладий","106.42"),Element(47,"Ag","Серебро","107.87"),Element(48,"Cd","Кадмий","112.41"),
Element(49,"In","Индий","114.82"),Element(50,"Sn","Олово","118.71"),Element(51,"Sb","Сурьма","121.76"),Element(52,"Te","Теллур","127.60"),
Element(53,"I","Йод","126.90"),Element(54,"Xe","Ксенон","131.29"),Element(55,"Cs","Цезий","132.91"),Element(56,"Ba","Барий","137.33"),
Element(57,"La","Лантан","138.91"),Element(58,"Ce","Церий","140.12"),Element(59,"Pr","Празеодим","140.91"),Element(60,"Nd","Неодим","144.24"),
Element(61,"Pm","Прометий","145"),Element(62,"Sm","Самарий","150.36"),Element(63,"Eu","Европий","151.96"),Element(64,"Gd","Гадолиний","157.25"),
Element(65,"Tb","Тербий","158.93"),Element(66,"Dy","Диспрозий","162.50"),Element(67,"Ho","Гольмий","164.93"),Element(68,"Er","Эрбий","167.26"),
Element(69,"Tm","Тулий","168.93"),Element(70,"Yb","Иттербий","173.05"),Element(71,"Lu","Лютеций","174.97"),Element(72,"Hf","Гафний","178.49"),
Element(73,"Ta","Тантал","180.95"),Element(74,"W","Вольфрам","183.84"),Element(75,"Re","Рений","186.21"),Element(76,"Os","Осмий","190.23"),
Element(77,"Ir","Иридий","192.22"),Element(78,"Pt","Платина","195.08"),Element(79,"Au","Золото","196.97"),Element(80,"Hg","Ртуть","200.59"),
Element(81,"Tl","Таллий","204.38"),Element(82,"Pb","Свинец","207.2"),Element(83,"Bi","Висмут","208.98"),Element(84,"Po","Полоний","209"),
Element(85,"At","Астат","210"),Element(86,"Rn","Радон","222"),Element(87,"Fr","Франций","223"),Element(88,"Ra","Радий","226"),
Element(89,"Ac","Актиний","227"),Element(90,"Th","Торий","232.04"),Element(91,"Pa","Протактиний","231.04"),Element(92,"U","Уран","238.03"),
Element(93,"Np","Нептуний","237"),Element(94,"Pu","Плутоний","244"),Element(95,"Am","Америций","243"),Element(96,"Cm","Кюрий","247"),
Element(97,"Bk","Берклий","247"),Element(98,"Cf","Калифорний","251"),Element(99,"Es","Эйнштейний","252"),Element(100,"Fm","Фермий","257"),
Element(101,"Md","Менделевий","258"),Element(102,"No","Нобелий","259"),Element(103,"Lr","Лоуренсий","266"),Element(104,"Rf","Резерфордий","267"),
Element(105,"Db","Дубний","268"),Element(106,"Sg","Сиборгий","269"),Element(107,"Bh","Борий","270"),Element(108,"Hs","Хассий","277"),
Element(109,"Mt","Мейтнерий","278"),Element(110,"Ds","Дармштадтий","281"),Element(111,"Rg","Рентгений","282"),Element(112,"Cn","Коперниций","285"),
Element(113,"Nh","Нихоний","286"),Element(114,"Fl","Флеровий","289"),Element(115,"Mc","Московий","290"),Element(116,"Lv","Ливерморий","293"),
Element(117,"Ts","Теннессин","294"),Element(118,"Og","Оганесон","294")
)

private val bg = Color(0xFF090B18)
private val panel = Color(0xFF171A2E)
private val cyan = Color(0xFF42E8FF)
private val pink = Color(0xFFFF4FCB)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("chemix", MODE_PRIVATE)
        setContent {
            var tab by remember { mutableStateOf("Лаборатория") }
            var search by remember { mutableStateOf("") }
            var selected by remember { mutableStateOf<Element?>(null) }
            var notes by remember { mutableStateOf(prefs.getString("notes", "") ?: "") }
            var noteInput by remember { mutableStateOf(notes) }
            var problem by remember { mutableStateOf("Найди молярную массу H2O") }
            var result by remember { mutableStateOf("") }
            var first by remember { mutableStateOf("H₂") }
            var second by remember { mutableStateOf("O₂") }
            MaterialTheme(colorScheme = darkColorScheme(
                background = bg, surface = panel, primary = cyan, secondary = pink,
                onBackground = Color.White, onSurface = Color.White
            )) {
                Column(Modifier.fillMaxSize().background(bg).padding(16.dp)) {
                    Text("CHEMIX", color = cyan, fontSize = 30.sp, fontWeight = FontWeight.Black)
                    Text("ХИМИЯ • ИССЛЕДУЙ • УЧИСЬ", color = pink, fontSize = 11.sp)
                    Spacer(Modifier.height(14.dp))
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        listOf("Лаборатория","Элементы","Решатель","Заметки","Настройки").forEach {
                            FilterChip(selected = tab == it, onClick = { tab = it },
                                label = { Text(it, fontSize = 10.sp) })
                        }
                    }
                    Spacer(Modifier.height(12.dp))
                    when(tab) {
                        "Элементы" -> {
                            OutlinedTextField(search, { search = it }, Modifier.fillMaxWidth(),
                                label = { Text("Поиск: название, символ или номер") }, singleLine = true)
                            Spacer(Modifier.height(8.dp))
                            LazyColumn {
                                items(elements.filter { it.name.contains(search, true) || it.symbol.contains(search, true) || it.z.toString() == search }) { e ->
                                    Card(Modifier.fillMaxWidth().padding(vertical = 3.dp).clickable { selected = e },
                                        colors = CardDefaults.cardColors(containerColor = panel)) {
                                        Row(Modifier.padding(12.dp), horizontalArrangement = Arrangement.SpaceBetween) {
                                            Text("${e.z}   ${e.symbol}   ${e.name}", color = cyan, fontWeight = FontWeight.Bold)
                                            Text(e.mass, color = Color.LightGray)
                                        }
                                    }
                                }
                            }
                            selected?.let { e ->
                                Card(colors = CardDefaults.cardColors(containerColor = panel)) {
                                    Column(Modifier.padding(12.dp)) {
                                        Text("${e.name} (${e.symbol})", color = cyan, fontSize = 20.sp)
                                        Text("Z = ${e.z}   •   Ar = ${e.mass}")
                                        Text("E = +${e.z}   •   e⁻ = ${e.z} (нейтральный атом)")
                                        Text("Число нейтронов зависит от изотопа.")
                                    }
                                }
                            }
                        }
                        "Лаборатория" -> Column {
                            Text("УЧЕБНАЯ ЛАБОРАТОРИЯ", color = cyan, fontSize = 18.sp)
                            Text("Выбери пример для просмотра учебной модели. Это не инструкция для проведения опытов.")
                            Spacer(Modifier.height(12.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                listOf("H₂","O₂","Fe","Mg","Na","Cl₂").forEach { s ->
                                    AssistChip(onClick = { if(first == "H₂") first = s else second = s }, label = { Text(s) })
                                }
                            }
                            Spacer(Modifier.height(12.dp))
                            Text("В колбе: $first + $second", color = pink, fontSize = 20.sp)
                            Button(onClick = {
                                result = when(setOf(first,second)) {
                                    setOf("H₂","O₂") -> "Учебная модель: образование воды — 2H₂ + O₂ → 2H₂O."
                                    setOf("Fe","O₂") -> "Учебная модель: железо может образовывать оксиды; конкретный продукт зависит от условий."
                                    setOf("Mg","O₂") -> "Учебная модель: магний образует оксид магния (MgO)."
                                    setOf("Na","Cl₂") -> "Учебная модель: образование хлорида натрия (NaCl)."
                                    else -> "Для этой пары учебная модель пока не добавлена."
                                }
                            }) { Text("Показать результат") }
                            Text(result, color = Color.White)
                        }
                        "Решатель" -> Column {
                            Text("РЕШАТЕЛЬ ЗАДАЧ", color = cyan, fontSize = 18.sp)
                            OutlinedTextField(problem, { problem = it }, Modifier.fillMaxWidth(), label = { Text("Условие задачи") })
                            Button(onClick = {
                                result = if(problem.contains("H2O", true) || problem.contains("вод", true))
                                    "M(H₂O) = 2 × 1.008 + 16.00 ≈ 18.02 г/моль. Это пример расчёта молярной массы."
                                else "Пока доступен пример для воды. Другие типы задач добавим в следующих версиях."
                            }) { Text("Решить") }
                            Text(result, color = Color.White)
                            Text("Подсказка: молярная масса — сумма относительных атомных масс с учётом индексов.")
                        }
                        "Заметки" -> Column {
                            Text("МОИ ЗАМЕТКИ", color = cyan, fontSize = 18.sp)
                            OutlinedTextField(noteInput, { noteInput = it }, Modifier.fillMaxWidth().weight(1f),
                                label = { Text("Запиши формулы и конспекты") })
                            Button(onClick = { notes = noteInput; prefs.edit().putString("notes", notes).apply(); result = "Заметки сохранены на телефоне." }) { Text("Сохранить") }
                            Text(result, color = pink)
                        }
                        else -> Column {
                            Text("НАСТРОЙКИ", color = cyan, fontSize = 18.sp)
                            Text("CHEMIX • версия 1.0")
                            Text("Работа офлайн. Заметки сохраняются на устройстве.")
                            Text("Google-вход и облачная синхронизация пока не подключены.")
                        }
                    }
                }
            }
        }
    }
}
