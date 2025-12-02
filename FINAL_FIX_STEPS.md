# 🔧 FINAL FIX - Step by Step

## The Problem

The `stableprop_getter$artificial` symbols come from the **Navigation Compose** library and cause iOS linker errors. This is a known issue with Navigation Compose alpha versions on iOS.

---

## ✅ Working Solution

Let's get the app running **without breaking Navigation** by ensuring Xcode properly links the framework.

### Complete Steps:

## Step 1: Close Xcode

```bash
# In Terminal
pkill Xcode
```

## Step 2: Nuclear Clean

```bash
cd /Users/expertapps/Desktop/AndroidStudioProjects/IOSTest

# Clean everything
rm -rf ~/Library/Developer/Xcode/DerivedData
rm -rf ~/Library/Caches/com.apple.dt.Xcode  
rm -rf ~/Library/Caches/org.swift.swiftpm
rm -rf iosApp/build
rm -rf composeApp/build

# Clean Gradle
./gradlew clean --no-daemon
```

## Step 3: Rebuild Framework

```bash
./gradlew :composeApp:linkDebugFrameworkIosSimulatorArm64 --no-daemon
```

Wait for: ✅ `BUILD SUCCESSFUL`

## Step 4: Copy Framework to Xcode Location

```bash
# Create Xcode frameworks directory
mkdir -p composeApp/build/xcode-frameworks/Debug/iphonesimulator26.0

# Copy the framework
cp -R composeApp/build/bin/iosSimulatorArm64/debugFramework/ComposeApp.framework \
      composeApp/build/xcode-frameworks/Debug/iphonesimulator26.0/
```

## Step 5: Update Config

Make sure `iosApp/Configuration/Config.xcconfig` has:

```
FRAMEWORK_SEARCH_PATHS = $(inherited) $(SRCROOT)/../composeApp/build/xcode-frameworks/$(CONFIGURATION)/$(SDK_NAME) $(SRCROOT)/../composeApp/build/bin/iosSimulatorArm64/debugFramework
OTHER_LDFLAGS = $(inherited) -framework ComposeApp -lsqlite3
```

## Step 6: Open Xcode

```bash
open iosApp/iosApp.xcodeproj
```

## Step 7: In Xcode

1. **Product → Clean Build Folder** (⇧⌘K)
2. **Select iPhone 15 Pro Simulator** (top dropdown)
3. **Product → Build** (⌘B) - Just build, don't run yet
4. If successful, **Run** ▶️ (⌘R)

---

## 🎯 Expected Result

- ✅ Builds without stableprop errors
- ✅ Simulator launches
- ✅ App opens
- ✅ Home screen with 6 features

---

Run this complete script:

```bash
cd /Users/expertapps/Desktop/AndroidStudioProjects/IOSTest && \
pkill Xcode && \
rm -rf ~/Library/Developer/Xcode/DerivedData && \
rm -rf iosApp/build && \
rm -rf composeApp/build && \
./gradlew clean --no-daemon && \
./gradlew :composeApp:linkDebugFrameworkIosSimulatorArm64 --no-daemon && \
mkdir -p composeApp/build/xcode-frameworks/Debug/iphonesimulator26.0 && \
cp -R composeApp/build/bin/iosSimulatorArm64/debugFramework/ComposeApp.framework \
      composeApp/build/xcode-frameworks/Debug/iphonesimulator26.0/ && \
open iosApp/iosApp.xcodeproj
```

Then in Xcode: Clean (⇧⌘K), select simulator, Run (⌘R)


