# MediScreen Android App

Native Android app for the Medical Diagnosis system, built with Kotlin and Jetpack Compose.

## Prerequisites

- **Android Studio** Arctic Fox (2020.3.1) or later
- **JDK 17** or later
- **Android SDK** with API level 26+ (Android 8.0+)
- **FastAPI backend** running (for API connectivity)

## Project Setup

### 1. Open in Android Studio

1. Open Android Studio
2. Select "Open an Existing Project"
3. Navigate to `Medical_Diagnosis/android`
4. Wait for Gradle sync to complete

### 2. Configure Backend URL

By default, the app connects to `http://10.0.2.2:8000/api/v1/` which maps to your host machine's `localhost:8000` when running on an emulator.

To change the URL, edit `app/build.gradle.kts`:
```kotlin
buildConfigField("String", "API_BASE_URL", "\"http://YOUR_SERVER_IP:8000/api/v1/\"")
```

### 3. Start the Backend

Make sure your FastAPI backend is running:
```bash
cd ../backend
uvicorn app.main:app --reload --host 0.0.0.0 --port 8000
```

### 4. Run the App

1. Select an emulator or connected device in Android Studio
2. Click "Run" (▶️) or press `Shift + F10`

## Project Structure

```
app/src/main/java/com/mediscreen/
├── MainActivity.kt           # Entry point
├── MediScreenApp.kt          # Hilt Application
├── data/
│   ├── api/
│   │   └── MedicalApiService.kt    # Retrofit interface
│   ├── model/
│   │   ├── Disease.kt              # Disease enum
│   │   ├── FormField.kt            # Form configurations
│   │   └── PredictionResponse.kt   # API response models
│   └── repository/
│       └── PredictionRepository.kt
├── di/
│   └── NetworkModule.kt      # Hilt DI module
├── ui/
│   ├── components/           # Reusable UI components
│   ├── navigation/           # Navigation graph
│   ├── screens/              # App screens
│   └── theme/                # Material 3 theme
└── viewmodel/
    └── PredictorViewModel.kt # Form & prediction logic
```

## Features

- ✅ **7 Disease Predictors** (5 clinical + 2 image-based placeholders)
- ✅ **Material Design 3** with light/dark mode
- ✅ **Animated confidence meter**
- ✅ **Form validation**
- ✅ **Risk assessment with contributing factors**
- ✅ **Hilt dependency injection**
- ✅ **MVVM architecture**

## Supported Predictions

| Disease | Type | Status |
|---------|------|--------|
| Diabetes | Clinical | ✅ Ready |
| Heart Disease | Clinical | ✅ Ready |
| Kidney Disease | Clinical | ✅ Ready |
| Liver Disease | Clinical | ✅ Ready |
| Breast Cancer | Clinical | ✅ Ready |
| Malaria | Image | 🚧 Coming Soon |
| Pneumonia | Image | 🚧 Coming Soon |

## Building for Release

```bash
./gradlew assembleRelease
```

The APK will be in `app/build/outputs/apk/release/`.

## Troubleshooting

**API Connection Failed:**
- Ensure backend is running on port 8000
- For emulator: URL should use `10.0.2.2` not `localhost`
- For physical device: Use your computer's local IP and ensure both are on same network

**Build Errors:**
- Run `./gradlew clean` and rebuild
- Sync Gradle files in Android Studio
- Ensure JDK 17 is configured
