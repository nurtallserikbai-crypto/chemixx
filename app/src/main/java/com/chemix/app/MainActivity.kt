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
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Element(val symbol: String, val name: String)

val elements = """
H|Водород;He|Гелий;Li|Литий;Be|Бериллий;B|Бор;C|Углерод;N|Азот;O|Кислород;F|Фтор;Ne|Неон
Na|Натрий;Mg|Магний;Al|Алюминий;Si|Кремний;P|Фосфор;S|Сера;Cl|Хлор;Ar|Аргон;K|Калий;Ca|Кальций
Sc|Скандий;Ti|Титан;V|Ванадий;Cr|Хром;Mn|Марганец;Fe|Железо;Co|Кобальт;Ni|Никель;Cu|Медь;Zn|Цинк
Ga|Галлий;Ge|Германий;As|Мышьяк;Se|Селен;Br|Бром;Kr|Криптон;Rb|Рубидий;Sr|Стронций;Y|Иттрий;Zr|Цирконий
Nb|Ниобий;Mo|Молибден;Tc|Технеций;Ru|Рутений;Rh|Родий;Pd|Палладий;Ag|Серебро;Cd|Кадмий;In|Индий;Sn|Олово
Sb|Сурьма;Te|Теллур;I|Йод;Xe|Ксенон;Cs|Цезий;Ba|Барий;La|Лантан;Ce|Церий;Pr|Празеодим;Nd|Неодим
Pm|Прометий;Sm|Самарий;Eu|Европий;Gd|Гадолиний;Tb|Тербий;Dy|Диспрозий;Ho|Гольмий;Er|Эрбий;Tm|Тулий;Yb|Иттербий
Lu|Лютеций;Hf|Гафний;Ta|Тантал;W|Вольфрам;Re|Рений;Os|Осмий;Ir|Иридий;Pt|Платина;Au|Золото;Hg|Ртуть
Tl|Таллий;Pb|Свинец;Bi|Висмут;Po|Полоний;At|Астат;Rn|Радон;Fr|Франций;Ra|Радий;Ac|Актиний;Th|Торий
Pa|Протактиний;U|Уран;Np|Нептуний;Pu|Плутоний;Am|Америций;Cm|Кюрий;Bk|Берклий;Cf|Калифорний;Es|Эйнштейний;Fm|Фермий
Md|Менделевий;No|Нобелий;Lr|Лоуренсий;Rf|Резерфордий;Db|Дубний;Sg|Сиборгий;Bh|Борий;Hs|Хассий;Mt|Мейтнерий;Ds|Дармштадтий
Rg|Рентгений;Cn|Коперниций;Nh|Нихоний;Fl|Флеровий;Mc|Московий;Lv|Ливерморий;Ts|Теннессин;Og|Оганесон
""".trimIndent().replace("\n", "").split(";").map {
    val parts = it.split("|")
    Element(parts[0], parts[1])
}

private val bg = Color(0xFF090B18)
private val panel = Color(0xFF191D32)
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
            var note by remember {
                mutableStateOf(prefs.getString("note", "") ?: "")
            }
            var result by remember { mutableStateOf("") }

            MaterialTheme(colorScheme = darkColorScheme(
                background = bg,
                surface = panel,
                primary = cyan,
                secondary = pink
            )) {
                Column(
                    Modifier.fillMaxSize()
                        .background(bg)
                        .padding(14.dp)
                ) {
                    Text("CHEMIX", color = cyan, fontSize = 32.sp)
                    Text("CHEMISTRY LAB", color = pink)

                    Spacer(Modifier.height(16.dp))

                    Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                        listOf("Лаборатория", "Элементы", "Задачи", "Заметки")
                            .forEach {
                                Button(
                                    onClick = { tab = it },
                                    contentPadding = PaddingValues(8.dp)
                                ) {
                                    Text(it, fontSize = 10.sp)
                                }
                            }
                    }

                    Spacer(Modifier.height(16.dp))

                    when (tab) {
                        "Элементы" -> {
                            OutlinedTextField(
                                value = search,
                                onValueChange = { search = it },
                                label = { Text("Поиск элемента") },
                                modifier = Modifier.fillMaxWidth()
                            )

                            LazyColumn {
                                items(elements.filter {
                                    it.name.contains(search, true) ||
                                    it.symbol.contains(search, true)
                                }) { element ->
                                    Card(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 3.dp)
                                            .clickable { selected = element },
                                        colors = CardDefaults.cardColors(
                                            containerColor = panel
                                        )
                                    ) {
                                        Text(
                                            "${element.symbol} — ${element.name}",
                                            color = cyan,
                                            modifier = Modifier.padding(14.dp)
                                        )
                                    }
                                }
                            }

                            selected?.let {
                                Text(
                                    "Выбран: ${it.name} (${it.symbol})",
                                    color = pink,
                                    fontSize = 18.sp
                                )
                            }
                        }

                        "Лаборатория" -> {
                            Text("УЧЕБНАЯ ЛАБОРАТОРИЯ", color = cyan)
                            Spacer(Modifier.height(12.dp))
                            Text("Выбери элементы в таблице и изучай их свойства.")
                            Spacer(Modifier.height(12.dp))
                            Text("Модель реакции:", color = pink)
                            Button(onClick = {
                                result = "Это демонстрационная версия лаборатории. " +
                                    "Не проводи реальные опыты по её подсказкам."
                            }) {
                                Text("Показать информацию")
                            }
                            Text(result, color = Color.White)
                        }

                        "Задачи" -> {
                            Text("РЕШАТЕЛЬ ЗАДАЧ", color = cyan)
                            Text("Здесь будут расчёты молярной массы, количества вещества и другие задачи.")
                        }

                        "Заметки" -> {
                            Text("МОИ ЗАМЕТКИ", color = cyan)
                            OutlinedTextField(
                                value = note,
                                onValueChange = { note = it },
                                modifier = Modifier.fillMaxWidth(),
                                label = { Text("Твои записи") }
                            )
                            Button(onClick = {
                                prefs.edit().putString("note", note).apply()
                                result = "Заметка сохранена!"
                            }) {
                                Text("Сохранить")
                            }
                            Text(result, color = pink)
                        }
                    }
                }
            }
        }
    }
}
