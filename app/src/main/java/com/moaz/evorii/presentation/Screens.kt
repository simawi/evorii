package com.moaz.evorii.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.moaz.evorii.data.DemoRepository
import com.moaz.evorii.domain.Profile
import com.moaz.evorii.domain.Screen
import com.moaz.evorii.ui.Champagne
import com.moaz.evorii.ui.Navy
import com.moaz.evorii.ui.Violet

private fun UiState.t(ar: String, en: String) = if (arabic) ar else en

private fun isValidEmail(email: String): Boolean =
    Regex("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$").matches(email.trim())

@Composable
private fun TopBar(vm: EvoriiViewModel, s: UiState, title: String) {
    Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(title, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold,
            modifier = Modifier.weight(1f))
        TextButton(onClick = { vm.go(Screen.Notifications) }) { Text("🔔") }
        TextButton(onClick = { vm.toggleLang() }) { Text(if (s.arabic) "EN" else "عربي") }
        TextButton(onClick = { vm.toggleDark() }) { Text(if (s.dark) "☀" else "☾") }
    }
}

@Composable
fun WelcomeScreen(vm: EvoriiViewModel, s: UiState) {
    Column(
        Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
            TextButton(onClick = { vm.toggleLang() }) { Text(if (s.arabic) "English" else "العربية") }
            TextButton(onClick = { vm.toggleDark() }) { Text(if (s.dark) "☀" else "☾") }
        }
        // Official full logo, exactly as sent by Moaz.
        BrandImage(
            "evorii_logo.b64",
            Modifier.fillMaxWidth().aspectRatio(1.5f).clip(RoundedCornerShape(24.dp))
        )
        Spacer(Modifier.height(16.dp))
        Text(s.t("إيفوري — منصة عالمية للزواج الجاد", "Meaningful connections. One shared future."),
            textAlign = TextAlign.Center, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(8.dp))
        Text(s.t("خصوصيتك أولاً • نية جادة • حول العالم", "Your privacy first • Serious intentions • Worldwide"),
            textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(32.dp))
        Button(onClick = { vm.go(Screen.SignUp) }, Modifier.fillMaxWidth().height(54.dp)) {
            Text(s.t("إنشاء حساب", "Create Account"), fontSize = 18.sp)
        }
        Spacer(Modifier.height(12.dp))
        OutlinedButton(onClick = { vm.go(Screen.SignIn) }, Modifier.fillMaxWidth().height(54.dp)) {
            Text(s.t("تسجيل الدخول", "Sign In"), fontSize = 18.sp)
        }
        Spacer(Modifier.height(16.dp))
        Text(s.t("للبالغين 18+ فقط • نسخة تجريبية محلية", "Adults 18+ only • Local demo build"),
            color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun SignInScreen(vm: EvoriiViewModel, s: UiState) {
    var email by remember { mutableStateOf(s.email) }
    var pass by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text(s.t("أهلاً بعودتك", "Welcome back"), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(24.dp))
        OutlinedTextField(email, { email = it.trim() }, label = { Text(s.t("البريد الإلكتروني", "Email")) },
            modifier = Modifier.fillMaxWidth(), singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email))
        Spacer(Modifier.height(12.dp))
        OutlinedTextField(pass, { pass = it }, label = { Text(s.t("كلمة المرور", "Password")) },
            modifier = Modifier.fillMaxWidth(), singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            visualTransformation = PasswordVisualTransformation())
        Spacer(Modifier.height(8.dp))
        Text(s.t("الدخول بالإيميل فقط • نسخة تجريبية محلية، لا حساب حقيقي بعد",
            "Email sign-in only • Local demo, no real account yet"),
            color = MaterialTheme.colorScheme.onSurfaceVariant, textAlign = TextAlign.Center)
        error?.let { Spacer(Modifier.height(8.dp)); Text(it, color = MaterialTheme.colorScheme.error) }
        Spacer(Modifier.height(20.dp))
        Button(onClick = {
            if (!isValidEmail(email) || pass.length < 6) {
                error = s.t("أدخل بريداً صحيحاً وكلمة مرور 6 أحرف على الأقل (تجريبي)",
                    "Enter a valid email and 6+ character password (demo)")
            } else { vm.update { it.copy(email = email.trim().lowercase()) }; vm.finishSignUp(s.arabic) }
        }, Modifier.fillMaxWidth().height(52.dp)) { Text(s.t("دخول", "Sign In")) }
        TextButton(onClick = { vm.toast(s.t("رابط الاستعادة سيصل لبريدك عند ربط Firebase",
            "Reset link will work once Firebase is connected")) }) {
            Text(s.t("نسيت كلمة المرور؟", "Forgot password?"))
        }
        TextButton(onClick = { vm.go(Screen.Welcome) }) { Text(s.t("رجوع", "Back")) }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SignUpScreen(vm: EvoriiViewModel, s: UiState) {
    val steps = listOf(
        s.t("الأساسي", "Basic"), s.t("ملفي", "Profile"),
        s.t("مواصفات الشريك", "Partner"), s.t("الاهتمامات", "Interests")
    )
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp)) {
        Text(s.t("إنشاء حساب", "Create account"), style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Spacer(Modifier.height(8.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(6.dp)) {
            steps.forEachIndexed { i, label ->
                FilterChip(selected = s.signUpStep == i, onClick = { vm.update { it.copy(signUpStep = i) } },
                    label = { Text(label) })
            }
        }
        Spacer(Modifier.height(20.dp))
        when (s.signUpStep) {
            0 -> {
                Field(s.t("الاسم", "Name"), s.name) { v -> vm.update { it.copy(name = v) } }
                OutlinedTextField(s.email, { v -> vm.update { it.copy(email = v.trim()) } },
                    label = { Text(s.t("البريد الإلكتروني", "Email")) }, modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email))
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(s.password, { v -> vm.update { it.copy(password = v) } },
                    label = { Text(s.t("كلمة المرور (6 أحرف على الأقل)", "Password (6+ characters)")) },
                    modifier = Modifier.fillMaxWidth(), singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    visualTransformation = PasswordVisualTransformation())
                Spacer(Modifier.height(12.dp))
                OutlinedTextField(s.confirmPassword, { v -> vm.update { it.copy(confirmPassword = v) } },
                    label = { Text(s.t("تأكيد كلمة المرور", "Confirm password")) },
                    modifier = Modifier.fillMaxWidth(), singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    visualTransformation = PasswordVisualTransformation())
                Spacer(Modifier.height(8.dp))
                Text(s.t("التسجيل بالإيميل فقط • نسخة تجريبية محلية، لا حساب حقيقي بعد",
                    "Email registration only • Local demo, no real account yet"),
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(12.dp))
                Field(s.t("العمر (18+)", "Age (18+)"), s.age) { v -> vm.update { it.copy(age = v.filter { c -> c.isDigit() }) } }
            }
            1 -> {
                Text(s.t("الدولة", "Country"), fontWeight = FontWeight.Bold)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    DemoRepository.countries.drop(1).forEach { c ->
                        FilterChip(selected = s.country == c, onClick = { vm.update { it.copy(country = c) } }, label = { Text(c) })
                    }
                }
                Spacer(Modifier.height(12.dp))
                Field(s.t("العمل", "Job"), s.job) { v -> vm.update { it.copy(job = v) } }
                Field(s.t("نبذة عني", "About me"), s.bio) { v -> vm.update { it.copy(bio = v) } }
            }
            2 -> {
                Field(s.t("عمر الشريك المطلوب", "Partner age range"), s.partnerAge) { v -> vm.update { it.copy(partnerAge = v) } }
                Text(s.t("دولة الشريك", "Partner country"), fontWeight = FontWeight.Bold)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    DemoRepository.countries.forEach { c ->
                        FilterChip(selected = s.partnerCountry == c,
                            onClick = { vm.update { it.copy(partnerCountry = c) } }, label = { Text(c) })
                    }
                }
                Spacer(Modifier.height(12.dp))
                Text(s.t("القيم المهمة لي", "My values"), fontWeight = FontWeight.Bold)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    DemoRepository.allValues.forEach { v ->
                        FilterChip(selected = v in s.myValues, onClick = {
                            vm.update { it.copy(myValues = if (v in it.myValues) it.myValues - v else it.myValues + v) }
                        }, label = { Text(v) })
                    }
                }
            }
            else -> {
                Text(s.t("اختر اهتماماتك", "Pick your interests"), fontWeight = FontWeight.Bold)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    DemoRepository.allInterests.forEach { v ->
                        FilterChip(selected = v in s.myInterests, onClick = {
                            vm.update { it.copy(myInterests = if (v in it.myInterests) it.myInterests - v else it.myInterests + v) }
                        }, label = { Text(v) })
                    }
                }
            }
        }
        Spacer(Modifier.height(24.dp))
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            if (s.signUpStep > 0) OutlinedButton(
                onClick = { vm.update { it.copy(signUpStep = it.signUpStep - 1) } },
                Modifier.weight(1f).height(52.dp)) { Text(s.t("السابق", "Back")) }
            Button(onClick = {
                if (s.signUpStep < 3) {
                    val basicError = when {
                        s.name.isBlank() -> s.t("أدخل الاسم", "Enter your name")
                        !isValidEmail(s.email) -> s.t("أدخل بريداً إلكترونياً صحيحاً", "Enter a valid email address")
                        s.password.length < 6 -> s.t("كلمة المرور 6 أحرف على الأقل", "Password must be 6+ characters")
                        s.password != s.confirmPassword -> s.t("كلمتا المرور غير متطابقتين", "Passwords do not match")
                        (s.age.toIntOrNull() ?: 0) < 18 -> s.t("العمر لازم يكون 18 أو أكثر", "Age must be 18 or over")
                        else -> null
                    }
                    if (s.signUpStep == 0 && basicError != null) vm.toast(basicError)
                    else vm.update { it.copy(email = it.email.trim().lowercase(), signUpStep = it.signUpStep + 1) }
                } else if (basicError != null) {
                    vm.update { it.copy(signUpStep = 0) }; vm.toast(basicError)
                } else vm.finishSignUp(s.arabic)
            }, Modifier.weight(1f).height(52.dp)) {
                Text(if (s.signUpStep < 3) s.t("التالي", "Next") else s.t("ابدأ الاكتشاف 💛", "Start discovering 💛"))
            }
        }
        TextButton(onClick = { vm.go(Screen.Welcome) }) { Text(s.t("إلغاء", "Cancel")) }
    }
}

