package com.kreggscode.norwegianalphabets.ui.screens

import android.content.Context
import android.speech.tts.TextToSpeech
import androidx.compose.foundation.background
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.kreggscode.norwegianalphabets.data.model.*
import com.kreggscode.norwegianalphabets.ui.components.*
import com.kreggscode.norwegianalphabets.ui.theme.*
import java.util.*

@Composable
fun AlphabetsScreen(
    paddingValues: PaddingValues,
    isDarkMode: Boolean
) {
    val backgroundColor = if (isDarkMode) BackgroundDark else BackgroundLight
    val context = LocalContext.current
    var tts by remember { mutableStateOf<TextToSpeech?>(null) }
    var selectedTab by remember { mutableStateOf(0) }
    
    DisposableEffect(Unit) {
        tts = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                tts?.language = Locale("no", "NO")
            }
        }
        onDispose {
            tts?.stop()
            tts?.shutdown()
        }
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
            Text(
                text = "Norwegian Learning",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight
            )
        }
        
        // Tabs
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = Color.Transparent,
            contentColor = NorwegianBlue,
            modifier = Modifier.padding(horizontal = 20.dp)
        ) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("Alphabets") }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text("Words") }
            )
            Tab(
                selected = selectedTab == 2,
                onClick = { selectedTab = 2 },
                text = { Text("Verbs") }
            )
            Tab(
                selected = selectedTab == 3,
                onClick = { selectedTab = 3 },
                text = { Text("Phrases") }
            )
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Content based on selected tab
        when (selectedTab) {
            0 -> AlphabetsList(NorwegianAlphabets.letters, isDarkMode, tts)
            1 -> WordsList(NorwegianWords.commonWords, isDarkMode, tts)
            2 -> VerbsList(NorwegianVerbs.commonVerbs, isDarkMode, tts)
            3 -> PhrasesList(NorwegianPhrases.commonPhrases, isDarkMode, tts)
        }
    }
}

@Composable
fun AlphabetsList(
    letters: List<NorwegianAlphabet>,
    isDarkMode: Boolean,
    tts: TextToSpeech?
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(letters) { letter ->
            AlphabetCard(letter, isDarkMode, tts)
        }
        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
fun AlphabetCard(
    letter: NorwegianAlphabet,
    isDarkMode: Boolean,
    tts: TextToSpeech?
) {
    PremiumCard(isDarkMode = isDarkMode) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            Brush.linearGradient(
                                colors = listOf(NorwegianBlue, NordicSkyDark, AuroraGreen)
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = letter.letter,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }
                
                Column {
                    Text(
                        text = letter.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight
                    )
                    Text(
                        text = "/${letter.pronunciation}/",
                        style = MaterialTheme.typography.bodyMedium,
                        color = if (isDarkMode) TextSecondaryDark else TextSecondaryLight
                    )
                    Text(
                        text = "${letter.example} (${letter.exampleTranslation})",
                        style = MaterialTheme.typography.bodySmall,
                        color = NorwegianBlue
                    )
                }
            }
            
            IconButton(
                onClick = {
                    tts?.speak(letter.example, TextToSpeech.QUEUE_FLUSH, null, null)
                }
            ) {
                Icon(
                    imageVector = Icons.Default.VolumeUp,
                    contentDescription = "Pronounce",
                    tint = NorwegianBlue
                )
            }
        }
    }
}

@Composable
fun WordsList(
    words: List<NorwegianWord>,
    isDarkMode: Boolean,
    tts: TextToSpeech?
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(words) { word ->
            WordCard(word, isDarkMode, tts)
        }
        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
fun WordCard(
    word: NorwegianWord,
    isDarkMode: Boolean,
    tts: TextToSpeech?
) {
    GlassmorphicCard(isDarkMode = isDarkMode) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = word.norwegian,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight
                )
                Text(
                    text = word.english,
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (isDarkMode) TextSecondaryDark else TextSecondaryLight
                )
                Text(
                    text = "/${word.pronunciation}/",
                    style = MaterialTheme.typography.bodySmall,
                    color = NorwegianBlue
                )
                Text(
                    text = word.category,
                    style = MaterialTheme.typography.labelSmall,
                    color = AuroraGreen
                )
            }
            
            IconButton(
                onClick = {
                    tts?.speak(word.norwegian, TextToSpeech.QUEUE_FLUSH, null, null)
                }
            ) {
                Icon(
                    imageVector = Icons.Default.VolumeUp,
                    contentDescription = "Pronounce",
                    tint = NorwegianBlue
                )
            }
        }
    }
}

@Composable
fun VerbsList(
    verbs: List<NorwegianVerb>,
    isDarkMode: Boolean,
    tts: TextToSpeech?
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(verbs) { verb ->
            VerbCard(verb, isDarkMode, tts)
        }
        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
fun VerbCard(
    verb: NorwegianVerb,
    isDarkMode: Boolean,
    tts: TextToSpeech?
) {
    PremiumCard(isDarkMode = isDarkMode) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = verb.infinitive,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight
                )
                Text(
                    text = verb.english,
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (isDarkMode) TextSecondaryDark else TextSecondaryLight
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Present: ${verb.present}",
                    style = MaterialTheme.typography.bodySmall,
                    color = NorwegianBlue
                )
                Text(
                    text = "Past: ${verb.past}",
                    style = MaterialTheme.typography.bodySmall,
                    color = NorwegianBlue
                )
                Text(
                    text = "Past Participle: ${verb.pastParticiple}",
                    style = MaterialTheme.typography.bodySmall,
                    color = NorwegianBlue
                )
            }
            
            IconButton(
                onClick = {
                    tts?.speak(verb.infinitive, TextToSpeech.QUEUE_FLUSH, null, null)
                }
            ) {
                Icon(
                    imageVector = Icons.Default.VolumeUp,
                    contentDescription = "Pronounce",
                    tint = NorwegianBlue
                )
            }
        }
    }
}

@Composable
fun PhrasesList(
    phrases: List<NorwegianPhrase>,
    isDarkMode: Boolean,
    tts: TextToSpeech?
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(phrases) { phrase ->
            PhraseCard(phrase, isDarkMode, tts)
        }
        item {
            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Composable
fun PhraseCard(
    phrase: NorwegianPhrase,
    isDarkMode: Boolean,
    tts: TextToSpeech?
) {
    GlassmorphicCard(isDarkMode = isDarkMode) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = phrase.norwegian,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = if (isDarkMode) TextPrimaryDark else TextPrimaryLight
                )
                Text(
                    text = phrase.english,
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (isDarkMode) TextSecondaryDark else TextSecondaryLight
                )
                Text(
                    text = "/${phrase.pronunciation}/",
                    style = MaterialTheme.typography.bodySmall,
                    color = NorwegianBlue
                )
                Text(
                    text = phrase.category,
                    style = MaterialTheme.typography.labelSmall,
                    color = AuroraGreen
                )
            }
            
            IconButton(
                onClick = {
                    tts?.speak(phrase.norwegian, TextToSpeech.QUEUE_FLUSH, null, null)
                }
            ) {
                Icon(
                    imageVector = Icons.Default.VolumeUp,
                    contentDescription = "Pronounce",
                    tint = NorwegianBlue
                )
            }
        }
    }
}
