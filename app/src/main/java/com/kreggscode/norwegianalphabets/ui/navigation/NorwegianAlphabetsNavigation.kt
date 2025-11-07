package com.kreggscode.norwegianalphabets.ui.navigation

import androidx.activity.compose.BackHandler
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.kreggscode.norwegianalphabets.ui.screens.*
import com.kreggscode.norwegianalphabets.ui.theme.*

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun NorwegianAlphabetsNavigation(
    isDarkMode: Boolean,
    onToggleDarkMode: () -> Unit
) {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    
    // BackHandler to navigate to home from any screen
    BackHandler(enabled = currentRoute != Screen.Home.route) {
        navController.navigate(Screen.Home.route) {
            popUpTo(Screen.Home.route) { inclusive = true }
        }
    }
    
    Scaffold(
        bottomBar = {
            // Hide navigation bar on Chat screen
            if (currentRoute != Screen.Chat.route) {
                FloatingNavigationBar(
                    currentRoute = currentRoute,
                    onNavigate = { route ->
                        navController.navigate(route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    isDarkMode = isDarkMode
                )
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = Screen.Home.route,
            modifier = Modifier.fillMaxSize()
        ) {
            composable(
                route = Screen.Home.route,
                enterTransition = { slideInHorizontally(initialOffsetX = { 1000 }) + fadeIn(tween(400)) },
                exitTransition = { slideOutHorizontally(targetOffsetX = { -1000 }) + fadeOut(tween(400)) }
            ) {
                HomeScreen(
                    paddingValues = paddingValues,
                    isDarkMode = isDarkMode,
                    onToggleDarkMode = onToggleDarkMode,
                    onNavigate = { route -> navController.navigate(route) }
                )
            }
            
            composable(
                route = Screen.Alphabets.route,
                enterTransition = { slideInHorizontally(initialOffsetX = { 1000 }) + fadeIn(tween(400)) },
                exitTransition = { slideOutHorizontally(targetOffsetX = { -1000 }) + fadeOut(tween(400)) }
            ) {
                AlphabetsScreen(
                    paddingValues = paddingValues,
                    isDarkMode = isDarkMode
                )
            }
            
            composable(
                route = Screen.Scanner.route,
                enterTransition = { slideInHorizontally(initialOffsetX = { 1000 }) + fadeIn(tween(400)) },
                exitTransition = { slideOutHorizontally(targetOffsetX = { -1000 }) + fadeOut(tween(400)) }
            ) {
                ScannerScreen(
                    paddingValues = paddingValues,
                    isDarkMode = isDarkMode
                )
            }
            
            composable(
                route = Screen.Chat.route,
                enterTransition = { slideInHorizontally(initialOffsetX = { 1000 }) + fadeIn(tween(400)) },
                exitTransition = { slideOutHorizontally(targetOffsetX = { -1000 }) + fadeOut(tween(400)) }
            ) {
                ChatScreen(
                    isDarkMode = isDarkMode
                )
            }
            
            composable(
                route = Screen.Culture.route,
                enterTransition = { slideInHorizontally(initialOffsetX = { 1000 }) + fadeIn(tween(400)) },
                exitTransition = { slideOutHorizontally(targetOffsetX = { -1000 }) + fadeOut(tween(400)) }
            ) {
                CultureScreen(
                    paddingValues = paddingValues,
                    isDarkMode = isDarkMode
                )
            }
        }
    }
}

@Composable
fun FloatingNavigationBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    isDarkMode: Boolean
) {
    val backgroundColor = if (isDarkMode) GlassDark else GlassLight
    val borderColor = if (isDarkMode) Color.White.copy(alpha = 0.1f) else Color.White.copy(alpha = 0.3f)
    
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(70.dp)
                .clip(RoundedCornerShape(35.dp))
                .background(backgroundColor)
                .border(
                    width = 1.dp,
                    color = borderColor,
                    shape = RoundedCornerShape(35.dp)
                )
                .padding(horizontal = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            NavigationItem(
                icon = Icons.Default.Home,
                label = "Home",
                isSelected = currentRoute == Screen.Home.route,
                onClick = { onNavigate(Screen.Home.route) },
                isDarkMode = isDarkMode
            )
            NavigationItem(
                icon = Icons.Default.Abc,
                label = "Alphabets",
                isSelected = currentRoute == Screen.Alphabets.route,
                onClick = { onNavigate(Screen.Alphabets.route) },
                isDarkMode = isDarkMode
            )
            NavigationItem(
                icon = Icons.Default.CameraAlt,
                label = "Scanner",
                isSelected = currentRoute == Screen.Scanner.route,
                onClick = { onNavigate(Screen.Scanner.route) },
                isDarkMode = isDarkMode
            )
            NavigationItem(
                icon = Icons.Default.Chat,
                label = "AI Chat",
                isSelected = currentRoute == Screen.Chat.route,
                onClick = { onNavigate(Screen.Chat.route) },
                isDarkMode = isDarkMode
            )
            NavigationItem(
                icon = Icons.Default.Public,
                label = "Culture",
                isSelected = currentRoute == Screen.Culture.route,
                onClick = { onNavigate(Screen.Culture.route) },
                isDarkMode = isDarkMode
            )
        }
    }
}

@Composable
fun NavigationItem(
    icon: ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    isDarkMode: Boolean
) {
    val gradientBrush = Brush.linearGradient(
        colors = listOf(NorwegianBlue, NordicSkyDark, AuroraGreen)
    )
    
    val iconColor = if (isSelected) Color.White else {
        if (isDarkMode) TextSecondaryDark else TextSecondaryLight
    }
    
    Column(
        modifier = Modifier
            .clip(CircleShape)
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            ) { onClick() }
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape)
                .then(
                    if (isSelected) {
                        Modifier.background(gradientBrush)
                    } else {
                        Modifier
                    }
                ),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = iconColor,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}
