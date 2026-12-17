# Astral-droid
Android places

Astral's Android ports, built and shipped from this repo:

| Port | Path | What it is | CI APK |
| :--- | :--- | :--- | :--- |
| DayzMC | [`Android/DayzMC/`](Android/DayzMC/README.md) | Jetpack Compose / Material 3 port of the DayzMC launcher (Microsoft auth, Discover, instances, skins) | `android-build` → `DayzMC-debug-apk` |
| Horizon | [`Android/Horizon/`](Android/Horizon/README.md) | Horizon — the Rust reimplementation of Minecraft: Java Edition — on Android (NativeActivity + Vulkan + touch controls), vendored from [10yukine/meridian](https://github.com/10yukine/meridian) | `horizon-android-build` → `Horizon-debug-apk` |

DayzMC's Engine Select *"Rust engine"* card is reserved to drive the Horizon
port; both ports share the same data-folder formats where applicable.
