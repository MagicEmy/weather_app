# Weather Application - Module 01

This repository contains the first module of a 3-part series dedicated to building a complete weather application for Android.

## 📱 Project Overview

Weather App (Modules 01-03): a progressive project covering UI structure, API integration, and design.

## 🗂️ Project Structure

### Module 01: Structure and Logic ✅ CURRENT
Project name: `weather_app`

- Bottom navigation with three tabs: **Currently**, **Today**, **Weekly**.
- Top app bar with a search field and a geolocation button.
- Tab switching by both tap and swipe.
- Each tab shows its name and the current location (searched text or "Geolocation").

### Module 02: API and Data Management 🔄
Project name: `medium_weather_app`

- GPS geolocation and Open-Meteo API integration.
- Dynamic city search with suggestions.

### Module 03: Design 📋
Project name: `advanced_weather_app`

- Data visualization (charts and graphs) and UI/UX polish.

## 🧩 Technical Highlights (Module 01)

- **Tabs:** `HorizontalPager` synced with a Material 3 `NavigationBar`. The pager state is the single source of truth for the selected tab.
- **Tap navigation:** `rememberCoroutineScope` launches `animateScrollToPage`, since tapping is a user event rather than state to observe.
- **Location state:** modeled as a `sealed interface` (`None`, `Search`, `Geolocation`), so contradictory states cannot be represented.
- **State restoration:** `rememberSaveable` with a custom `Saver` keeps the location and the selected tab across rotation and process death.
- **Stateless components:** the top bar receives state and exposes events (state hoisting).
- **Minimal dependencies:** only Compose, Material 3 and Activity Compose; icons are local vector assets.
- **Responsive layout:** verified in portrait and landscape.

## 🛠️ Technology Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose, Material 3
- **API (from Module 02):** Open-Meteo (Weather and Geocoding)

## 🚀 Getting Started

1. Open the `weather_app/` folder in Android Studio.
2. Let Gradle sync.
3. Run on an emulator or a device (minSdk 26).

## 🎯 Learning Objectives (Module 01)

- Mobile navigation patterns (tabs, swipe, app bars).
- Organizing UI components with Compose.
- State management, state hoisting, and user input handling.
- State restoration across configuration changes and process death.

## 📖 Documentation References

- Weather API: [Open-Meteo Documentation](https://open-meteo.com/)
- Geocoding API: [Open-Meteo Geocoding](https://open-meteo.com/en/docs/geocoding-api)