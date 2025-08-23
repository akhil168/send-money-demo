Finclutech Test App
This is an Android application built using modern Android development practices. The project follows MVVM architecture, uses Hilt for dependency injection, Kotlin coroutines for background work, and Redux-style state management for saving and restoring data.
The app also supports runtime localization (change language without restarting) and has a single-activity / multi-fragment structure with Navigation Component for navigation.
Some parts of the UI are dynamic – the layout and validations change depending on the user’s selections.

Features
MVVM + Coroutines → Clean separation of concerns and smooth background execution.
Hilt → Dependency Injection for easier testing and cleaner code.
Redux-style State Management → Centralized state store (FormStore) is used to store form data. This ensures:
A single source of truth
Immutable state
Easy to restore data
Localization → Language can be changed at runtime.
Fragment Navigation → Built using Navigation Component with a single Activity and multiple Fragments.
Dynamic UI → Some forms are generated dynamically with validations, depending on the user’s selection.
Android Design Principles → Material Design components and clean architecture followed.

🛠️ Tech Stack
Kotlin
MVVM (Model-View-ViewModel)
Coroutines / Flow
Hilt (DI)
Redux-style State Store
Navigation Component
LiveData
Material Design Components

🚀 How to Build & Run
Clone this repository
git clone https://github.com/akhil168/send-money-demo.git
Open in Android Studio (latest version recommended).
Make sure you have:
JDK 17+ (required for AGP 8.x)
Android Gradle Plugin 8.2.2
Kotlin 1.9.24
Gradle (comes with Android Studio)
Sync the Gradle project.
Connect a device or start an emulator.
Run the app with:
Run ▶

📌 Example Flow
User selects a service → UI dynamically updates with new form fields.
User fills the form → Data is stored in the Redux store.
State persists → Even if user navigates back or app is restarted, the data can be restored.
Localization can be switched → UI updates instantly without restart.
