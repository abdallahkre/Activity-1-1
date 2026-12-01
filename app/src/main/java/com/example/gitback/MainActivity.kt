package com.example.gitback

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gitback.screens.FinishScreen
import com.example.gitback.screens.LoginScreen
import com.example.gitback.screens.MainScreen
import com.example.gitback.screens.SplashScreen
import com.example.gitback.ui.theme.GitbackTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GitbackTheme {
                AppNavigation()
            }
        }
    }
}

// دالة التنقل الرئيسية بين شاشات التطبيق باستخدام NavHost و NavController
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        // شاشة البداية
        composable(route = "splash") {
            SplashScreen(navController = navController)
        }
        // شاشة تسجيل الدخول
        composable(route = "login") {
            LoginScreen(navController = navController)
        }
        // شاشة النهاية
        composable(route = "finish") {
            FinishScreen(navController = navController)
        }
        // الشاشة الرئيسية
        composable(route = "main") {
            MainScreen()
        }
    }
}
