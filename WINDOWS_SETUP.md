# 🪟 Windows Setup Guide - Namma-Hasiru

Complete step-by-step instructions for setting up and running the Namma-Hasiru Android app on Windows.

---

## 📋 Prerequisites

Before starting, your friend needs:
- **Windows 10 or 11** (64-bit)
- **At least 8GB RAM** (16GB recommended)
- **20GB free disk space**
- **Administrator access**
- **Git** (for cloning)

---

## ✅ Step 1: Install Required Software

### **1.1 Install JDK 17**

1. Go to: https://www.oracle.com/java/technologies/downloads/#java17
2. Download **JDK 17** for Windows (x64)
3. Run the installer and follow prompts
4. **Remember the installation path** (usually `C:\Program Files\Java\jdk-17.x.x`)

**Verify JDK installation:**
```cmd
java -version
```
Should show: `java version "17.x.x"`

### **1.2 Install Android Studio**

1. Go to: https://developer.android.com/studio
2. Download **Android Studio** for Windows
3. Run the installer
4. Select "Standard" installation
5. Choose installation location (e.g., `C:\Program Files\Android\Android Studio`)

### **1.3 Install Git (if not already installed)**

1. Go to: https://git-scm.com/download/win
2. Download and run the installer
3. Use default settings
4. Choose "Use Git from the Windows Command Prompt"

**Verify Git:**
```cmd
git --version
```

---

## 🚀 Step 2: Clone the Repository

### **2.1 Open Command Prompt**
- Press `Win + R`
- Type `cmd` and press Enter

### **2.2 Clone the Project**
```cmd
cd Desktop
git clone https://github.com/gunanjr/Namma-Hasiru.git
cd Namma-Hasiru
```

### **2.3 Verify Files**
```cmd
dir
```
Should show folders like: `app`, `gradle`, `.github`, etc.

---

## ⚙️ Step 3: Configure Android Studio

### **3.1 Open Android Studio**
1. Launch Android Studio
2. Click **"Open"**
3. Navigate to: `C:\Users\YourUsername\Desktop\Namma-Hasiru`
4. Click **"OK"**
5. Wait for project to sync (5-10 minutes on first load)

### **3.2 Sync Gradle**
1. Android Studio will prompt to sync Gradle
2. Click **"Sync Now"**
3. Wait for download completion
4. If prompted, click **"Install Missing Platform(s)"** and confirm

### **3.3 Download Android SDK Components**
1. Go to **Tools** → **SDK Manager**
2. Ensure these are installed:
   - **Android SDK Platform 34** ✓
   - **Google Play Services** ✓
   - **Google APIs** ✓
   - **Android Emulator** ✓
3. Click **"Apply"** → **"OK"**

---

## 🔑 Step 4: Configure Google Maps API Key

### **4.1 Get Google Maps API Key**

1. Go to: https://console.cloud.google.com/
2. Sign in with Google account
3. Click on **"Select a Project"** → **"New Project"**
4. Enter name: `Namma-Hasiru`
5. Click **"Create"**
6. Wait for project creation (1-2 minutes)
7. Search for **"Maps SDK for Android"**
8. Click on it → **"Enable"**
9. Go to **Credentials** (left menu)
10. Click **"Create Credentials"** → **"API Key"**
11. Copy the API key (looks like: `AIzaSy...`)

### **4.2 Update AndroidManifest.xml**

1. In Android Studio, open file browser (left panel)
2. Navigate to: `app` → `src` → `main` → `AndroidManifest.xml`
3. Find the line with:
   ```xml
   android:value="AIzaSyDummyAPIKeyReplaceMeWithActualKey"
   ```
4. Replace `AIzaSyDummyAPIKeyReplaceMeWithActualKey` with your actual API key
5. Press `Ctrl + S` to save

Example:
```xml
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="AIzaSy_YOUR_ACTUAL_KEY_HERE_12345xyz" />
```

---

## 📁 Step 5: Configure local.properties

### **5.1 Create local.properties**

1. In Android Studio, go to **File** → **Open**
2. Navigate to project root folder
3. Look for `local.properties.template`
4. **Right-click** → **Copy**
5. **Right-click in same folder** → **Paste**
6. **Rename** to `local.properties`

### **5.2 Edit local.properties**

1. **Right-click** `local.properties` → **Open with** → **Notepad**
2. Add this line (replace with your SDK path):
   ```properties
   sdk.dir=C:\\Users\\YourUsername\\AppData\\Local\\Android\\Sdk
   ```

