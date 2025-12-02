# 📱 Xcode Build Steps - Follow EXACTLY

## 🎯 The framework is ready! Now do these steps in Xcode:

---

## Step 1: Clean Build Folder (CRITICAL!)

### In Xcode Menu:
```
Product → Clean Build Folder
```

### Or Keyboard Shortcut:
```
⇧⌘K (Shift + Command + K)
```

### Wait for:
```
"Clean Finished" message at the top
```

---

## Step 2: Select iOS Simulator (NOT Physical Device!)

### Top Toolbar - Device Dropdown

**Look at the top toolbar next to the Run button**  
You'll see something like: `iosApp > ann's iPhone`

**Click on "ann's iPhone"** - This opens the device menu

### Select a Simulator:

Look for devices with these indicators:
- ✅ Monitor/screen icon
- ✅ Word "Simulator" in name  
- ✅ iOS version number

**Good choices:**
```
✅ iPhone 15 Pro      (Simulator)
✅ iPhone 15          (Simulator)  
✅ iPhone 14 Pro      (Simulator)
✅ iPhone 14          (Simulator)
✅ iPad Pro 12.9"     (Simulator)
```

**DO NOT select:**
```
❌ ann's iPhone (your physical device)
❌ Any device WITHOUT "Simulator" or monitor icon
```

---

## Step 3: Build First (Recommended)

Before running, just build to see if it works:

### Menu:
```
Product → Build
```

### Or Keyboard:
```
⌘B (Command + B)
```

### Wait for build to complete (30-60 seconds)

### Expected:
```
✅ "Build Succeeded" message
```

If build fails, check the error in the Issue Navigator (⌘5)

---

## Step 4: Run

If build succeeded:

### Click Run Button:
```
▶️ (Top left corner)
```

### Or Keyboard:
```
⌘R (Command + R)
```

### Expected Result:
1. ✅ Simulator app launches
2. ✅ Your app icon appears
3. ✅ App opens showing Home screen
4. ✅ You see 6 feature cards

---

## 🐛 If You Still Get stableprop Error

### The Aggressive Clean Method:

1. **Close Xcode completely**
   - Xcode → Quit Xcode (⌘Q)

2. **Run this in Terminal:**
```bash
cd /Users/expertapps/Desktop/AndroidStudioProjects/IOSTest

# Delete ALL Xcode caches
rm -rf ~/Library/Developer/Xcode/DerivedData
rm -rf ~/Library/Caches/com.apple.dt.Xcode
rm -rf ~/Library/Caches/org.swift.swiftpm
rm -rf ~/Library/org.swift.swiftpm

# Delete local builds
rm -rf iosApp/build
rm -rf iosApp/.build

# Rebuild framework
./run_ios.sh
```

3. **In Xcode (after it opens):**
   - Product → Clean Build Folder (⇧⌘K)
   - Select iPhone Simulator
   - Product → Build (⌘B)
   - If successful, then Run (⌘R)

---

## 🔍 Checking the Device Selection

### Make sure you see this in the toolbar:

```
✅ CORRECT:
iosApp > iPhone 15 Pro (Simulator)
     or
iosApp > iPhone 15

❌ WRONG:
iosApp > ann's iPhone
     or
iosApp > My iPhone
```

---

## 💡 Why This Matters

**Physical Device** (ann's iPhone):
- Requires code signing
- May not be connected
- Different architecture requirements
- Causes timeout errors

**Simulator**:
- No signing needed
- Always available
- Fast to build
- Easy to debug

---

## ✅ What Should Happen

### After Run (⌘R):

1. **Xcode builds** (30-60 seconds)
   - You'll see progress in the top bar
   - "Building... ComposeApp"

2. **Simulator launches**
   - iOS Simulator app opens
   - Shows a virtual iPhone

3. **App installs**
   - You'll see the app icon

4. **App opens**
   - Home screen appears
   - Shows user welcome card
   - Shows 6 feature buttons

---

## 🎯 Quick Checklist

Before clicking Run:

- [ ] Xcode is open with iosApp project
- [ ] Device dropdown shows "iPhone Simulator" (NOT physical device)
- [ ] You did Product → Clean Build Folder (⇧⌘K)
- [ ] Scheme shows "iosApp" at top

Then:
- [ ] Click Run ▶️ (or press ⌘R)

---

## 📞 If Still Failing

Please note:
1. **What device is selected** in the dropdown?
2. **Did you clean build folder** in Xcode?
3. **What exact error** appears when you click Run?

The framework is built correctly. The issue is likely:
- Using physical device instead of simulator
- Xcode cache not cleared
- Wrong simulator architecture selected

---

Try these steps exactly and let me know which step fails! 🚀


