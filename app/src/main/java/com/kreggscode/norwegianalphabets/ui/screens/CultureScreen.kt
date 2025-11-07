package com.kreggscode.norwegianalphabets.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kreggscode.norwegianalphabets.data.model.*
import com.kreggscode.norwegianalphabets.ui.components.*
import com.kreggscode.norwegianalphabets.ui.theme.*

@Composable
fun CultureScreen(
    paddingValues: PaddingValues,
    isDarkMode: Boolean
) {
    val backgroundColor = if (isDarkMode) BackgroundDark else BackgroundLight
    var selectedCategory by remember { mutableStateOf("All") }
    
    val categories = listOf("All", "History", "Cuisine", "Traditions", "Nature", "Modern")
    
    val filteredItems = if (selectedCategory == "All") {
        NorwegianCulture.items
    } else {
        NorwegianCulture.items.filter { it.category == selectedCategory }
    }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(paddingValues)
    ) {
        // Header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            Column {
                Text(
                    text = "Norwegian Culture",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight
                )
                Text(
                    text = "Explore Norway's rich heritage",
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (isDarkMode) TextSecondaryDark else TextSecondaryLight
                )
            }
        }
        
        // Category Filter
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categories.take(3).forEach { category ->
                        CategoryChip(
                            category = category,
                            isSelected = selectedCategory == category,
                            onClick = { selectedCategory = category },
                            isDarkMode = isDarkMode
                        )
                    }
                }
            }
            
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categories.drop(3).forEach { category ->
                        CategoryChip(
                            category = category,
                            isSelected = selectedCategory == category,
                            onClick = { selectedCategory = category },
                            isDarkMode = isDarkMode
                        )
                    }
                }
            }
            
            // Culture Items
            items(filteredItems) { item ->
                CultureItemCard(
                    item = item,
                    isDarkMode = isDarkMode,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
            }
            
            item {
                Spacer(modifier = Modifier.height(80.dp))
            }
        }
    }
}

@Composable
fun CategoryChip(
    category: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    isDarkMode: Boolean
) {
    val backgroundColor = if (isSelected) {
        Brush.linearGradient(
            colors = listOf(NorwegianBlue, NordicSkyDark, AuroraGreen)
        )
    } else {
        Brush.linearGradient(
            colors = listOf(
                if (isDarkMode) GlassDark else GlassLight,
                if (isDarkMode) GlassDark else GlassLight
            )
        )
    }
    
    val textColor = if (isSelected) {
        Color.White
    } else {
        if (isDarkMode) TextPrimaryDark else TextPrimaryLight
    }
    
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(backgroundColor)
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = category,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            color = textColor
        )
    }
}

@Composable
fun CultureItemCard(
    item: CultureItem,
    isDarkMode: Boolean,
    modifier: Modifier = Modifier
) {
    val icon = when (item.category) {
        "History" -> Icons.Default.HistoryEdu
        "Cuisine" -> Icons.Default.Restaurant
        "Traditions" -> Icons.Default.Celebration
        "Nature" -> Icons.Default.Landscape
        "Modern" -> Icons.Default.Business
        else -> Icons.Default.Info
    }
    
    PremiumCard(
        isDarkMode = isDarkMode,
        modifier = modifier
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(
                        Brush.linearGradient(
                            colors = listOf(NorwegianBlue, NordicSkyDark, AuroraGreen)
                        )
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = item.category,
                    tint = Color.White,
                    modifier = Modifier.size(28.dp)
                )
            }
            
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.category,
                    style = MaterialTheme.typography.labelSmall,
                    color = AuroraGreen
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = item.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (isDarkMode) TextSecondaryDark else TextSecondaryLight
                )
            }
        }
    }
}