**Finding your SDK path:**
1. In Android Studio: **File** → **Project Structure**
2. Copy the SDK path shown
3. Paste it in local.properties (replace backslashes with double backslashes: `\` → `\\`)

3. Save and close the file

---

## 🏗️ Step 6: Build the Project

### **6.1 Build via Android Studio**

1. Click **Build** (top menu) → **Build Bundle(s)/APK(s)** → **Build APK(s)**
2. Wait for build completion (2-5 minutes)
3. Should see: **"Build successful"** at bottom

**If build fails:**
1. Click **Build** → **Clean Project**
2. Wait for completion
3. Click **Build** → **Build APK(s)** again

### **6.2 Build via Command Prompt (Alternative)**

```cmd
cd C:\Users\YourUsername\Desktop\Namma-Hasiru
gradlew.bat clean build
```

Wait for: `BUILD SUCCESSFUL`

---

## 📱 Step 7: Run the App

### **Option A: Use Android Emulator (Recommended for testing)**

#### **7.1 Create Emulator**

1. In Android Studio: **Tools** → **Device Manager**
2. Click **"Create Device"**
3. Select **"Pixel 6"** → **"Next"**
4. Select **"Android 14"** → **"Next"**
5. Give it a name (e.g., "Pixel6_API34")
6. Click **"Finish"**

#### **7.2 Run App on Emulator**

1. Click the **Play button** (▶) next to device name to start emulator
2. Wait for emulator to fully load (2-3 minutes)
3. In Android Studio: **Run** → **Run 'app'** (or press Shift+F10)
4. Select the emulator device
5. Click **"OK"**
6. App will install and launch!

### **Option B: Use Physical Android Device**

#### **7.1 Enable USB Debugging**

1. Connect Windows phone via USB cable
2. On phone: **Settings** → **About Phone** → Tap **"Build Number"** 7 times
3. Go back to **Settings** → **Developer Options** → Enable **"USB Debugging"**
4. Accept the USB debugging prompt on phone

#### **7.2 Run App**

1. In Android Studio: **Run** → **Run 'app'** (or Shift+F10)
2. Select your phone from device list
3. Click **"OK"**
4. App will install and launch on your phone!

---

## 🧪 Step 8: Test the App

Once app is running:

### **Home Tab** ✓
- [ ] Click **"Add Plant"** FAB (green button)
- [ ] Select a species from dropdown
- [ ] Click **"Take Photo"** and capture/select image
- [ ] Click **"Get Location"** to add GPS coordinates
- [ ] Click **"Save"**
- [ ] Plant appears in list

### **Map Tab** ✓
- [ ] Click **"Map"** in bottom navigation
- [ ] Should see plant markers
- [ ] Click a marker to see plant details

### **Species Tab** ✓
- [ ] Click **"Species"** in bottom navigation
- [ ] Should see 8 species cards with details
- [ ] Scroll through list

### **Profile Tab** ✓
- [ ] Click **"Profile"** in bottom navigation
- [ ] Should see statistics (total plants, survival rate, etc.)

---

## ⚠️ Troubleshooting

### **Problem: "Gradle sync failed"**
**Solution:**
1. Click **File** → **Invalidate Caches** → **Invalidate and Restart**
2. Wait for Android Studio to restart
3. Click **"Sync Now"** button that appears

### **Problem: "SDK not found"**
**Solution:**
1. Go to **File** → **Project Structure**
2. Check SDK Location path
3. If path is wrong:
   - Click **Edit** next to SDK Location
   - Browse to: `C:\Users\YourUsername\AppData\Local\Android\Sdk`
   - Click **"OK"**

### **Problem: "Emulator won't start"**
**Solution:**
1. Restart Android Studio
2. Go to **Tools** → **Device Manager**
3. Click the **Play** button again
4. If still fails, delete device and create new one

### **Problem: "Build fails with permission error"**
**Solution:**
1. Close Android Studio
2. Delete `.gradle` folder in project root
3. Delete `build` folder in project root
4. Reopen Android Studio
5. Click **"Sync Now"**
6. Try building again

### **Problem: "API key error"**
**Solution:**
1. Verify API key is correct in AndroidManifest.xml
2. Go to Google Cloud Console
3. Check if Maps SDK for Android is enabled
4. Wait 1-2 minutes for API to propagate
5. Rebuild app

---

## 📝 Important Files to Know

| File | Purpose |
|------|---------|
| `local.properties` | Android SDK path (local only, don't commit) |
| `app/build.gradle` | Dependencies and build configuration |
| `AndroidManifest.xml` | App permissions and Google Maps API key |
| `README.md` | Full project documentation |
| `QUICKSTART.md` | Cross-platform quick start |

---

## 🔄 Daily Development Workflow

After setup is complete, daily workflow is:

```cmd
# Open project
cd C:\Users\YourUsername\Desktop\Namma-Hasiru

# Make code changes in Android Studio

# Build and test
Run → Run 'app' (Shift+F10)

# Commit changes
git add .
git commit -m "Your message"
git push origin main
```

---

## 📞 Quick Command Reference

```cmd
# Navigate to project
cd C:\Users\YourUsername\Desktop\Namma-Hasiru

# Build project
gradlew.bat clean build

# Run tests
gradlew.bat test

# Check Java version
java -version

# Check Git version
git --version

# Check Gradle version
gradlew.bat --version
```

---

## ✅ Verification Checklist

After completing setup:

- [ ] JDK 17 installed (java -version shows 17.x)
- [ ] Android Studio installed and opened
- [ ] Project cloned successfully
- [ ] Gradle synced without errors
- [ ] SDK components downloaded
- [ ] Google Maps API key obtained
- [ ] local.properties configured with SDK path
- [ ] AndroidManifest.xml updated with API key
- [ ] App builds successfully
- [ ] App runs on emulator or device
- [ ] Can add a plant and see it in list
- [ ] Map tab shows plant location marker

---

## 🎉 You're Ready!

Once all steps are complete, the app is fully functional and ready for development!

**Next steps:**
- Explore the code
- Make modifications
- Test features
- Push to GitHub when done
- Consider deploying to Google Play Store (future)

---

## 📚 Additional Resources

- **Android Developer Guide**: https://developer.android.com/docs
- **Kotlin Documentation**: https://kotlinlang.org/docs/
- **Google Maps Documentation**: https://developers.google.com/maps/documentation/android-sdk
- **Room Database Guide**: https://developer.android.com/training/data-storage/room

---

**Happy coding! 🌳**

Questions? Check README.md or QUICKSTART.md for more details.
