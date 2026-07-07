# AudioTrimmer - Professional Audio & Video Editing Tool

AudioTrimmer is a powerful, modern Android application built with **Jetpack Compose** and **Media3**. It provides a comprehensive suite of tools for audio and video manipulation, including trimming, conversion, and extraction, all while maintaining a clean and intuitive user interface.

## App Screenshots

| Dashboard | Splash Screen | Trim Song |
| :---: | :---: | :---: |
| <img src="screenshots/atdashboard.jpeg" width="250"> | <img src="screenshots/atsplashscreen.jpeg" width="250"> | <img src="screenshots/attrimsong.jpeg" width="250"> |

| Recent History | Trim Video |
| :---: | :---: |
| <img src="screenshots/recenthistory.jpeg" width="250"> | <img src="screenshots/trimvideo.jpeg" width="250"> |

## Project Architecture

The project follows **Clean Architecture** principles combined with the **MVVM (Model-View-ViewModel)** pattern to ensure a scalable, maintainable, and testable codebase.

### Architecture Diagram

```mermaid
graph TD
    subgraph UI_Layer [Presentation Layer - Jetpack Compose]
        UI[Screens / Components] --> VM[ViewModels]
    end

    subgraph Domain_Layer [Domain Layer - Business Logic]
        VM --> UC[Use Cases]
        UC --> RepoInterface[Repository Interfaces]
    end

    subgraph Data_Layer [Data Layer - Infrastructure]
        RepoInterface --> RepoImpl[Repository Implementations]
        RepoImpl --> Media3[Media3 Transformer/ExoPlayer]
        RepoImpl --> Room[Room Database - History]
        RepoImpl --> RevenueCat[RevenueCat - Pro Features]
        RepoImpl --> DataStore[DataStore - Preferences]
    end

    subgraph External_Services [External Services]
        RevenueCat -.-> RC_API[RevenueCat Cloud]
        Firebase -.-> FCM[Firebase Cloud Messaging]
        AdMob -.-> AdServer[Google Ad Server]
    end
```

## Features

- **Audio Trimming**: High-precision trimming with real-time waveform visualization (where applicable).
- **Video Trimming**: Seamlessly cut and export video segments using Media3 Transformer.
- **Audio Extraction**: Quickly extract high-quality audio tracks from video files.
- **Format Conversion**: Convert audio files between various formats (MP3, AAC, WAV, etc.).
- **History Management**: Automatically save and manage your edited files locally.
- **Premium Subscription**: Unlock advanced filters, ad-free experience, and batch processing via RevenueCat.
- **Push Notifications**: Stay updated with new features and offers through Firebase.

## Technologies Used

- **Kotlin**: Primary programming language.
- **Jetpack Compose**: Declarative UI framework.
- **Media3 (ExoPlayer & Transformer)**: Industry-standard library for media playback and editing.
- **Hilt**: Dependency injection for clean component management.
- **Room**: Persistent storage for editing history.
- **DataStore**: Lightweight key-value storage for app settings.
- **RevenueCat**: Robust subscription and in-app purchase management.
- **AdMob**: Integrated monetization with banner and interstitial ads.
- **Firebase**: Messaging and Analytics integration.

## Project Structure

```text
app/src/main/java/com/example/audiotrimmer/
├── core/               # Core media processing logic & managers
├── data/               # Repository implementations, Room DB, & DataStore
├── di/                 # Hilt Modules for Dependency Injection
├── domain/             # Business logic: UseCases, Models, & Repository interfaces
├── presentation/       # UI Layer: Screens, ViewModels, Components, & Navigation
├── Constant/           # App-wide constants and color themes
└── notification/       # Firebase & Local Notification handlers
```

## Getting Started

### Prerequisites
- Android Studio Ladybug (or newer)
- Android SDK 24+
- Java 17

### Installation
1. Clone the repository:
   ```bash
   git clone https://github.com/your-repo/AudioTrimmer.git
   ```
2. Open the project in Android Studio.
3. Sync Project with Gradle Files.
4. Add your `google-services.json` to the `app/` directory.
5. Create a `local.properties` file if you have specific API keys (RevenueCat/AdMob).
6. Run the app on an emulator or physical device.

---  
*Developed with ❤️ by the AudioTrimmer Team*
