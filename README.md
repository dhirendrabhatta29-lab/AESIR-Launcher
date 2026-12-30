<div align="center">

<img src="app/src/main/ic_launcher-playstore.png" width="110" alt="AESIR Launcher icon" />

# AESIR Launcher

**A personal Android launcher built on the Aether Launcher codebase.**

AESIR keeps the existing Kotlin and Jetpack Compose launcher features and uses a new app identity. Optional Samsung integration is isolated in a separate libxposed module so the launcher remains usable without LSPosed.

[Source](https://github.com/dhirendrabhatta29-lab/AESIR-Launcher) · [Releases](https://github.com/dhirendrabhatta29-lab/AESIR-Launcher/releases) · [License](LICENSE)

</div>

## Project status

AESIR is an early rebuild branch based on Aether Launcher v10.4.2. The launcher app and the optional motion bridge both compile. The bridge currently contains its libxposed API 102 entry point and Samsung Home scope metadata; a version-specific spring-progress hook is implemented for the One UI 9 transition runner and still needs on-device validation. iLauncher was inspected as a behavior reference, and its code/assets are not copied into AESIR.

This branch targets Android 7.0+ in the launcher module. Samsung Home/System UI integration is device and One UI version specific. The current bridge is scoped only for `com.sec.android.app.launcher`; its spring-progress adjustment is version-specific and needs on-device validation.

## Build

Requirements: Android Studio or Gradle, JDK 21, Android SDK, and the Android SDK platform/build tools required by the project.

```powershell
$env:JAVA_HOME = 'C:\path\to\jdk-21'
$env:ANDROID_HOME = 'C:\path\to\Android\Sdk'
.\gradlew.bat :app:assembleDebug :motionbridge:assembleDebug
```

The launcher APK is written to `app/build/outputs/apk/debug/app-debug.apk`. The optional Xposed module APK is written to `motionbridge/build/outputs/apk/debug/motionbridge-debug.apk`.

The launcher is independently installable and does not require LSPosed. The motion bridge requires a compatible libxposed/LSPosed framework and must be explicitly enabled and scoped by the user.

## Lineage and licenses

AESIR is based on the Aether Launcher source supplied by its owner. That source carries forward the Noma Launcher / FREE Launcher foundation created by Amal S Nair. Noma's MIT license and copyright notice are retained in [LICENSE](LICENSE). See the original project at [amalsnair535/noma-Launcher](https://github.com/amalsnair535/noma-Launcher).

The optional motion bridge uses the libxposed API as a compile-only dependency. It does not bundle iLauncher code or assets.

