package com.techiguru.newswave.ui.screens.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techiguru.newswave.data.model.Article
import com.techiguru.newswave.data.repository.NewsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val repository: NewsRepository
) : ViewModel() {

    private val _searchResults = MutableStateFlow<List<Article>>(emptyList())
    val searchResults: StateFlow<List<Article>> = _searchResults

    fun searchNews(query: String) {
        viewModelScope.launch {
            try {
                val response = repository.searchNews(query, 1)
                _searchResults.value = response.results
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}
