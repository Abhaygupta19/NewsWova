package com.techiguru.newswave.ui.screens.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techiguru.newswave.data.model.Article
import com.techiguru.newswave.data.repository.NewsRepository
import com.techiguru.newswave.util.LocationHelper
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: NewsRepository,
    private val locationHelper: LocationHelper
) : ViewModel() {

    private val _articles = MutableStateFlow<List<Article>>(emptyList())
    val articles: StateFlow<List<Article>> = _articles

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private var currentCountry: String? = null

    init {
        fetchInitialNews()
    }

    private fun fetchInitialNews() {
        viewModelScope.launch {
            _isLoading.value = true
            currentCountry = locationHelper.getCountryCode()
            getTopHeadlines()
        }
    }

    fun getTopHeadlines(category: String? = null) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = repository.getTopHeadlines(
                    category = category,
                    country = currentCountry,
                    page = 1
                )
                _articles.value = response.results
            } catch (e: Exception) {
                // Handle error
            } finally {
                _isLoading.value = false
            }
        }
    }
}
