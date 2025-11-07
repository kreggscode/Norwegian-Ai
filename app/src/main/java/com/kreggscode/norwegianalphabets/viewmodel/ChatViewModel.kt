package com.kreggscode.norwegianalphabets.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.kreggscode.norwegianalphabets.data.api.ChatMessage
import com.kreggscode.norwegianalphabets.data.api.PollinationsAIService
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChatViewModel @Inject constructor(
    private val aiService: PollinationsAIService
) : ViewModel() {
    
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()
    
    init {
        // Welcome message
        _messages.value = listOf(
            ChatMessage(
                role = "assistant",
                content = "Hei! 👋 I'm your Norwegian AI teacher. I can help you learn Norwegian language, culture, grammar, and more. What would you like to know?"
            )
        )
    }
    
    fun sendMessage(content: String) {
        if (content.isBlank()) return
        
        // Add user message
        val userMessage = ChatMessage(role = "user", content = content)
        _messages.value = _messages.value + userMessage
        
        // Get AI response
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val response = aiService.sendMessage(
                    userMessage = content,
                    conversationHistory = _messages.value.takeLast(10)
                )
                
                val assistantMessage = ChatMessage(role = "assistant", content = response)
                _messages.value = _messages.value + assistantMessage
            } catch (e: Exception) {
                val errorMessage = ChatMessage(
                    role = "assistant",
                    content = "I apologize, but I'm having trouble connecting right now. Please try again in a moment. In the meantime, feel free to explore the other features of the app!"
                )
                _messages.value = _messages.value + errorMessage
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun clearMessages() {
        _messages.value = listOf(
            ChatMessage(
                role = "assistant",
                content = "Hei! 👋 I'm your Norwegian AI teacher. I can help you learn Norwegian language, culture, grammar, and more. What would you like to know?"
            )
        )
    }
}
