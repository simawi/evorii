package com.moaz.evorii.presentation

import androidx.lifecycle.ViewModel
import com.moaz.evorii.data.DemoRepository
import com.moaz.evorii.domain.Compatibility
import com.moaz.evorii.domain.Message
import com.moaz.evorii.domain.Profile
import com.moaz.evorii.domain.Screen
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update

data class UiState(
    val screen: Screen = Screen.Welcome,
    val arabic: Boolean = true,
    val dark: Boolean = true,
    val signedIn: Boolean = false,
    // sign-up fields
    val name: String = "", val email: String = "", val password: String = "", val confirmPassword: String = "",
    val age: String = "", val country: String = "السودان", val job: String = "",
    val bio: String = "", val partnerAge: String = "22-32", val partnerCountry: String = "الكل",
    val myInterests: Set<String> = setOf("سفر", "تقنية"),
    val myValues: Set<String> = setOf("الأسرة", "الصدق"),
    val signUpStep: Int = 0,
    // discovery
    val filterCountry: String = "الكل", val maxAge: Float = 35f,
    val liked: Set<Int> = emptySet(), val passed: Set<Int> = emptySet(),
    val blocked: Set<Int> = emptySet(), val reported: Set<Int> = emptySet(),
    val chats: Map<Int, List<Message>> = emptyMap(),
    val activeChat: Int? = null,
    val notifications: List<String> = listOf(
        "سارة أبدت اهتماماً بملفك", "اكتمل ملفك بنسبة 80%", "ترشيح جديد متوافق معك اليوم"
    ),
    // privacy
    val blurPhoto: Boolean = false, val hideOnline: Boolean = false, val waliMode: Boolean = false,
    val message: String? = null
)

class EvoriiViewModel : ViewModel() {
    private val _state = MutableStateFlow(UiState())
    val state: StateFlow<UiState> = _state
    val profiles: List<Profile> = DemoRepository.profiles

    fun update(f: (UiState) -> UiState) = _state.update(f)
    fun go(s: Screen) = update { it.copy(screen = s, message = null) }
    fun toggleLang() = update { it.copy(arabic = !it.arabic) }
    fun toggleDark() = update { it.copy(dark = !it.dark) }
    fun toast(m: String) = update { it.copy(message = m) }

    fun score(p: Profile): Int = Compatibility.score(_state.value.myInterests, _state.value.myValues, p)

    fun visibleProfiles(): List<Profile> {
        val s = _state.value
        return profiles.filter {
            it.id !in s.blocked && it.id !in s.passed &&
                (s.filterCountry == "الكل" || it.countryAr == s.filterCountry) &&
                it.age <= s.maxAge.toInt()
        }
    }

    fun recommendations(): List<Profile> =
        profiles.filter { it.id !in _state.value.blocked }.sortedByDescending { score(it) }

    fun mutual(): List<Profile> =
        profiles.filter { it.id in _state.value.liked && it.likesYou && it.id !in _state.value.blocked }

    fun like(p: Profile, ar: Boolean) {
        update { it.copy(liked = it.liked + p.id) }
        if (p.likesYou) {
            update {
                it.copy(
                    notifications = listOf(
                        if (ar) "اهتمام متبادل مع ${p.name} — يمكنكما التواصل الآن"
                        else "Mutual interest with ${p.name} — you can chat now"
                    ) + it.notifications,
                    message = if (ar) "اهتمام متبادل مع ${p.name} 💛" else "Mutual interest with ${p.name} 💛"
                )
            }
        } else toast(if (ar) "أرسلت اهتمامك إلى ${p.name}" else "Interest sent to ${p.name}")
    }

    fun pass(p: Profile) = update { it.copy(passed = it.passed + p.id) }
    fun block(p: Profile, ar: Boolean) {
        update { it.copy(blocked = it.blocked + p.id, message = if (ar) "تم حظر ${p.name}" else "${p.name} blocked") }
    }
    fun report(p: Profile, ar: Boolean) {
        update { it.copy(reported = it.reported + p.id, message = if (ar) "تم إرسال البلاغ عن ${p.name} لفريق السلامة" else "Report about ${p.name} sent to safety team") }
    }

    fun openChat(p: Profile) = update { it.copy(activeChat = p.id, screen = Screen.Chat) }

    fun sendMessage(text: String) {
        val id = _state.value.activeChat ?: return
        if (text.isBlank()) return
        update {
            val old = it.chats[id].orEmpty()
            it.copy(chats = it.chats + (id to old + Message(true, text.trim())))
        }
        // Demo reply so the chat feels alive locally.
        val ar = _state.value.arabic
        update {
            val old = it.chats[id].orEmpty()
            it.copy(chats = it.chats + (id to old + Message(false,
                if (ar) "أهلاً بك، سعيدة بالتواصل الجاد عبر EVORII." else "Hello, happy to connect seriously via EVORII.")))
        }
    }

    fun finishSignUp(ar: Boolean) = update {
        it.copy(signedIn = true, screen = Screen.Discover,
            message = if (ar) "أهلاً بك في EVORII 💛" else "Welcome to EVORII 💛")
    }

    fun signOut() = update { it.copy(signedIn = false, screen = Screen.Welcome) }
}
