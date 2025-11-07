# 🇳🇴 Norwegian Alphabets AI

[![Platform](https://img.shields.io/badge/Platform-Android-green.svg)](https://android.com)
[![Language](https://img.shields.io/badge/Language-Kotlin-purple.svg)](https://kotlinlang.org)
[![License](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
[![Play Store](https://img.shields.io/badge/Download-Google%20Play-blue.svg)](https://play.google.com/store/apps/details?id=com.kreggscode.norwegianalphabets)

A beautiful, AI-powered Android application for learning the Norwegian language. Master Norwegian alphabets, vocabulary, verbs, and culture with cutting-edge technology and stunning design.

## ✨ Features

### 🔤 Norwegian Alphabets
- Complete 29-letter Norwegian alphabet (A-Z + Æ, Ø, Å)
- Pronunciation guides for each letter
- Example words with translations
- Interactive learning cards

### 📚 Rich Learning Content
- **50+ Common Words** organized by categories (Greetings, Family, Food, Nature, Colors, Numbers)
- **20+ Essential Verbs** with full conjugations (infinitive, present, past, past participle)
- **30+ Useful Phrases** for everyday conversations
- **Norwegian Culture** - History, cuisine, traditions, and nature

### 📸 AI-Powered Scanner
- Real-time object detection using **Google ML Kit**
- Instant Norwegian translation of detected objects
- On-device processing for privacy and speed
- Camera permission handling

### 🤖 AI Chat Teacher
- Powered by **Pollinations AI** (temperature=1.0)
- Conversational learning experience
- Specialized in Norwegian language and culture
- Context-aware responses
- Conversation history (last 5 messages)
- Offline fallback responses

### 🔊 Pronunciation Support
- **Text-to-Speech** integration for all content
- Norwegian language voice (Locale: no_NO)
- Tap any word, verb, or phrase to hear pronunciation
- Perfect for auditory learners

### 🎨 Premium UI/UX
- **Glassmorphic Design** with frosted glass effects
- **Dark/Light Mode** toggle
- **Animated Gradient Buttons** with spring physics
- **Pulsing Icons** for AI features
- **Floating Navigation Bar** (hidden on Chat screen)
- **Edge-to-edge** design with proper system bar handling
- **Smooth Animations** (400ms slide+fade transitions)

## 🏗️ Architecture

### Tech Stack
- **Language:** Kotlin
- **UI Framework:** Jetpack Compose
- **Architecture:** MVVM + Clean Architecture
- **Dependency Injection:** Hilt/Dagger
- **Networking:** Ktor Client
- **ML/AI:** Google ML Kit, Pollinations AI
- **Camera:** CameraX
- **Local Storage:** DataStore
- **Annotation Processing:** KSP (not KAPT)

### Project Structure
```
app/
├── src/main/
│   ├── java/com/kreggscode/norwegianalphabets/
│   │   ├── data/
│   │   │   ├── api/
│   │   │   │   └── PollinationsAIService.kt
│   │   │   └── model/
│   │   │       ├── NorwegianAlphabet.kt
│   │   │       ├── NorwegianWord.kt
│   │   │       ├── NorwegianVerb.kt
│   │   │       ├── NorwegianPhrase.kt
│   │   │       └── NorwegianCulture.kt
│   │   ├── di/
│   │   │   └── AppModule.kt
│   │   ├── ui/
│   │   │   ├── components/
│   │   │   │   ├── GlassmorphicCard.kt
│   │   │   │   ├── AnimatedGradientButton.kt
│   │   │   │   └── PulsingIcon.kt
│   │   │   ├── navigation/
│   │   │   │   ├── Screen.kt
│   │   │   │   └── NorwegianAlphabetsNavigation.kt
│   │   │   ├── screens/
│   │   │   │   ├── HomeScreen.kt
│   │   │   │   ├── AlphabetsScreen.kt
│   │   │   │   ├── ScannerScreen.kt
│   │   │   │   ├── ChatScreen.kt
│   │   │   │   └── CultureScreen.kt
│   │   │   └── theme/
│   │   │       ├── Color.kt
│   │   │       ├── Theme.kt
│   │   │       └── Type.kt
│   │   ├── viewmodel/
│   │   │   └── ChatViewModel.kt
│   │   ├── MainActivity.kt
│   │   └── NorwegianAlphabetsApp.kt
│   └── res/
│       ├── values/
│       │   ├── strings.xml
│       │   └── themes.xml
│       └── xml/
│           ├── data_extraction_rules.xml
│           └── backup_rules.xml
└── build.gradle.kts
```

## 🎨 Design System

### Color Palette
```kotlin
// Norwegian Flag Colors - Primary Theme
val NorwegianRed = Color(0xFFEF2B2D)
val NorwegianBlue = Color(0xFF002868)
val NorwegianWhite = Color(0xFFFFFFFF)

// Nordic Sky Colors
val NordicSkyLight = Color(0xFF87CEEB)
val NordicSkyDark = Color(0xFF4A90E2)
val AuroraGreen = Color(0xFF00D9A3)
val AuroraPurple = Color(0xFF9D4EDD)

// Gradient: Norwegian Blue → Nordic Sky → Aurora Green
```

### Premium Components
1. **GlassmorphicCard** - Frosted glass effect with blur and subtle borders
2. **PremiumCard** - Gradient-bordered elevated cards
3. **AnimatedGradientButton** - Spring-animated buttons with gradient backgrounds
4. **PulsingIcon** - Breathing animations for AI features
5. **FloatingNavigationBar** - Glass effect bottom navigation

## 🚀 Getting Started

### Prerequisites
- Android Studio Hedgehog or later
- JDK 17 or later
- Android SDK 24+ (minimum)
- Android SDK 34 (target)

### Installation

1. **Clone the repository**
```bash
git clone https://github.com/kreggscode/Norwegian-Ai.git
cd Norwegian-Ai
```

2. **Open in Android Studio**
   - Open Android Studio
   - Select "Open an Existing Project"
   - Navigate to the cloned directory

3. **Build the project**
```bash
./gradlew build
```

4. **Run on device/emulator**
   - Connect your Android device or start an emulator
   - Click "Run" in Android Studio

## 📱 5 Main Screens

### 1. Home Screen
- Welcome header with dark mode toggle
- Stats cards (29 Letters, 50+ Words, 20+ Verbs)
- Quick Scan button with pulsing AI icon
- AI Chat button
- Quick Actions grid (6 cards)
- About Norwegian section

### 2. Alphabets Screen
- Tabbed interface (Alphabets, Words, Verbs, Phrases)
- Interactive cards with pronunciation buttons
- Search and filter functionality
- TTS integration for all content

### 3. Scanner Screen
- Camera preview with ML Kit integration
- Real-time object detection
- Norwegian translation display
- Permission handling UI
- How it works info card

### 4. Chat Screen (No Navigation Bar)
- AI-powered conversational interface
- Message bubbles (user/assistant)
- Floating input box with keyboard handling
- Loading indicator
- Auto-scroll to latest message
- Proper WindowInsets handling

### 5. Culture Screen
- Category filter chips (History, Cuisine, Traditions, Nature, Modern)
- Rich cultural content cards
- Icon-based categorization
- Detailed descriptions

## 🔧 Configuration

### Pollinations AI Setup
The app uses Pollinations AI with specific configuration:

```kotlin
// CRITICAL: Temperature MUST be 1.0
val chatRequest = ChatRequest(
    messages = messages,
    temperature = 1.0  // Balanced creativity and accuracy
)
```

### Camera Permissions
Add to AndroidManifest.xml:
```xml
<uses-permission android:name="android.permission.CAMERA" />
<uses-feature android:name="android.hardware.camera" android:required="false" />
```

### Text-to-Speech
Norwegian language support:
```kotlin
tts = TextToSpeech(context) { status ->
    if (status == TextToSpeech.SUCCESS) {
        tts?.language = Locale("no", "NO")
    }
}
```

## 🌐 API Integration

### Pollinations AI
- **Endpoint:** `https://text.pollinations.ai/openai`
- **Temperature:** 1.0 (CRITICAL!)
- **Model:** OpenAI
- **Context:** Last 5 messages
- **Fallback:** Offline responses for common queries

### Google ML Kit
- **Object Detection:** On-device processing
- **Text Recognition:** Real-time OCR
- **Privacy:** No cloud uploads

## 📊 Dependencies

```kotlin
// Core
implementation("androidx.core:core-ktx:1.12.0")
implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.2")

// Compose
implementation(platform("androidx.compose:compose-bom:2023.10.01"))
implementation("androidx.compose.material3:material3")
implementation("androidx.navigation:navigation-compose:2.7.5")

// Hilt
implementation("com.google.dagger:hilt-android:2.48")
ksp("com.google.dagger:hilt-android-compiler:2.48")

// Ktor
implementation("io.ktor:ktor-client-android:2.3.6")
implementation("io.ktor:ktor-client-content-negotiation:2.3.6")

// ML Kit
implementation("com.google.mlkit:object-detection:17.0.1")
implementation("com.google.mlkit:text-recognition:16.0.0")

// CameraX
implementation("androidx.camera:camera-camera2:1.3.0")
```

## 🎯 Key Features Implementation

### BackHandler Navigation
```kotlin
BackHandler(enabled = currentRoute != Screen.Home.route) {
    navController.navigate(Screen.Home.route) {
        popUpTo(Screen.Home.route) { inclusive = true }
    }
}
```

### Floating Navigation Bar (Hidden on Chat)
```kotlin
bottomBar = {
    if (currentRoute != Screen.Chat.route) {
        FloatingNavigationBar(...)
    }
}
```

### Edge-to-Edge Design
```kotlin
enableEdgeToEdge()
WindowCompat.setDecorFitsSystemWindows(window, false)
```

## 📖 Documentation

- **Landing Page:** [docs/index.html](docs/index.html)
- **Privacy Policy:** [docs/privacy.html](docs/privacy.html)
- **Terms & Conditions:** [docs/terms.html](docs/terms.html)

## 🔐 Privacy & Security

- **No Account Required** - Use the app without registration
- **On-Device Processing** - Camera images processed locally
- **No Data Collection** - We don't store personal information
- **Minimal Permissions** - Only camera for scanner feature
- **Transparent** - Full privacy policy available

## 🌟 Highlights

- ✅ **29 Norwegian Letters** with pronunciation
- ✅ **50+ Words** in 6 categories
- ✅ **20+ Verbs** with full conjugations
- ✅ **30+ Phrases** for conversations
- ✅ **AI Chat** powered by Pollinations AI
- ✅ **ML Kit Scanner** for object detection
- ✅ **TTS Support** for all content
- ✅ **Dark/Light Mode**
- ✅ **Glassmorphic UI**
- ✅ **Cultural Content** (History, Cuisine, Traditions)

## 📲 Download

[![Get it on Google Play](https://play.google.com/intl/en_us/badges/static/images/badges/en_badge_web_generic.png)](https://play.google.com/store/apps/details?id=com.kreggscode.norwegianalphabets)

## 👨‍💻 Developer

**KreggsCode**
- Email: kreg9da@gmail.com
- GitHub: [@kreggscode](https://github.com/kreggscode)

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 🙏 Acknowledgments

- **Pollinations AI** for the chat functionality
- **Google ML Kit** for object detection
- **Jetpack Compose** for the modern UI framework
- **Norwegian Language Community** for inspiration

## 🚀 Future Enhancements

- [ ] Offline mode with downloaded content
- [ ] Flashcard system for vocabulary
- [ ] Quiz mode for testing knowledge
- [ ] Speech recognition for pronunciation practice
- [ ] Progress tracking and achievements
- [ ] Social sharing features
- [ ] More cultural content

## 📞 Support

For support, email kreg9da@gmail.com or visit our [website](https://kreggscode.github.io/Norwegian-Ai/).

---

**Made with ❤️ for Norwegian language learners**

*Lykke til med norskstudiene! (Good luck with your Norwegian studies!)*
