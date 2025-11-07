package com.kreggscode.norwegianalphabets

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.*
import androidx.core.view.WindowCompat
import com.kreggscode.norwegianalphabets.ui.navigation.NorwegianAlphabetsNavigation
import com.kreggscode.norwegianalphabets.ui.theme.NorwegianAlphabetsTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        WindowCompat.setDecorFitsSystemWindows(window, false)
        
        setContent {
            var isDarkMode by remember { mutableStateOf(isSystemInDarkTheme()) }
            
            NorwegianAlphabetsTheme(darkTheme = isDarkMode) {
                NorwegianAlphabetsNavigation(
                    isDarkMode = isDarkMode,
                    onToggleDarkMode = { isDarkMode = !isDarkMode }
                )
            }
        }
    }
}
