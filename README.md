# FlappyBird (LibGDX)

A small Flappy Bird-style game built with LibGDX. The project contains the shared game module (`core`), Android launcher (`android`), and HTML launcher (`html`).

## Open on macOS

1. Install Android Studio for macOS.
2. In Android Studio, choose **Open** and select this project folder (the folder containing `settings.gradle`).
3. Allow Android Studio to use its bundled Gradle JDK (JDK 17 or newer; JDK 17 is a safe choice for this Android Gradle Plugin version).
4. Allow Gradle to download the Gradle distribution and project dependencies. An internet connection is required for the first sync.
5. In **Tools → SDK Manager**, install Android SDK Platform 36 and the Android SDK Build-Tools 35.0.0 if Android Studio reports that they are missing.
6. Select the `android` run configuration and launch on an emulator or connected Android device.

Android Studio creates a machine-specific `local.properties` file automatically. Do not copy that file between computers or commit it to Git.

## Controls

- Tap the screen to make the bird flap upward.
- Avoid the pipes and the top/bottom boundaries.
- The start menu opens before gameplay.
- The game-over screen displays the final score and offers **Restart** and **Menu** buttons.

## Project layout

- `core/` — game logic and screens shared by supported platforms.
- `android/` — Android application entry point and manifest.
- `html/` — GWT browser launcher.
- `assets/` — images and other game resources.

## Build from the terminal

From the project root:

```bash
./gradlew :android:assembleDebug
```

The debug APK is written to `android/build/outputs/apk/debug/`.
