# ByteBlox — Think. Create. Code.

**ByteBlox** is a native Kotlin & Jetpack Compose Android application designed to introduce children aged **7–13** to computer science, logical thinking, flowcharts, and Python programming through interactive episodes, Hinglish mentor humour, visual playgrounds, and gamified progress.

---

## Key Features

- **Exact Brand Identity & Multi-Theme System**
  - Uses the official ByteBlox logo across Splash, Auth, Onboarding, Dashboard, About, and adaptive Launcher Icons.
  - Four cohesive visual schemes (`Neon Tech`, `Playful Learning`, `Hacker Lab`, `Creative Playground`) with Dark/Light appearance toggle and Reduced Motion support.
- **Animated Splash, Child-Safe Auth & Onboarding**
  - Block-assembly logo splash with glowing particles, digital boot-up SFX, and Skip button.
  - Email + Password sign-in, salted PBKDF2-HMAC-SHA256 local authentication, parental consent gate for new registrations, Forgot Password flow, Guest/Demo learner mode, and zero public PII exposure.
  - Interactive Creator Track onboarding (`Video Games`, `Robots`, `Websites`, `Artificial Intelligence`, `Space Technology`, `Something totally new!`).
- **4-Stage Interactive Curriculum (16 Full Episodes)**
  - **Stage 1 — Welcome to the World of Coding:** Computers around us, literal instruction robotics, coding careers, and `print("Hello, ByteBlox!")` (`THE CURIOUS EXPLORER`).
  - **Stage 2 — Think Before You Code:** Morning routine algorithms + `"Dar laga na? 😂"`, Maggi sequencing sorter, everyday algorithms, and interactive 3×3 Robot Treasure builder (`THE LOGIC MASTER`).
  - **Stage 3 — Let's Draw Our Logic:** Vector flowchart shapes, interactive `input()`/`print()` console, chocolate arithmetic & `%` modulus lab, and Sum-of-Two-Numbers flowchart validator (`THE FLOWCHART DESIGNER`).
  - **Stage 4 — Now You're Thinking Like a Programmer:** Variable Almari boxes, `if/elif/else` decision simulator, animated `for`/`while` loops, and playable Number Guessing Game (`THE PYTHON BUILDER`).
  - **Age-Based Adaptation:** Switch seamlessly between **Junior Mode (7–9)** and **Explorer Mode (10–13)**.
- **Real Sandboxed Python 3 Playground (`ByteBloxPythonEngine`)**
  - Pure-Kotlin sandboxed Python 3 lexer, parser, AST evaluator, and coroutine-based `input()` console.
  - Blocks unsafe system modules/builtins (`os`, `sys`, `subprocess`, `open`, `eval`, `exec`) and prevents infinite loops with step guards and kid-friendly Hinglish error hints.
  - Includes **Guided Mode** (5 progressive starter projects) and **Experiment Mode**, plus **Daily Challenges** (`THE DEBUGGING DETECTIVE` & `THE CREATIVE CODER`).
- **Central Audio Management**
  - Original synthesized `.wav` background music loops and 9 zero-latency SFX in `res/raw/`, with independent Music/SFX toggles, volume sliders, Silent Mode, and lifecycle pause/resume.

---

## Project Architecture

- **Language:** Kotlin (`jvmTarget = 17`)
- **UI:** Jetpack Compose + Material 3 + Lottie (`lottie-compose`)
- **Architecture:** MVVM (`ByteBloxViewModel` + `StateFlow`) + Repository (`ByteBloxRepository`)
- **Persistence:** Room (`ByteBloxDatabase` for users, progress, badges, daily challenges, saved scripts) + DataStore Preferences (`PreferencesManager`)
- **Networking Contract:** Retrofit (`SyncApiService` HTTPS-ready optional sync interface)

```text
ByteBlox/
├── Frontend/
│   ├── AndroidManifest.xml
│   ├── java/com/byteblox/app/
│   │   ├── MainActivity.kt
│   │   └── ui/
│   │       ├── components/ (ByteBloxComponents, LessonActivities)
│   │       ├── screens/ (Splash, Auth, Onboarding, Dashboard, Stages/Lessons, Playground/Daily, Profile/About)
│   │       └── theme/ (Color, Neumorphism, Theme, Type)
│   └── res/
│       ├── drawable-nodpi/ (byteblox_logo.png, ic_launcher_foreground.png)
│       ├── mipmap-*/ (adaptive & legacy launcher icons)
│       └── raw/ (bgm_*.wav, sfx_*.wav, lottie_confetti.json)
├── Backend/
│   ├── java/com/byteblox/app/
│   │   ├── ByteBloxApplication.kt
│   │   ├── audio/ (ByteBloxAudioManager, ByteBloxTtsManager, SpeechTextFormatter)
│   │   ├── data/
│   │   │   ├── curriculum/CurriculumRepository.kt
│   │   │   ├── model/Models.kt
│   │   │   ├── remote/SyncApiService.kt
│   │   │   ├── repository/ByteBloxRepository.kt
│   │   │   └── security/SecurityUtils.kt
│   │   ├── python/ (PythonModels, PythonLexer, PythonParser, ByteBloxPythonEngine)
│   │   └── viewmodel/ByteBloxViewModel.kt
│   └── test/java/com/byteblox/app/ (Unit tests)
├── Database/
│   └── java/com/byteblox/app/data/local/
│       ├── ByteBloxDatabase.kt
│       ├── Daos.kt
│       ├── Entities.kt
│       └── PreferencesManager.kt
└── app/ (build.gradle.kts, proguard-rules.pro)
```

---

## Setup & Build Instructions

1. **Prerequisites**
   - Android Studio Ladybug (2024.2) or newer
   - JDK 17+
   - Android SDK Platform 35 (`compileSdk = 35`, `minSdk = 24`)
2. **Open Project**
   - Open `C:\Users\praka\.gemini\antigravity\scratch\ByteBlox` in Android Studio (`File → Open`).
   - Allow Android Studio / Gradle (`8.9`) to sync dependencies.
3. **Run on Emulator or Device**
   - Select an Android emulator or physical Android device (API 24+).
   - Click **Run ▶** (`app` configuration), or run from terminal:
     ```bash
     .\gradlew.bat assembleDebug
     .\gradlew.bat installDebug
     ```

---

## Testing Instructions

Run the JVM unit tests covering the sandboxed Python 3 interpreter (`ByteBloxPythonEngineTest`) and security/curriculum integrity (`SecurityAndCurriculumTest`):

```bash
.\gradlew.bat testDebugUnitTest
```

Or in Android Studio: right-click `app/src/test/java/com/byteblox/app` → **Run 'Tests in com.byteblox.app'**.
