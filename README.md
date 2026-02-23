# 🔦 TorchX

A sleek, modern flashlight app for Android built with **Jetpack Compose** and **Camera2 API**. Toggle your flashlight on/off with a beautifully animated UI, and control brightness intensity on supported devices.

---

## ✨ Features

- **Flashlight Toggle** — Tap to turn your flashlight on/off with smooth animations
- **Intensity Control** — Adjust brightness via a slider (on devices that support `turnOnTorchWithStrengthLevel`)
- **Fluid UI** — Dark theme with animated radial amber glow, spring-bouncy toggle, and crossfade transitions
- **Adaptive Icon** — Custom vector icon with proper adaptive icon support

## 📸 Screenshots

<!-- Add screenshots here -->

## 🛠️ Tech Stack

| Component | Technology |
|-----------|------------|
| UI | Jetpack Compose + Material 3 |
| Camera | Camera2 API |
| Language | Kotlin |
| Min SDK | 33 (Android 13) |
| Target SDK | 36 |

## 📂 Project Structure

```
app/src/main/java/com/heptdi/torchx/
├── MainActivity.kt                          # Entry point
├── model/
│   └── FlashlightController.kt              # Camera2 flashlight logic
├── presentation/
│   ├── HomeScreen.kt                        # Main UI with toggle button
│   └── FlashlightWithIntensity.kt           # Brightness slider component
└── ui/theme/
    ├── Color.kt
    ├── Theme.kt
    └── Type.kt
```

## 🚀 Getting Started

### Prerequisites
- Android Studio Ladybug or newer
- Physical Android device (flashlight doesn't work on emulators)
- Min SDK 33+

### Build & Run
1. Clone the repo:
   ```bash
   git clone https://github.com/AyushKCatgithub/TorchX.git
   ```
2. Open in Android Studio
3. Connect a physical device
4. Run the app

## 📄 License

This project is open source and available under the [MIT License](LICENSE).

## 👤 Author

**AyushKCatgithub** — [GitHub](https://github.com/AyushKCatgithub)
