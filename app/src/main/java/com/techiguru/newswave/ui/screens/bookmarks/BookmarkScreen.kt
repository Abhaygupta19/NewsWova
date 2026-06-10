package com.techiguru.newswave.ui.screens.bookmarks

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.techiguru.newswave.ui.components.ArticleItem

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookmarkScreen(
    onArticleClick: (String) -> Unit,
    viewModel: BookmarkViewModel = hiltViewModel()
) {
    val articles by viewModel.savedArticles.collectAsState()

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(title = { Text("Bookmarks") })
        }
    ) { paddingValues ->
        if (articles.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text("No bookmarks yet")
            }
        } else {
            LazyColumn(modifier = Modifier.padding(paddingValues)) {
                items(articles) { article ->
                    ArticleItem(
                        article = article,
                        onArticleClick = { onArticleClick(it.link ?: "") }
                    )
                }
            }
        }
    }
}
