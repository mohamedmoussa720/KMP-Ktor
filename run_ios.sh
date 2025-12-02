#!/bin/bash

echo "🧹 Cleaning builds..."
cd "$(dirname "$0")"

# Clean Gradle
./gradlew clean

# Clean Xcode
rm -rf ~/Library/Developer/Xcode/DerivedData/iosApp-*
rm -rf iosApp/build
rm -rf composeApp/build/xcode-frameworks

echo ""
echo "🔨 Building iOS framework..."
./gradlew :composeApp:linkDebugFrameworkIosSimulatorArm64

if [ $? -eq 0 ]; then
    echo ""
    echo "✅ Framework built successfully!"
    echo ""
    echo "📱 Opening Xcode..."
    echo ""
    echo "⚠️  IN XCODE:"
    echo "1. Product → Clean Build Folder (⇧⌘K)"
    echo "2. Select iPhone Simulator (NOT physical device)"
    echo "3. Click Run ▶️"
    echo ""
    
    open iosApp/iosApp.xcodeproj
else
    echo ""
    echo "❌ Framework build failed!"
    exit 1
fi


