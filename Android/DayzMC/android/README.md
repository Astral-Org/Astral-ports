# DayzMC for Android (Astral-droid port)

[![android-build](https://github.com/Astral-Org/Astral-ports/actions/workflows/android-build.yml/badge.svg)](https://github.com/Astral-Org/Astral-ports/actions/workflows/android-build.yml)

Android port of the [DayzMC](https://github.com/Astral-Org/DayzMC) launcher —
a native **Jetpack Compose / Material 3** app in Kotlin that reproduces the
desktop launcher's flows, theming and data formats.

The desktop launcher is built on GPUI (`gpui-kit`), which has no Android
backend, so the UI layer is re-implemented natively with Compose M3 while the
launcher's *behavior* (startup routing, data files, auth chain) is ported 1:1.

## Screens & flow

Identical to desktop (`Docs/routing/STARTUP_FLOW.md`):

```
Login (Welcome -> Microsoft device-code / Offline / "Not now")
  -> Engine Select ("Rust Engine" / "Java Engine")
  -> Main Dashboard ("Create an instance", "Import from launcher", account card)
```

Routing flags live in `launcher.conf` exactly like on desktop:

| `LOGINSCREEN_SKIPPED` | `ENGINEPAGE_SELECTED` | First screen |
| :--- | :--- | :--- |
| `"0"` and no active session | any | **Login** |
| `"1"` | `"0"` | **Engine Select** |
| `"1"` | `"1"` | **Main Dashboard** |

## Source mapping (desktop Rust -> Android Kotlin)

| Desktop (`source/src/`) | Android (`app/src/main/java/org/astralorg/dayzmc/`) | Notes |
| :--- | :--- | :--- |
| `data.rs` (paths, `launcher.conf`, `settings.json`) | `data/DataFolder.kt` | Same INI format, same keys, atomic `.tmp` writes |
| `data.rs` (`Users/*.json`) | `data/Sessions.kt` | Exact JSON field names (`Token`, `Session`, `UUID`, `COOKIE`, `loggedin`, `sessionid`, `user_microsoft`, `user_offline`, `user_elyby`) |
| `auth.rs` (MS device-code -> XBL -> XSTS -> MC) | `auth/MicrosoftAuth.kt` | Same client ID & scopes; `AuthSessionStore` writes `session.json` |
| `main.rs` + `app.rs` (startup, window) | `MainActivity.kt` | Compose `NavHost` instead of GPUI window |
| `ui/theme` (M3 dark Baseline palette in `client/java/mod.rs`) | `ui/theme/Theme.kt` | All 22 color constants ported verbatim |
| `ui/components/m3_pill.rs`, `split_pill.rs` | `ui/components/Components.kt` | `M3Pill`, `SplitPill`, `SectionLabel` |
| `ui/screens/login/*` | `ui/login/LoginScreens.kt` | Same copy strings |
| `ui/screens/mode_select/mod.rs` | `ui/engine/EngineSelectScreen.kt` | Rust/Java split cards |
| `client/java/mod.rs` (dashboard header) | `ui/dashboard/DashboardScreen.kt` | Actions are stubbed on desktop too |
| `launcher/*`, `client/*` (install/download pipeline) | — (future work) | Stubs upstream; not yet ported |

## Data folder on Android

`context.filesDir/dayz-mc/` (app-private storage):

```
dayz-mc/
├── launcher.conf
├── settings.json
├── session.json
└── Users/
    ├── login_session.json
    └── stored_session.json
```

Files are byte-compatible with the desktop layout (`Docs/data/DATA_FOLDER.md`).

## Downloads & CI

Prebuilt APKs are attached to every [GitHub
Release](https://github.com/Astral-Org/Astral-ports/releases) tagged
`dayzmc-android-*` (debug builds — enable "install unknown apps" to sideload).

Every push/PR touching `Android/**` runs the
[`android-build`](../../actions/workflows/android-build.yml) workflow, which
compiles the debug APK and publishes it as a workflow artifact
(`DayzMC-debug-apk`). Releases are cut from `main`, so a release APK always
matches a green `main` build.

## Building

Requirements: Android Studio Ladybug (or newer) with SDK 35, JDK 17+.

```bash
# Android Studio: open the android/ directory and press Run.

# CLI:
cd Android/DayzMC/android
./gradlew :app:assembleDebug
# APK -> app/build/outputs/apk/debug/app-debug.apk
```

- `applicationId`: `org.astralorg.dayzmc`, `minSdk` 26, `targetSdk`/`compileSdk` 35.
- No secrets required; Microsoft auth uses the same public client ID as desktop
  (`f74a930e-d3ad-4aa5-89ce-d04a0b1f9539`, device-code flow).

## Status

Implemented: onboarding flow, Microsoft device-code auth chain (device code ->
token polling -> XBL -> XSTS -> Minecraft services -> profile), offline login,
`launcher.conf` / `settings.json` / session persistence, M3 dark theming,
engine select, dashboard.

Not yet ported (stubbed upstream as well): version manifest download, instance
install pipeline, actual game launching (Java engine needs a runtime strategy
on Android, e.g. PojavLauncher-style JRE; Rust engine needs Horizon for ARM).

## License

GPL-3.0-or-later, same as upstream DayzMC. See `LICENSE` and the `NOTICE`
note in the upstream repo: this project is an independent implementation,
not affiliated with Mojang or Microsoft.
