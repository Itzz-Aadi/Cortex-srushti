# 🚀 Cortex Quick Start Guide

**Get up and running in 30 minutes**

---

## 📋 Prerequisites Checklist

Before you start, make sure you have:

- [ ] **Android Studio** (Hedgehog 2023.1.1 or later)
- [ ] **JDK 11** or higher
- [ ] **Git** (for version control)
- [ ] **Internet connection** (for dependencies and API calls)

---

## ⚡ 5-Minute Setup

### Step 1: Open the Project (2 minutes)

```bash
# Already in the project directory
cd C:/Users/aadit/AndroidStudioProjects/MyApplication

# Open in Android Studio
# File → Open → Select this directory
```

### Step 2: Sync Dependencies (2 minutes)

1. Android Studio will prompt to sync Gradle
2. Click **"Sync Now"**
3. Wait for dependencies to download (~2-3 minutes)

### Step 3: Get API Keys (1 minute registration, instant approval)

Create a `local.properties` file in the root directory:

```properties
# CoinGecko (Crypto prices - FREE)
COINGECKO_API_KEY=demo

# Alpha Vantage (Stock prices - FREE)
ALPHAVANTAGE_API_KEY=demo

# NewsAPI (News feed - FREE)
NEWS_API_KEY=demo
```

**Note**: Use "demo" for now. Real keys take 5 minutes to get (see below).

---

## 🎯 Run the App (Right Now!)

### Option 1: Use an Emulator

1. Click **Tools → Device Manager**
2. Create new device (Pixel 6, API 33)
3. Click **Run** ▶️
4. App launches in ~30 seconds

### Option 2: Use Your Phone

1. Enable **Developer Options** on your Android phone
2. Enable **USB Debugging**
3. Connect via USB
4. Click **Run** ▶️
5. App installs and launches

---

## 🔑 Get Real API Keys (5 Minutes Total)

### CoinGecko (2 minutes)

```
1. Go to: https://www.coingecko.com/en/api
2. Click "Get Your Free API Key"
3. Sign up (email + password)
4. Copy your API key
5. Paste in local.properties
```

### Alpha Vantage (2 minutes)

```
1. Go to: https://www.alphavantage.co/support/#api-key
2. Enter your email
3. Click "GET FREE API KEY"
4. Check your email
5. Copy key, paste in local.properties
```

### NewsAPI (1 minute)

```
1. Go to: https://newsapi.org/register
2. Fill simple form
3. Click "Submit"
4. Copy key from dashboard
5. Paste in local.properties
```

---

## 📁 Project Structure Overview

```
Cortex/
├── app/
│   ├── src/main/java/com/
│   │   └── cortex/app/         ← Your code goes here
│   │       ├── MainActivity.kt  ← App entry point
│   │       ├── FlappyBirdGame.kt (legacy, can delete)
│   │       └── FlappyBirdScreen.kt (legacy, can delete)
│   └── build.gradle.kts        ← Dependencies
├── gradle/
│   └── libs.versions.toml      ← Dependency versions
├── README.md                   ← Main documentation
├── CORTEX_ARCHITECTURE.md      ← System design
├── CORTEX_ROADMAP.md           ← 18-month plan
├── IMPLEMENTATION_STATUS.md    ← Progress tracking
└── QUICKSTART.md               ← This file
```

---

## 🎨 Your First Change (Test the Setup)

### 1. Open MainActivity.kt

Located at: `app/src/main/java/com/cortex/app/MainActivity.kt`

### 2. Change the content

```kotlin
// Find this line:
FlappyBirdScreen()

// Replace with:
Text("Welcome to Cortex! 🚀", fontSize = 32.sp)
```

### 3. Run the app

Click **Run** ▶️ and see your change!

---

## 📚 Next Steps (Choose Your Path)

### Path 1: Follow the Roadmap (Recommended)

```
1. Read: CORTEX_ROADMAP.md
2. Week 1: Create multi-module structure
3. Week 2: Implement authentication
4. Week 3: Integrate market data APIs
5. Week 4: Build dashboard
```

### Path 2: Build a Feature First

```
Start with something simple:
1. Create a Bitcoin price ticker
2. Show real-time BTC price from CoinGecko
3. Update every 10 seconds
4. Display on main screen
```

### Path 3: Explore the Architecture

```
1. Read: CORTEX_ARCHITECTURE.md
2. Understand the system design
3. Set up database (Room)
4. Create first API service (Retrofit)
5. Build authentication flow
```

---

## 🛠️ Essential Commands

### Build the app

```bash
./gradlew assembleDebug
```

### Run tests

```bash
./gradlew test
```

### Check for updates

```bash
./gradlew dependencyUpdates
```

### Clean build

```bash
./gradlew clean build
```

---

## 🐛 Common Issues & Solutions

### Issue: "Sync failed"

