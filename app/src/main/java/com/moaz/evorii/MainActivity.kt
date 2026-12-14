package com.moaz.evorii

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.viewmodel.compose.viewModel
import com.moaz.evorii.domain.Screen
import com.moaz.evorii.presentation.ChatsScreen
import com.moaz.evorii.presentation.ChatScreen
import com.moaz.evorii.presentation.DiscoverScreen
import com.moaz.evorii.presentation.EvoriiViewModel
import com.moaz.evorii.presentation.InterestsScreen
import com.moaz.evorii.presentation.MyProfileScreen
import com.moaz.evorii.presentation.NotificationsScreen
import com.moaz.evorii.presentation.RecommendationsScreen
import com.moaz.evorii.presentation.SettingsScreen
import com.moaz.evorii.presentation.SignInScreen
import com.moaz.evorii.presentation.SignUpScreen
import com.moaz.evorii.presentation.WelcomeScreen
import com.moaz.evorii.ui.EvoriiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { EvoriiApp() }
    }
}

@Composable
fun EvoriiApp(vm: EvoriiViewModel = viewModel()) {
    val s by vm.state.collectAsState()
    val snackbar = remember { SnackbarHostState() }
    LaunchedEffect(s.message) {
        s.message?.let { snackbar.showSnackbar(it); vm.update { st -> st.copy(message = null) } }
    }
    EvoriiTheme(dark = s.dark) {
        CompositionLocalProvider(
            LocalLayoutDirection provides if (s.arabic) LayoutDirection.Rtl else LayoutDirection.Ltr
        ) {
            Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
                val mainScreens = listOf(
                    Screen.Discover, Screen.Recommendations, Screen.Interests,
                    Screen.Chats, Screen.MyProfile
                )
                Scaffold(
                    snackbarHost = { SnackbarHost(snackbar) },
                    bottomBar = {
                        if (s.signedIn && s.screen in mainScreens + Screen.Settings + Screen.Notifications) {
                            NavigationBar {
                                val items = listOf(
                                    Screen.Discover to ("اكتشف" to "Discover"),
                                    Screen.Recommendations to ("ترشيحات" to "Matches"),
                                    Screen.Interests to ("اهتمامات" to "Interests"),
                                    Screen.Chats to ("محادثات" to "Chats"),
                                    Screen.MyProfile to ("ملفي" to "Profile")
                                )
                                items.forEach { (screen, label) ->
                                    NavigationBarItem(
                                        selected = s.screen == screen,
                                        onClick = { vm.go(screen) },
                                        icon = { Text(when (screen) {
                                            Screen.Discover -> "✦"; Screen.Recommendations -> "💛"
                                            Screen.Interests -> "♥"; Screen.Chats -> "✉"; else -> "◉"
                                        }) },
                                        label = { Text(if (s.arabic) label.first else label.second) }
                                    )
                                }
                            }
                        }
                    }
                ) { pad ->
                    Box(Modifier.padding(pad)) {
                        when (s.screen) {
                            Screen.Welcome -> WelcomeScreen(vm, s)
                            Screen.SignIn -> SignInScreen(vm, s)
                            Screen.SignUp -> SignUpScreen(vm, s)
                            Screen.Discover -> DiscoverScreen(vm, s)
                            Screen.Recommendations -> RecommendationsScreen(vm, s)
                            Screen.Interests -> InterestsScreen(vm, s)
                            Screen.Chats -> ChatsScreen(vm, s)
                            Screen.Chat -> ChatScreen(vm, s)
                            Screen.MyProfile -> MyProfileScreen(vm, s)
                            Screen.Settings -> SettingsScreen(vm, s)
                            Screen.Notifications -> NotificationsScreen(vm, s)
                        }
                    }
                }
            }
        }
    }
}
