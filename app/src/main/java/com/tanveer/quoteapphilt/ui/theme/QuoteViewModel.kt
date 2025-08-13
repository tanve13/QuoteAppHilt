package com.tanveer.quoteapphilt.ui.theme

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.tanveer.quoteapphilt.data.QuoteRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class QuoteViewModel @Inject constructor(private val repository: QuoteRepository) : ViewModel() {
    var quote by mutableStateOf("Click the button to get a quote")
    fun getQoute() {
        quote = repository.getRandomQuotes()
    }


}