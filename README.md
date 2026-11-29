<div align="center">

# PoolMusic Beta

**A Pure Black (`#000000`) AMOLED Android music client with direct YouTube Music integration, synchronized lyrics, and offline playback.**

[![Automated Build](https://img.shields.io/github/actions/workflow/status/OWNER/REPO/build-poolmusic-beta.yml?style=for-the-badge&label=CI%20Build&color=000000)](../../actions)
[![Latest Release](https://img.shields.io/github/v/release/OWNER/REPO?style=for-the-badge&label=Release&color=FF0033)](../../releases/latest)
[![Platform](https://img.shields.io/badge/Platform-Android%208.0%2B-000000?style=for-the-badge&logo=android&logoColor=white)](#)
[![Theme](https://img.shields.io/badge/Theme-Pure%20Black%20AMOLED-000000?style=for-the-badge)](#)

</div>

---

## Overview

**PoolMusic Beta** is an open-source, Jetpack Compose Material 3 Android music player engineered around a true **Pure Black (`#000000`)** interface for OLED/AMOLED displays. Built on a modern Kotlin Multiplatform architecture, it connects directly to YouTube Music for seamless streaming while providing local caching and offline downloads without bloat.

---

## Key Features

* **True Pure Black (`#000000`) Interface:** Zero-gray AMOLED surfaces across the player, library, navigation bars, and modals to maximize contrast and battery efficiency.
* **Direct YouTube Music Integration:** Sign in with your account to access personalized mixes, saved playlists, albums, artists, and search results in real time.
* **Offline Playback & Local Downloads:** Download tracks and playlists directly to local storage for uninterrupted offline listening with background audio support.
* **Synchronized Lyrics & Audio Engine:** Real-time synced lyrics view, gapless playback, sleep timer, playback speed/pitch controls, and native Opus decoding (`libopus`).
* **Independent Package (`com.poolmusic.beta`):** Installs cleanly alongside any other music clients on your device without signature or package conflicts.
* **Automated CI/CD Releases:** Every build is compiled automatically via GitHub Actions with SHA-256 checksum verification and full build logs attached to each release.

---

## Installation

1. Open the [**Releases**](../../releases) page of this repository.
2. Expand the **Assets** section on the latest release.
3. Download the `PoolMusic-Beta-YYYYMMDD_HHMMSS.apk` file.
4. Open the APK on your Android device and allow installation from your browser or file manager if prompted.

> **Integrity Verification:** Every release includes the exact `SHA-256` checksum and full Gradle compilation log (`build-log-*.txt`) so you can verify package authenticity before installing.

---

## Architecture & Tech Stack

| Component | Technology |
| :--- | :--- |
| **UI Framework** | Jetpack Compose & Material Design 3 |
| **Architecture** | Kotlin Multiplatform (`:androidApp`, `:shared`, `:opusDecoder`) |
| **Audio Decoding** | Media3 / ExoPlayer + Native JNI `libopus` |
| **Theme Engine** | Dynamic Material You with Pure Black AMOLED (`#000000`) default |
| **CI/CD Pipeline** | GitHub Actions (JDK 21 Temurin + Gradle Automated Releases) |

---

## Building from Source

If you want to compile the APK locally instead of using the automated GitHub Actions releases:

```bash
# Clone the repository
git clone --recurse-submodules [https://github.com/OWNER/REPO.git](https://github.com/OWNER/REPO.git)
cd REPO

# Build the Android debug APK
chmod +x gradlew
./gradlew :androidApp:assembleFossDebug
