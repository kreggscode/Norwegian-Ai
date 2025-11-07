package com.kreggscode.norwegianalphabets.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kreggscode.norwegianalphabets.ui.components.*
import com.kreggscode.norwegianalphabets.ui.navigation.Screen
import com.kreggscode.norwegianalphabets.ui.theme.*

data class QuickAction(
    val title: String,
    val icon: ImageVector,
    val route: String
)

@Composable
fun HomeScreen(
    paddingValues: PaddingValues,
    isDarkMode: Boolean,
    onToggleDarkMode: () -> Unit,
    onNavigate: (String) -> Unit
) {
    val backgroundColor = if (isDarkMode) BackgroundDark else BackgroundLight
    
    val quickActions = listOf(
        QuickAction("Norwegian Alphabets", Icons.Default.Abc, Screen.Alphabets.route),
        QuickAction("Common Words", Icons.Default.Book, Screen.Alphabets.route),
        QuickAction("Norwegian Verbs", Icons.Default.Translate, Screen.Alphabets.route),
        QuickAction("Useful Phrases", Icons.Default.Chat, Screen.Alphabets.route),
        QuickAction("Norwegian History", Icons.Default.HistoryEdu, Screen.Culture.route),
        QuickAction("Norwegian Cuisine", Icons.Default.Restaurant, Screen.Culture.route)
    )
    
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(paddingValues)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Header with title and dark mode toggle
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "Norwegian Alphabets AI",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight
                    )
                    Text(
                        text = "Learn Norwegian with AI",
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (isDarkMode) TextSecondaryDark else TextSecondaryLight
                    )
                }
                
                IconButton(
                    onClick = onToggleDarkMode,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(NorwegianBlue, NordicSkyDark, AuroraGreen)
                            )
                        )
                ) {
                    Icon(
                        imageVector = if (isDarkMode) Icons.Default.LightMode else Icons.Default.DarkMode,
                        contentDescription = "Toggle Dark Mode",
                        tint = Color.White
                    )
                }
            }
        }
        
        // Stats Cards
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                StatCard(
                    modifier = Modifier.weight(1f),
                    title = "Letters",
                    value = "29",
                    icon = Icons.Default.Abc,
                    isDarkMode = isDarkMode
                )
                StatCard(
                    modifier = Modifier.weight(1f),
                    title = "Words",
                    value = "50+",
                    icon = Icons.Default.Book,
                    isDarkMode = isDarkMode
                )
                StatCard(
                    modifier = Modifier.weight(1f),
                    title = "Verbs",
                    value = "20+",
                    icon = Icons.Default.Translate,
                    isDarkMode = isDarkMode
                )
            }
        }
        
        // Quick Scan Button
        item {
            AnimatedGradientButton(
                text = "Quick Scan",
                onClick = { onNavigate(Screen.Scanner.route) },
                icon = {
                    PulsingIcon(
                        icon = Icons.Default.CameraAlt,
                        contentDescription = "Scan",
                        size = 40.dp,
                        iconSize = 20.dp
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
        
        // AI Chat Button
        item {
            AnimatedGradientButton(
                text = "Chat with AI Teacher",
                onClick = { onNavigate(Screen.Chat.route) },
                icon = {
                    PulsingIcon(
                        icon = Icons.Default.Psychology,
                        contentDescription = "AI Chat",
                        size = 40.dp,
                        iconSize = 20.dp
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
        
        // Quick Actions Section
        item {
            Text(
                text = "Quick Actions",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight,
                modifier = Modifier.padding(vertical = 8.dp)
            )
        }
        
        // Quick Actions Grid
        item {
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.height(400.dp)
            ) {
                items(quickActions) { action ->
                    QuickActionCard(
                        action = action,
                        isDarkMode = isDarkMode,
                        onClick = { onNavigate(action.route) }
                    )
                }
            }
        }
        
        // About Section
        item {
            PremiumCard(
                isDarkMode = isDarkMode,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = "Info",
                        tint = NorwegianBlue,
                        modifier = Modifier.size(40.dp)
                    )
                    Column {
                        Text(
                            text = "About Norwegian",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Norwegian is a North Germanic language spoken by about 5 million people, primarily in Norway.",
                            style = MaterialTheme.typography.bodySmall,
                            color = if (isDarkMode) TextSecondaryDark else TextSecondaryLight
                        )
                    }
                }
            }
        }
        
        // Add bottom spacing for navigation bar
        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
fun StatCard(
    modifier: Modifier = Modifier,
    title: String,
    value: String,
    icon: ImageVector,
    isDarkMode: Boolean
) {
    GlassmorphicCard(
        modifier = modifier,
        isDarkMode = isDarkMode
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = title,
                tint = NorwegianBlue,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight
            )
            Text(
                text = title,
                style = MaterialTheme.typography.bodySmall,
                color = if (isDarkMode) TextSecondaryDark else TextSecondaryLight
            )
        }
    }
}

@Composable
fun QuickActionCard(
    action: QuickAction,
    isDarkMode: Boolean,
    onClick: () -> Unit
) {
    GlassmorphicCard(
        isDarkMode = isDarkMode,
        onClick = onClick,
        modifier = Modifier.height(120.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(NorwegianBlue, NordicSkyDark, AuroraGreen)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = action.icon,
                    contentDescription = action.title,
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = action.title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.SemiBold,
                color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight
            )
        }
    }
}
