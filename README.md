# kmp-template-base

> Compose Multiplatform scaffold (Android + iOS) — Koin DI, Ktor, DataStore, theme. Clone, rename, build.

[![Status](https://img.shields.io/badge/status-in%20development-orange)](#status)
[![License](https://img.shields.io/badge/license-MIT-blue)](LICENSE)
[![Kotlin](https://img.shields.io/badge/kotlin-2.2.0-blueviolet)](#stack)
[![Compose](https://img.shields.io/badge/compose%20multiplatform-1.7-green)](#stack)

## What's in the box

A minimum-viable Kotlin Multiplatform scaffold that builds **out of the box** for Android + iOS, with:

- **Convention plugins** — `kotlinMultiplatform`, `shared`, `androidApp` keep module `build.gradle.kts` to ~10 lines
- **Compose Multiplatform UI** — one Composable tree shared by Android + iOS
- **Koin DI** — single root module, easy to extend
- **Ktor HTTP client** — JSON + logging + WebSockets pre-wired
- **DataStore** — type-safe `expect`/`actual` wrapper for Android + iOS prefs
- **MVI base** — `BaseViewModel` with state/event/action channels + `DataState<T>` async wrapper
- **Theme system** — `AppTheme` with light/dark colors + Lato typography
- **Navigation skeleton** — Compose Navigation 3 with one `Home` destination

**Not included** (intentional — add yours):

- Business logic / API services
- Authentication flow / token refresh
- Firebase / push notifications (opt-in, see [Firebase setup](#optional-firebase))
- Maps / location / camera / gallery
- Real settings or onboarding screens

## Stack

| Layer | Library | Version |
| --- | --- | --- |
| Language | Kotlin | 2.2.0 |
| UI | Compose Multiplatform | 1.7.3 |
| Material | Material 3 (Compose) | 1.3.x |
| DI | Koin (KMP) | 4.0.0 |
| Networking | Ktor | 2.3.7 |
| Serialization | kotlinx.serialization | 1.6.0 |
| Storage | androidx.datastore | 1.1.1 |
| Navigation | androidx.navigation.compose | 2.8.0-alpha11 |
| Coroutines | kotlinx.coroutines | 1.8.1-Beta |
| Image | Coil 3 | 3.0.0-alpha |
| iOS bridging | Cocoapods | 1.16+ |

See [`gradle/libs.versions.toml`](gradle/libs.versions.toml) for the full curated list.

## Module layout

```
kmp-template-base/
├── androidApp/                # Android entry point (Activity, Manifest)
├── shared/                    # KMP module shared by both platforms
│   └── src/
│       ├── commonMain/        # ← put your shared business logic here
│       ├── androidMain/       # Android-only actuals
│       └── iosMain/           # iOS-only actuals
├── iosApp/                    # iOS entry point (Xcode project)
└── build-logic/convention/    # Gradle convention plugins
```

## Quickstart

### 1. Clone + rename

```bash
gh repo create my-new-app --template duonglkh/kmp-template-base --public
cd my-new-app

# Replace the placeholder namespace everywhere
find . -type f \( -name '*.kt' -o -name '*.kts' -o -name '*.xml' -o -name '*.toml' \
        -o -name '*.swift' -o -name '*.xcconfig' -o -name '*.pbxproj' \
        -o -name 'Podfile*' -o -name '*.properties' \) \
  -exec sed -i '' 's/com\.hidev\.kmptemplate/com.your.namespace/g' {} +

# Rename folder structure
find . -type d -name kmptemplate -path '*/com/hidev/*' \
  | while read d; do mv "$d" "$(dirname "$d")/your_namespace"; done

# Set your project name + display name
sed -i '' 's/kmp-template-base/my-new-app/' settings.gradle.kts
sed -i '' 's/KMP Template/My New App/' \
  androidApp/src/androidMain/res/values/strings.xml \
  iosApp/Configuration/Config.xcconfig
```

### 2. Build Android

```bash
./gradlew :androidApp:assembleDebug
# APK at androidApp/build/outputs/apk/debug/
```

Or open the project root in Android Studio and Run.

### 3. Build iOS

```bash
cd iosApp
pod install
open iosApp.xcworkspace
```

Then Cmd+R in Xcode. (Requires Xcode 15+ and CocoaPods.)

## Optional: Firebase

Firebase is **disabled by default** (no `google-services.json` shipped). To enable:

1. Download your `google-services.json` from Firebase Console → place at `androidApp/google-services.json`.
2. In `build-logic/convention/src/main/kotlin/AndroidAppConventionPlugin.kt`, uncomment the `apply(libs.findPlugin("google.services")...)` line.
3. In root `build.gradle.kts`, ensure `libs.plugins.google.services` is listed.
4. Sync gradle.

The `.gitignore` excludes `google-services.json` — never commit real Firebase configs.

## What you change before shipping

| What | Where | Notes |
| --- | --- | --- |
| Package namespace | `find … sed …` (above) | `com.hidev.kmptemplate.*` → yours |
| Project name | `settings.gradle.kts` | `rootProject.name` |
| App display name | `androidApp/.../strings.xml` + `iosApp/Configuration/Config.xcconfig` | |
| App icon | `androidApp/src/main/res/drawable/ic_launcher.xml` + iOS asset catalog | Replace placeholder triangle |
| Base URL + tokens | `shared/.../business/constants/Constants.kt`, `KtorConstants.kt` | Stub values in template |
| Bundle ID (iOS) | `iosApp/Configuration/Config.xcconfig` | `BUNDLE_ID=` |
| Signing | `androidApp/build.gradle.kts` + `iosApp` Xcode settings | Add your keystore + team |

## Status

This is a **starter scaffold**, not a framework. PRs welcome — open an issue first if it's a non-trivial change.

## Part of the `hidev` open-source ecosystem

See [duonglkh.github.io](https://duonglkh.github.io/#projects) for the full roster (`gradle-conventions-android`, `compose-onboarding`, `compose-locale-switcher`, …).

## License

MIT © 2026 Hidev (Hung Duong)
