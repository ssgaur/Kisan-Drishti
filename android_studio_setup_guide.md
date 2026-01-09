# Android Studio Setup Guide for Kisan-Drishti POC

This guide will walk you through setting up Android Studio and creating your first project for the Kisan-Drishti Proof-of-Concept (POC) application.

## 1. Download and Install Android Studio

1.  **Download**: Go to the official Android Studio website: [https://developer.android.com/studio](https://developer.android.com/studio)
2.  **Install**: Follow the on-screen instructions for your operating system (Windows, macOS, or Linux). The installation wizard will guide you through installing the necessary SDK components.

## 2. Create a New Android Project

1.  **Open Android Studio**: Launch Android Studio after installation.
2.  **Start a New Project**: On the welcome screen, select "New Project".
3.  **Choose Project Template**: Select "Empty Activity" and click "Next".
4.  **Configure Your Project**:
    *   **Name**: `KisanDrishti`
    *   **Package name**: `com.example.kisandrishti` (You can change `example` to your organization's domain if you have one)
    *   **Save location**: Choose a suitable directory on your computer.
    *   **Language**: `Kotlin`
    *   **Minimum SDK version**: Select API 21 (Android 5.0 Lollipop) or higher to ensure compatibility with most devices while still accessing modern features.
5.  **Finish**: Click "Finish" to create the project. Android Studio will set up your project, which might take a few minutes.

## 3. Explore the Project Structure

Once the project is created, you'll see the main Android Studio interface. Key areas to note:

*   **Project Window (Left Panel)**: Shows your project files. The `app` module contains most of your app's code and resources.
    *   `app/src/main/java/com/example/kisandrishti/`: Your Kotlin source code (e.g., `MainActivity.kt`).
    *   `app/src/main/res/layout/`: XML layout files for your UI (e.g., `activity_main.xml`).
    *   `app/src/main/res/mipmap/`: App icons.
    *   `app/src/main/AndroidManifest.xml`: Defines app components, permissions, and features.
*   **Editor Window (Center)**: Where you write and edit code.
*   **Design/Preview Window (Right)**: For layout files, it shows a visual representation of your UI.
*   **Gradle Files**: `build.gradle` (Module: app) and `build.gradle` (Project: KisanDrishti) manage project dependencies and build configurations.

## 4. Run Your First App (Hello World)

1.  **Connect an Android Device or Use Emulator**: 
    *   **Physical Device**: Enable USB debugging on your Android phone (usually in Developer Options). Connect it to your computer via USB. Android Studio should detect it.
    *   **Emulator**: If you don't have a physical device, Android Studio can create a virtual device (emulator). Go to `Tools > Device Manager` to create one.
2.  **Run**: Click the green "Run" button (looks like a play icon) in the toolbar. Select your connected device or emulator. The app will build and launch, displaying "Hello World!" on the screen.

This confirms your Android Studio setup is successful and ready for development.
