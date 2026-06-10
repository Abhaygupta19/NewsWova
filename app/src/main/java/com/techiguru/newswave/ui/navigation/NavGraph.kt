package com.techiguru.newswave.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.techiguru.newswave.ui.screens.SplashScreen
import com.techiguru.newswave.ui.screens.home.HomeScreen
import com.techiguru.newswave.ui.screens.details.ArticleDetailScreen
import com.techiguru.newswave.ui.screens.auth.LoginScreen
import com.techiguru.newswave.ui.screens.auth.RegisterScreen
import com.techiguru.newswave.ui.screens.search.SearchScreen
import com.techiguru.newswave.ui.screens.bookmarks.BookmarkScreen
import com.techiguru.newswave.ui.screens.profile.ProfileScreen
import com.techiguru.newswave.util.SessionManager
import java.net.URLEncoder
import java.net.URLDecoder
import java.nio.charset.StandardCharsets

@Composable
fun SetupNavGraph(navController: NavHostController, sessionManager: SessionManager) {
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {
        composable(route = Screen.Splash.route) {
            SplashScreen(
                sessionManager = sessionManager,
                onNavigateToHome = {
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = {
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        composable(route = Screen.Login.route) {
            LoginScreen(
                sessionManager = sessionManager,
                onLoginSuccess = { 
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                },
                onNavigateToRegister = { navController.navigate(Screen.Register.route) }
            )
        }
        composable(route = Screen.Register.route) {
            RegisterScreen(
                sessionManager = sessionManager,
                onRegisterSuccess = { 
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Register.route) { inclusive = true }
                    }
                },
                onNavigateToLogin = { navController.navigate(Screen.Login.route) }
            )
        }
        composable(route = Screen.Home.route) {
            HomeScreen(
                onArticleClick = { url ->
                    val encodedUrl = URLEncoder.encode(url, StandardCharsets.UTF_8.toString())
                    navController.navigate(Screen.Details.passUrl(encodedUrl))
                },
                onNavigateToSearch = { navController.navigate(Screen.Search.route) },
                onNavigateToBookmarks = { navController.navigate(Screen.Bookmarks.route) },
                onNavigateToProfile = { navController.navigate(Screen.Profile.route) }
            )
        }
        composable(route = Screen.Search.route) {
            SearchScreen(onArticleClick = { url ->
                val encodedUrl = URLEncoder.encode(url, StandardCharsets.UTF_8.toString())
                navController.navigate(Screen.Details.passUrl(encodedUrl))
            })
        }
        composable(route = Screen.Bookmarks.route) {
            BookmarkScreen(onArticleClick = { url ->
                val encodedUrl = URLEncoder.encode(url, StandardCharsets.UTF_8.toString())
                navController.navigate(Screen.Details.passUrl(encodedUrl))
            })
        }
        composable(route = Screen.Profile.route) {
            ProfileScreen(
                sessionManager = sessionManager,
                onLogout = {
                    sessionManager.setLoggedIn(false)
                    navController.navigate(Screen.Login.route) {
                        popUpTo(Screen.Home.route) { inclusive = true }
                    }
                }
            )
        }
        composable(route = Screen.Details.route) { backStackEntry ->
            val encodedUrl = backStackEntry.arguments?.getString("articleUrl") ?: ""
            val url = URLDecoder.decode(encodedUrl, StandardCharsets.UTF_8.toString())
            ArticleDetailScreen(url = url, onBackClick = { navController.popBackStack() })
        }
    }
}
