package com.bashirmin.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("bashirmin_local", MODE_PRIVATE)
        setContent {
            MaterialTheme {
                var lang by remember { mutableStateOf("فارسی") }
                var page by remember { mutableStateOf("home") }
                var width by remember { mutableStateOf("3.0") }
                var height by remember { mutableStateOf("2.5") }
                var velocity by remember { mutableStateOf("1.2") }
                var result by remember { mutableStateOf("") }
                var location by remember { mutableStateOf("") }
                var ch4 by remember { mutableStateOf("0.0") }
                var oxygen by remember { mutableStateOf("20.9") }
                var co by remember { mutableStateOf("0") }
                var h2s by remember { mutableStateOf("0") }
                var history by remember { mutableStateOf(prefs.getString("gas_history", "") ?: "") }

                Scaffold(topBar = {
                    TopAppBar(
                        title = { Text("Bashir Min | مهندسی معدن") },
                        actions = { TextButton(onClick = { lang = if (lang == "فارسی") "English" else "فارسی" }) { Text(lang) } }
                    )
                }) { padding ->
                    Column(Modifier.padding(padding).padding(16.dp).verticalScroll(rememberScrollState())) {
                        if (page == "home") {
                            Text("سیستم جامع مهندسی معدن", style = MaterialTheme.typography.headlineSmall)
                            Text("نسخه آزمایشی 0.2.1 — کارکرد آفلاین", modifier = Modifier.padding(vertical = 8.dp))
                            val modules = listOf(
                                "تهویه معدن" to "vent",
                                "ثبت گازها و ایمنی" to "gas",
                                "سروی و نقشه‌برداری" to "survey",
                                "زمین‌شناسی و استخراج" to "geo",
                                "ابزارهای مهندسی" to "tools",
                                "گزارش‌ها و پشتیبان‌گیری" to "reports"
                            )
                            modules.forEach { (label, id) ->
                                Button(onClick = { page = id }, modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) { Text(label) }
                            }
                            Text("این نسخه هنوز نسخه نهایی عملیاتی نیست. محاسبات و ثبت اطلاعات باید در محل اعتبارسنجی شوند.",
                                style = MaterialTheme.typography.bodySmall, modifier = Modifier.padding(top = 14.dp))
                        } else {
                            TextButton(onClick = { page = "home" }) { Text("← صفحه اصلی") }
                            when (page) {
                                "vent" -> {
                                    Text("محاسبه دبی هوای تونل", style = MaterialTheme.typography.titleLarge)
                                    OutlinedTextField(width, { width = it }, label = { Text("عرض تونل (m)") })
                                    OutlinedTextField(height, { height = it }, label = { Text("ارتفاع تونل (m)") })
                                    OutlinedTextField(velocity, { velocity = it }, label = { Text("سرعت هوا (m/s)") })
                                    Button(onClick = {
                                        val w = width.toDoubleOrNull()
                                        val h = height.toDoubleOrNull()
                                        val v = velocity.toDoubleOrNull()
                                        result = if (w != null && h != null && v != null && w > 0 && h > 0 && v >= 0) {
                                            "مساحت مقطع: %.3f m²\nدبی هوا: %.3f m³/s".format(w*h, w*h*v)
                                        } else "مقادیر نامعتبر است."
                                    }, modifier = Modifier.padding(top = 8.dp)) { Text("محاسبه") }
                                    Text(result, modifier = Modifier.padding(top = 12.dp))
                                    Text("توجه: این محاسبه ساده جایگزین طراحی شبکه، اندازه‌گیری کالیبره و مقررات ایمنی نیست.",
                                        style = MaterialTheme.typography.bodySmall)
                                }
                                "gas" -> {
                                    Text("ثبت اندازه‌گیری گاز", style = MaterialTheme.typography.titleLarge)
                                    OutlinedTextField(location, { location = it }, label = { Text("محل اندازه‌گیری") })
                                    OutlinedTextField(ch4, { ch4 = it }, label = { Text("CH₄ (%)") })
                                    OutlinedTextField(oxygen, { oxygen = it }, label = { Text("O₂ (%)") })
                                    OutlinedTextField(co, { co = it }, label = { Text("CO (ppm)") })
                                    OutlinedTextField(h2s, { h2s = it }, label = { Text("H₂S (ppm)") })
                                    Button(onClick = {
                                        val stamp = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())
                                        val entry = "$stamp | $location | CH4=$ch4% | O2=$oxygen% | CO=$co ppm | H2S=$h2s ppm"
                                        history = (entry + "\n" + history).take(12000)
                                        prefs.edit().putString("gas_history", history).apply()
                                        location = ""
                                    }, modifier = Modifier.padding(top = 8.dp)) { Text("ذخیره در گوشی") }
                                    Text("سوابق ثبت‌شده", style = MaterialTheme.typography.titleMedium, modifier = Modifier.padding(top = 12.dp))
                                    Text(history.ifBlank { "هنوز داده‌ای ثبت نشده است." })
                                    Text("ثبت دستی جایگزین دستگاه گازسنج کالیبره، آلارم و دستورالعمل اضطراری نیست.",
                                        style = MaterialTheme.typography.bodySmall)
                                }
                                else -> Text("این بخش در نسخه بعدی تکمیل می‌شود.", style = MaterialTheme.typography.titleMedium)
                            }
                        }
                    }
                }
            }
        }
    }
}
