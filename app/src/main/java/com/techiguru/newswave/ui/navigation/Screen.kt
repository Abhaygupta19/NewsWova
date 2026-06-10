package com.techiguru.newswave.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Register : Screen("register")
    object Home : Screen("home")
    object Categories : Screen("categories")
    object Details : Screen("details/{articleUrl}") {
        fun passUrl(url: String) = "details/${url}"
    }
    object Search : Screen("search")
    object Bookmarks : Screen("bookmarks")
    object Profile : Screen("profile")
}
