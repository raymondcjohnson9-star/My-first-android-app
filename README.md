# JOLLYLINK 🎄

**Connect • Celebrate • Share Happiness**

JOLLYLINK is an Android-first festive social app designed to help friends and families connect during Christmas, New Year and beyond.

## Current foundation

- Native Android app built with Kotlin and Jetpack Compose
- Festive emerald, red and gold visual direction
- First home-screen prototype
- Guest-first product direction (account creation will remain optional)
- GitHub Actions workflow to build a debug APK

## Planned features

- Private friends and family spaces
- Public community and discovery feed
- Private and group messaging
- Photo, video and voice-message sharing
- Greeting studio for festive cards and animated wishes
- Sharing through supported apps such as WhatsApp, Instagram, Facebook, Telegram and SMS
- Games, seasonal challenges and Secret Santa
- Countdown and optional licensed/royalty-free background music

## Build

The GitHub Actions workflow runs on pushes to `main` and can also be started manually from the **Actions** tab.

When a build succeeds, open the workflow run and download the **JOLLYLINK-debug-apk** artifact.

## Technology

- Kotlin
- Android Jetpack Compose
- Gradle
- GitHub Actions

Firebase services for guest identity, messaging, media storage and notifications will be integrated in a later milestone after the Android foundation is verified.

## Project status

Early foundation / prototype. Messaging, accounts, community, media upload and music are planned features and are not yet connected to a backend.