@Composable
private fun Field(label: String, value: String, onChange: (String) -> Unit) {
    OutlinedTextField(value, onChange, label = { Text(label) },
        modifier = Modifier.fillMaxWidth(), singleLine = true)
    Spacer(Modifier.height(12.dp))
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ProfileCard(vm: EvoriiViewModel, s: UiState, p: Profile, showActions: Boolean = true) {
    Card(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)) {
        Column(Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(Modifier.size(64.dp).clip(CircleShape)
                    .background(Brush.linearGradient(listOf(Violet, Champagne))),
                    contentAlignment = Alignment.Center) {
                    Text(p.name.take(1), fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
                Spacer(Modifier.size(14.dp))
                Column(Modifier.weight(1f)) {
                    Text("${p.name}، ${p.age}" + if (p.verified) "  ✓" else "",
                        style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                    Text(
                        if (s.arabic) "${p.cityAr}، ${p.countryAr} • ${p.jobAr}"
                        else "${p.cityEn}, ${p.countryEn} • ${p.jobEn}",
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("${vm.score(p)}%", fontWeight = FontWeight.Bold, color = Champagne, fontSize = 20.sp)
                    Text(s.t("توافق", "match"), fontSize = 12.sp)
                }
            }
            Spacer(Modifier.height(10.dp))
            Text(if (s.arabic) p.bioAr else p.bioEn)
            Spacer(Modifier.height(10.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                (p.interests + p.values).forEach { tag ->
                    FilterChip(selected = tag in s.myInterests || tag in s.myValues,
                        onClick = { }, label = { Text(tag) })
                }
            }
            if (showActions) {
                Spacer(Modifier.height(12.dp))
                Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = { vm.pass(p) }, Modifier.weight(1f)) { Text(s.t("تخطي", "Pass")) }
                    Button(onClick = { vm.like(p, s.arabic) }, Modifier.weight(1f)) {
                        Text(if (p.id in s.liked) s.t("أُرسل ♥", "Sent ♥") else s.t("اهتمام ♥", "Interest ♥"))
                    }
                }
                Row(Modifier.fillMaxWidth()) {
                    TextButton(onClick = { vm.report(p, s.arabic) }) { Text(s.t("بلاغ", "Report")) }
                    TextButton(onClick = { vm.block(p, s.arabic) }) { Text(s.t("حظر", "Block")) }
                    if (p in vm.mutual()) TextButton(onClick = { vm.openChat(p) }) {
                        Text(s.t("محادثة ✉", "Chat ✉"))
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun DiscoverScreen(vm: EvoriiViewModel, s: UiState) {
    val list = vm.visibleProfiles()
    LazyColumn(Modifier.fillMaxSize()) {
        item {
            TopBar(vm, s, s.t("اكتشف", "Discover"))
            Column(Modifier.padding(horizontal = 16.dp)) {
                Text(s.t("الدولة", "Country"), fontWeight = FontWeight.Bold)
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    DemoRepository.countries.forEach { c ->
                        FilterChip(selected = s.filterCountry == c,
                            onClick = { vm.update { it.copy(filterCountry = c) } }, label = { Text(c) })
                    }
                }
                Spacer(Modifier.height(8.dp))
                Text(s.t("حتى عمر ${s.maxAge.toInt()}", "Up to age ${s.maxAge.toInt()}"), fontWeight = FontWeight.Bold)
                Slider(value = s.maxAge, onValueChange = { v -> vm.update { it.copy(maxAge = v) } },
                    valueRange = 18f..60f)
                if (s.passed.isNotEmpty()) TextButton(onClick = { vm.update { it.copy(passed = emptySet()) } }) {
                    Text(s.t("إظهار المتخطّين مجدداً", "Show passed again"))
                }
            }
        }
        if (list.isEmpty()) item {
            Text(s.t("لا ملفات مطابقة — وسّع الفلاتر", "No matching profiles — widen filters"),
                Modifier.padding(24.dp), textAlign = TextAlign.Center)
        }
        items(list, key = { it.id }) { p -> ProfileCard(vm, s, p) }
        item { Spacer(Modifier.height(16.dp)) }
    }
}

@Composable
fun RecommendationsScreen(vm: EvoriiViewModel, s: UiState) {
    LazyColumn(Modifier.fillMaxSize()) {
        item {
            TopBar(vm, s, s.t("ترشيحات التوافق", "Compatibility picks"))
            Text(s.t("مرتبة حسب اهتماماتك وقيمك المشتركة", "Ranked by shared interests and values"),
                Modifier.padding(horizontal = 16.dp), color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        items(vm.recommendations(), key = { it.id }) { p -> ProfileCard(vm, s, p) }
        item { Spacer(Modifier.height(16.dp)) }
    }
}

@Composable
fun InterestsScreen(vm: EvoriiViewModel, s: UiState) {
    val mutual = vm.mutual()
    val sent = vm.profiles.filter { it.id in s.liked && it.id !in s.blocked }
    LazyColumn(Modifier.fillMaxSize()) {
        item {
            TopBar(vm, s, s.t("الاهتمامات", "Interests"))
            Text(s.t("اهتمام متبادل 💛 (${mutual.size})", "Mutual interest 💛 (${mutual.size})"),
                Modifier.padding(16.dp), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            if (mutual.isEmpty()) Text(
                s.t("عندما يعجب الطرفان ببعضهما تفتح المحادثة هنا.",
                    "When both sides like each other, chat opens here."),
                Modifier.padding(horizontal = 16.dp))
        }
        items(mutual, key = { it.id }) { p -> ProfileCard(vm, s, p) }
        item {
            Text(s.t("أرسلت اهتماماً (${sent.size})", "Interests sent (${sent.size})"),
                Modifier.padding(16.dp), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
        }
        items(sent, key = { "s" + it.id }) { p -> ProfileCard(vm, s, p) }
        item { Spacer(Modifier.height(16.dp)) }
    }
}

@Composable
fun ChatsScreen(vm: EvoriiViewModel, s: UiState) {
    val mutual = vm.mutual()
    LazyColumn(Modifier.fillMaxSize()) {
        item { TopBar(vm, s, s.t("المحادثات", "Chats")) }
        if (mutual.isEmpty()) item {
            Text(s.t("لا محادثات بعد — التواصل يبدأ بعد اهتمام متبادل، حمايةً لخصوصيتك.",
                "No chats yet — messaging starts after mutual interest, to protect your privacy."),
                Modifier.padding(24.dp))
        }
        items(mutual, key = { it.id }) { p ->
            val last = s.chats[p.id]?.lastOrNull()?.text
            Card(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp)
                .clickable { vm.openChat(p) }, shape = RoundedCornerShape(20.dp)) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.size(52.dp).clip(CircleShape)
                        .background(Brush.linearGradient(listOf(Violet, Champagne))),
                        contentAlignment = Alignment.Center) {
                        Text(p.name.take(1), fontWeight = FontWeight.Bold, color = Color.White, fontSize = 22.sp)
                    }
                    Spacer(Modifier.size(12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(p.name, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                        Text(last ?: s.t("ابدأ محادثة محترمة…", "Start a respectful chat…"),
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    Text("✉")
                }
            }
        }
    }
}

@Composable
fun ChatScreen(vm: EvoriiViewModel, s: UiState) {
    val p = vm.profiles.firstOrNull { it.id == s.activeChat }
    var draft by remember { mutableStateOf("") }
    Column(Modifier.fillMaxSize()) {
        Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = { vm.go(Screen.Chats) }) { Text("←") }
            Text(p?.name ?: "", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f))
            if (s.waliMode) Text(s.t("وضع الولي مفعّل", "Guardian mode on"), color = Champagne)
            if (p != null) TextButton(onClick = { vm.block(p, s.arabic); vm.go(Screen.Chats) }) {
                Text(s.t("حظر", "Block"))
            }
        }
        LazyColumn(Modifier.weight(1f).padding(horizontal = 16.dp)) {
            items(s.chats[p?.id].orEmpty()) { m ->
                Row(Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    horizontalArrangement = if (m.fromMe) Arrangement.End else Arrangement.Start) {
                    Box(Modifier.clip(RoundedCornerShape(18.dp))
                        .background(if (m.fromMe) Champagne else MaterialTheme.colorScheme.surfaceVariant)
                        .padding(horizontal = 14.dp, vertical = 10.dp)) {
                        Text(m.text, color = if (m.fromMe) Navy else MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
        Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            OutlinedTextField(draft, { draft = it },
                placeholder = { Text(s.t("اكتب رسالة محترمة…", "Write a respectful message…")) },
                modifier = Modifier.weight(1f))
            Spacer(Modifier.size(8.dp))
            Button(onClick = { vm.sendMessage(draft); draft = "" }) { Text(s.t("إرسال", "Send")) }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MyProfileScreen(vm: EvoriiViewModel, s: UiState) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(bottom = 24.dp)) {
        TopBar(vm, s, s.t("ملفي", "My profile"))
        Column(Modifier.padding(horizontal = 16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Box(Modifier.size(88.dp).clip(CircleShape).background(Champagne),
                contentAlignment = Alignment.Center) {
                Text(s.name.trim().firstOrNull()?.uppercase() ?: "E",
                    fontSize = 36.sp, fontWeight = FontWeight.Bold, color = Navy)
            }
            Spacer(Modifier.height(10.dp))
            Text(s.name.ifBlank { s.t("عضو EVORII", "EVORII member") },
                style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("${s.country} • ${s.job.ifBlank { s.t("بدون عمل مذكور", "No job listed") }}",
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            if (s.bio.isNotBlank()) Text(s.bio, textAlign = TextAlign.Center)
            Spacer(Modifier.height(14.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                (s.myInterests + s.myValues).forEach { tag ->
                    FilterChip(selected = true, onClick = { }, label = { Text(tag) })
                }
            }
            Spacer(Modifier.height(20.dp))
            Button(onClick = { vm.go(Screen.SignUp) }, Modifier.fillMaxWidth().height(50.dp)) {
                Text(s.t("تعديل الملف ومواصفات الشريك", "Edit profile & partner specs"))
            }
            Spacer(Modifier.height(10.dp))
            OutlinedButton(onClick = { vm.go(Screen.Settings) }, Modifier.fillMaxWidth().height(50.dp)) {
                Text(s.t("الخصوصية والإعدادات", "Privacy & settings"))
            }
            Spacer(Modifier.height(10.dp))
            OutlinedButton(onClick = {
                vm.toast(s.t("التوثيق بالهوية يأتي مع Firebase في المرحلة التالية",
                    "ID verification arrives with Firebase in the next phase"))
            }, Modifier.fillMaxWidth().height(50.dp)) {
                Text(s.t("توثيق الحساب ✓", "Verify account ✓"))
            }
        }
    }
}

@Composable
fun SettingsScreen(vm: EvoriiViewModel, s: UiState) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(bottom = 24.dp)) {
        TopBar(vm, s, s.t("الإعدادات والخصوصية", "Settings & privacy"))
        Column(Modifier.padding(horizontal = 16.dp)) {
            SettingRow(s.t("اللغة: العربية", "Language: English"), s.arabic) { vm.toggleLang() }
            SettingRow(s.t("الوضع الليلي", "Dark mode"), s.dark) { vm.toggleDark() }
            SettingRow(s.t("تمويه صورتي حتى الاهتمام المتبادل", "Blur my photo until mutual interest"),
                s.blurPhoto) { vm.update { it.copy(blurPhoto = !it.blurPhoto) } }
            SettingRow(s.t("إخفاء حالة الاتصال", "Hide online status"), s.hideOnline) {
                vm.update { it.copy(hideOnline = !it.hideOnline) }
            }
            SettingRow(s.t("وضع الولي: إشراف عائلي على المحادثات", "Guardian mode: family-supervised chats"),
                s.waliMode) { vm.update { it.copy(waliMode = !it.waliMode) } }
            Spacer(Modifier.height(16.dp))
            Text(s.t("المحظورون: ${s.blocked.size} • البلاغات المرسلة: ${s.reported.size}",
                "Blocked: ${s.blocked.size} • Reports sent: ${s.reported.size}"))
            if (s.blocked.isNotEmpty()) TextButton(onClick = { vm.update { it.copy(blocked = emptySet()) } }) {
                Text(s.t("إلغاء كل الحظر", "Unblock all"))
            }
            Spacer(Modifier.height(20.dp))
            OutlinedButton(onClick = { vm.signOut() }, Modifier.fillMaxWidth().height(50.dp)) {
                Text(s.t("تسجيل الخروج", "Sign out"))
            }
            Spacer(Modifier.height(10.dp))
            TextButton(onClick = {
                vm.toast(s.t("حذف الحساب نهائياً سيتاح مع الحسابات الحقيقية",
                    "Permanent account deletion comes with real accounts"))
            }) { Text(s.t("حذف حسابي", "Delete my account"), color = MaterialTheme.colorScheme.error) }
        }
    }
}

@Composable
private fun SettingRow(label: String, checked: Boolean, onToggle: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(label, Modifier.weight(1f), style = MaterialTheme.typography.bodyLarge)
        Switch(checked = checked, onCheckedChange = { onToggle() })
    }
}

@Composable
fun NotificationsScreen(vm: EvoriiViewModel, s: UiState) {
    LazyColumn(Modifier.fillMaxSize()) {
        item {
            TopBar(vm, s, s.t("الإشعارات", "Notifications"))
            if (s.notifications.isNotEmpty()) TextButton(
                onClick = { vm.update { it.copy(notifications = emptyList()) } },
                modifier = Modifier.padding(horizontal = 16.dp)) {
                Text(s.t("مسح الكل", "Clear all"))
            }
        }
        if (s.notifications.isEmpty()) item {
            Text(s.t("لا إشعارات جديدة", "No new notifications"), Modifier.padding(24.dp))
        }
        items(s.notifications) { n ->
            Card(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
                shape = RoundedCornerShape(18.dp)) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text("🔔"); Spacer(Modifier.size(10.dp)); Text(n)
                }
            }
        }
    }
}
