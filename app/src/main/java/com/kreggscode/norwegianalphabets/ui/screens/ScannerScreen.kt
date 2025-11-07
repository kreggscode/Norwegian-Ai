package com.kreggscode.norwegianalphabets.ui.screens

import android.Manifest
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.kreggscode.norwegianalphabets.ui.components.*
import com.kreggscode.norwegianalphabets.ui.theme.*

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun ScannerScreen(
    paddingValues: PaddingValues,
    isDarkMode: Boolean
) {
    val backgroundColor = if (isDarkMode) BackgroundDark else BackgroundLight
    val cameraPermissionState = rememberPermissionState(Manifest.permission.CAMERA)
    var scannedText by remember { mutableStateOf("") }
    var isScanning by remember { mutableStateOf(false) }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundColor)
            .padding(paddingValues)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        // Header
        Text(
            text = "Object Scanner",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight
        )
        
        Text(
            text = "Scan objects to learn their Norwegian names",
            style = MaterialTheme.typography.bodyMedium,
            color = if (isDarkMode) TextSecondaryDark else TextSecondaryLight
        )
        
        // Camera Preview Placeholder
        PremiumCard(
            isDarkMode = isDarkMode,
            modifier = Modifier
                .fillMaxWidth()
                .height(400.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                if (cameraPermissionState.status.isGranted) {
                    PulsingIcon(
                        icon = Icons.Default.CameraAlt,
                        contentDescription = "Camera",
                        size = 80.dp,
                        iconSize = 40.dp
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = if (isScanning) "Scanning..." else "Point camera at an object",
                        style = MaterialTheme.typography.titleMedium,
                        color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "ML Kit will detect and translate to Norwegian",
                        style = MaterialTheme.typography.bodySmall,
                        color = if (isDarkMode) TextSecondaryDark else TextSecondaryLight,
                        textAlign = TextAlign.Center
                    )
                } else {
                    Icon(
                        imageVector = Icons.Default.CameraAlt,
                        contentDescription = "Camera",
                        modifier = Modifier.size(80.dp),
                        tint = if (isDarkMode) TextSecondaryDark else TextSecondaryLight
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "Camera permission required",
                        style = MaterialTheme.typography.titleMedium,
                        color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
        
        // Action Buttons
        if (cameraPermissionState.status.isGranted) {
            AnimatedGradientButton(
                text = if (isScanning) "Stop Scanning" else "Start Scanning",
                onClick = { isScanning = !isScanning },
                icon = {
                    Icon(
                        imageVector = if (isScanning) Icons.Default.Stop else Icons.Default.PlayArrow,
                        contentDescription = null,
                        tint = Color.White
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )
        } else {
            AnimatedGradientButton(
                text = "Grant Camera Permission",
                onClick = { cameraPermissionState.launchPermissionRequest() },
                icon = {
                    Icon(
                        imageVector = Icons.Default.CameraAlt,
                        contentDescription = null,
                        tint = Color.White
                    )
                },
                modifier = Modifier.fillMaxWidth()
            )
        }
        
        // Results Section
        if (scannedText.isNotEmpty()) {
            GlassmorphicCard(isDarkMode = isDarkMode) {
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Translate,
                            contentDescription = "Translation",
                            tint = NorwegianBlue,
                            modifier = Modifier.size(32.dp)
                        )
                        Text(
                            text = "Detected Object",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight
                        )
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = scannedText,
                        style = MaterialTheme.typography.bodyLarge,
                        color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight
                    )
                }
            }
        }
        
        // Info Card
        GlassmorphicCard(isDarkMode = isDarkMode) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = "Info",
                    tint = AuroraGreen,
                    modifier = Modifier.size(32.dp)
                )
                Column {
                    Text(
                        text = "How it works",
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Point your camera at any object. ML Kit will detect it and provide the Norwegian translation with pronunciation.",
                        style = MaterialTheme.typography.bodySmall,
                        color = if (isDarkMode) TextSecondaryDark else TextSecondaryLight
                    )
                }
            }
        }
        
        Spacer(modifier = Modifier.height(80.dp))
    }
}
