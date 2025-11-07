package com.kreggscode.norwegianalphabets.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.kreggscode.norwegianalphabets.ui.components.*
import com.kreggscode.norwegianalphabets.ui.theme.*
import com.kreggscode.norwegianalphabets.viewmodel.ChatViewModel
import kotlinx.coroutines.launch

@Composable
fun ChatScreen(
    isDarkMode: Boolean,
    viewModel: ChatViewModel = hiltViewModel()
) {
    val backgroundColor = if (isDarkMode) BackgroundDark else BackgroundLight
    val messages by viewModel.messages.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    var messageText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()
    val keyboardController = LocalSoftwareKeyboardController.current
    
    // Auto-scroll to bottom when new messages arrive
    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.size - 1)
        }
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .windowInsetsPadding(WindowInsets.systemBars)
    ) {
        // Header
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = if (isDarkMode) SurfaceDark else SurfaceLight,
            tonalElevation = 4.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PulsingIcon(
                    icon = Icons.Default.Psychology,
                    contentDescription = "AI",
                    size = 48.dp,
                    iconSize = 24.dp
                )
                Column {
                    Text(
                        text = "Norwegian AI Teacher",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight
                    )
                    Text(
                        text = "Ask me anything about Norwegian!",
                        style = MaterialTheme.typography.bodySmall,
                        color = if (isDarkMode) TextSecondaryDark else TextSecondaryLight
                    )
                }
            }
        }
        
        // Messages List
        LazyColumn(
            state = listState,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(vertical = 20.dp)
        ) {
            items(messages) { message ->
                ChatMessageBubble(
                    message = message,
                    isDarkMode = isDarkMode
                )
            }
            
            if (isLoading) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Start
                    ) {
                        GlassmorphicCard(
                            isDarkMode = isDarkMode,
                            modifier = Modifier.widthIn(max = 280.dp)
                        ) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(20.dp),
                                    strokeWidth = 2.dp,
                                    color = NorwegianBlue
                                )
                                Text(
                                    text = "Thinking...",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (isDarkMode) TextSecondaryDark else TextSecondaryLight
                                )
                            }
                        }
                    }
                }
            }
        }
        
        // Input Area
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = if (isDarkMode) SurfaceDark else SurfaceLight,
            tonalElevation = 8.dp
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.Bottom
            ) {
                OutlinedTextField(
                    value = messageText,
                    onValueChange = { messageText = it },
                    modifier = Modifier.weight(1f),
                    placeholder = {
                        Text(
                            text = "Ask about Norwegian...",
                            color = if (isDarkMode) TextSecondaryDark else TextSecondaryLight
                        )
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = NorwegianBlue,
                        unfocusedBorderColor = if (isDarkMode) TextSecondaryDark else TextSecondaryLight,
                        focusedTextColor = if (isDarkMode) TextPrimaryDark else TextPrimaryLight,
                        unfocusedTextColor = if (isDarkMode) TextPrimaryDark else TextPrimaryLight
                    ),
                    shape = RoundedCornerShape(24.dp),
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                    keyboardActions = KeyboardActions(
                        onSend = {
                            if (messageText.isNotBlank()) {
                                viewModel.sendMessage(messageText)
                                messageText = ""
                                keyboardController?.hide()
                            }
                        }
                    ),
                    maxLines = 4
                )
                
                IconButton(
                    onClick = {
                        if (messageText.isNotBlank()) {
                            viewModel.sendMessage(messageText)
                            messageText = ""
                            keyboardController?.hide()
                            coroutineScope.launch {
                                listState.animateScrollToItem(messages.size)
                            }
                        }
                    },
                    modifier = Modifier
                        .size(56.dp)
                        .clip(RoundedCornerShape(28.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(NorwegianBlue, NordicSkyDark, AuroraGreen)
                            )
                        ),
                    enabled = messageText.isNotBlank() && !isLoading
                ) {
                    Icon(
                        imageVector = Icons.Default.Send,
                        contentDescription = "Send",
                        tint = Color.White
                    )
                }
            }
        }
    }
}

@Composable
fun ChatMessageBubble(
    message: com.kreggscode.norwegianalphabets.data.api.ChatMessage,
    isDarkMode: Boolean
) {
    val isUser = message.role == "user"
    
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
    ) {
        if (isUser) {
            Box(
                modifier = Modifier
                    .widthIn(max = 280.dp)
                    .clip(RoundedCornerShape(20.dp, 20.dp, 4.dp, 20.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(NorwegianBlue, NordicSkyDark, AuroraGreen)
                        )
                    )
                    .padding(16.dp)
            ) {
                Text(
                    text = message.content,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White
                )
            }
        } else {
            GlassmorphicCard(
                isDarkMode = isDarkMode,
                modifier = Modifier.widthIn(max = 280.dp)
            ) {
                Text(
                    text = message.content,
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight
                )
            }
        }
    }
}
