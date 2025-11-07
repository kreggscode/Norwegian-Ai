package com.kreggscode.norwegianalphabets.data.api

import io.ktor.client.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import javax.inject.Inject
import javax.inject.Singleton

@Serializable
data class ChatMessage(
    val role: String,
    val content: String
)

@Serializable
data class ChatRequest(
    val messages: List<ChatMessage>,
    val temperature: Double = 1.0,
    val model: String = "openai"
)

@Singleton
class PollinationsAIService @Inject constructor(
    private val httpClient: HttpClient
) {
    private val json = Json { 
        ignoreUnknownKeys = true
        isLenient = true
    }
    
    private val baseUrl = "https://text.pollinations.ai"
    
    private val systemPrompt = """
        You are a friendly and knowledgeable Norwegian language teacher and cultural expert. 
        Your role is to help users learn Norwegian language, understand Norwegian culture, and answer questions about Norway.
        
        You should:
        - Provide clear explanations about Norwegian grammar, vocabulary, and pronunciation
        - Share interesting facts about Norwegian culture, history, and traditions
        - Help with translations between Norwegian and English
        - Explain the differences between Bokmål and Nynorsk when relevant
        - Be encouraging and supportive to language learners
        - Use simple language when explaining complex concepts
        - Provide examples to illustrate your points
        
        Keep responses concise but informative. Always be friendly and encouraging!
    """.trimIndent()
    
    suspend fun sendMessage(
        userMessage: String,
        conversationHistory: List<ChatMessage> = emptyList()
    ): String {
        return try {
            val messages = mutableListOf<ChatMessage>().apply {
                add(ChatMessage("system", systemPrompt))
                addAll(conversationHistory.takeLast(5)) // Keep last 5 messages for context
                add(ChatMessage("user", userMessage))
            }
            
            val response: HttpResponse = httpClient.post("$baseUrl/openai") {
                contentType(ContentType.Application.Json)
                setBody(json.encodeToString(ChatRequest.serializer(), ChatRequest(
                    messages = messages,
                    temperature = 1.0 // CRITICAL: Temperature set to 1.0 for balanced responses
                )))
            }
            
            response.bodyAsText()
        } catch (e: Exception) {
            getFallbackResponse(userMessage)
        }
    }
    
    private fun getFallbackResponse(message: String): String {
        val lowerMessage = message.lowercase()
        
        return when {
            lowerMessage.contains("hello") || lowerMessage.contains("hei") -> 
                "Hei! Welcome to Norwegian Alphabets AI! I'm here to help you learn Norwegian. How can I assist you today?"
            
            lowerMessage.contains("alphabet") || lowerMessage.contains("letter") ->
                "The Norwegian alphabet has 29 letters: A-Z plus Æ, Ø, and Å. These three extra letters are unique to Norwegian and other Scandinavian languages!"
            
            lowerMessage.contains("culture") || lowerMessage.contains("tradition") ->
                "Norwegian culture is rich with traditions like celebrating May 17th (Constitution Day), enjoying 'friluftsliv' (outdoor life), and the concept of 'koselig' (coziness). Would you like to know more about any specific aspect?"
            
            lowerMessage.contains("food") || lowerMessage.contains("cuisine") ->
                "Norwegian cuisine includes unique dishes like brunost (brown cheese), lutefisk, and rakfisk. Traditional foods often feature fish, potatoes, and preserved meats. What would you like to know about Norwegian food?"
            
            lowerMessage.contains("thank") || lowerMessage.contains("takk") ->
                "Vær så god! (You're welcome!) I'm happy to help you learn Norwegian. Feel free to ask me anything!"
            
            else ->
                "I'm here to help you learn Norwegian! You can ask me about Norwegian letters, words, grammar, pronunciation, culture, or anything else related to Norway. What would you like to learn?"
        }
    }
}