**Solution**:

```bash
# Delete .gradle folder
rm -rf .gradle/
./gradlew clean build
```

### Issue: "SDK not found"

**Solution**:

- Open Android Studio → Tools → SDK Manager
- Install Android SDK 34
- Sync again

### Issue: "Out of memory"

**Solution**:
Add to `gradle.properties`:

```properties
org.gradle.jvmargs=-Xmx4096m
```

### Issue: "App won't install"

**Solution**:

```bash
# Uninstall existing version
adb uninstall com.cortex.app
# Try installing again
```

---

## 📖 Learning Resources

### Official Docs

- [Jetpack Compose Tutorial](https://developer.android.com/jetpack/compose/tutorial)
- [Kotlin Basics](https://kotlinlang.org/docs/getting-started.html)
- [Hilt Dependency Injection](https://developer.android.com/training/dependency-injection/hilt-android)

### Video Tutorials

- **Philipp Lackner** (YouTube) - Android development
- **Coding in Flow** (YouTube) - Jetpack Compose
- **Stevdza-San** (YouTube) - Modern Android

### Key Technologies to Learn

1. **Jetpack Compose** - Modern UI toolkit
2. **Kotlin Coroutines** - Async programming
3. **Hilt** - Dependency injection
4. **Retrofit** - Networking
5. **Room** - Database

---

## 🎯 Week 1 Challenge

Build a simple feature to test your setup:

### Challenge: Bitcoin Price Display

**Goal**: Show live Bitcoin price on screen

**Steps**:

1. Create `CoinGeckoApi` interface (Retrofit)
2. Make API call to get BTC price
3. Display on screen with Compose
4. Update every 10 seconds

**Time**: 1-2 hours  
**Difficulty**: Beginner  
**What you'll learn**: API integration, Coroutines, Compose UI

---

## 💬 Get Help

### When Stuck:

1. **Check docs**: Look in `CORTEX_ARCHITECTURE.md`
2. **Google it**: Most issues have solutions online
3. **Stack Overflow**: Search for error messages
4. **Android Docs**: Official documentation

### Before Asking for Help:

- [ ] Read the error message fully
- [ ] Check you're using the right API key
- [ ] Try cleaning and rebuilding
- [ ] Check your internet connection
- [ ] Make sure dependencies are synced

---

## ✅ Setup Verification Checklist

Make sure everything works:

- [ ] Android Studio opens the project
- [ ] Gradle sync completes successfully
- [ ] No red errors in build files
- [ ] App builds (`./gradlew assembleDebug`)
- [ ] App runs on emulator/device
- [ ] You can see the app UI
- [ ] You can modify code and see changes
- [ ] API keys are configured (at least demo keys)

If all checked ✅ - **You're ready to build Cortex!** 🚀

---

## 🎉 What You've Accomplished

In 30 minutes, you:

- ✅ Set up a production-ready Android project
- ✅ Configured enterprise-grade dependencies
- ✅ Got API keys for real market data
- ✅ Ran the app on your device
- ✅ Made your first code change
- ✅ Ready to build features

---

## 🚀 Your Development Journey

```
Week 1  : Set up project (DONE!) → Build first screen
Week 2  : Authentication system → User can login
Week 3  : Market data integration → Show live prices
Week 4  : Portfolio tracking → Connect to Binance
Week 5-8: Dashboard, Charts, News feed
Month 3 : MVP complete! 🎉
```

---

## 📌 Quick Reference

### Important Files

```
MainActivity.kt          - App entry point
build.gradle.kts         - Dependencies
local.properties         - API keys (never commit!)
README.md                - Full documentation
CORTEX_ARCHITECTURE.md   - System design
CORTEX_ROADMAP.md        - Development plan
```

### Key Packages to Create

```
com.cortex.app.
├── core.network         - Retrofit, API services
├── core.data            - Repositories, data sources
├── core.domain          - Use cases, business logic
├── core.ui              - Shared UI components
├── feature.auth         - Login, register screens
├── feature.dashboard    - Main dashboard
├── feature.portfolio    - Portfolio screens
└── feature.market       - Market data, charts
```

### Essential Dependencies (Already Added!)

```
✅ Retrofit - Networking
✅ Hilt - Dependency injection
✅ Room - Database
✅ Compose - UI
✅ Coroutines - Async
✅ Navigation - Screen navigation
✅ Coil - Image loading
✅ MPAndroidChart - Charts
```

---

<div align="center">

## 🎊 Welcome to Cortex Development!

**You're now ready to build the future of financial trading apps.**

[📖 Read Full Docs](./README.md) · [🏗️ See Architecture](./CORTEX_ARCHITECTURE.md) · [🗺️ View Roadmap](./CORTEX_ROADMAP.md)

**Next Action**: Start building your first feature! 🚀

</div>
