# Quick Start Guide for Namma-Hasiru

## 🚀 Getting Started in 5 Minutes

### 1. **Clone and Setup**
```bash
git clone https://github.com/yourusername/Namma-Hasiru.git
cd Namma-Hasiru
cp local.properties.template local.properties
```

### 2. **Configure SDK**
Edit `local.properties` and add your Android SDK path:
```properties
sdk.dir=/path/to/android/sdk
```

### 3. **Add Google Maps API Key**
- Visit [Google Cloud Console](https://console.cloud.google.com/)
- Create or select a project
- Enable Maps SDK for Android
- Create an API key
- Add to `AndroidManifest.xml`:
```xml
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="YOUR_API_KEY" />
```

### 4. **Build and Run**
```bash
# In Android Studio: File → Sync Now
# Then: Run → Run 'app'

# Or from terminal:
./gradlew build
./gradlew installDebug
adb shell am start -n com.nammahasiru.plantation/.ui.activities.MainActivity
```

## 📱 Main Features

### Home Screen
- View all planted trees
- Survival statistics
- Quick add plant button

### Add New Plant
- Take photo of the sapling
- Capture GPS coordinates
- Select species from guide
- Set soil type

### Tree Map
- View all plants on Google Map
- Click markers for details
- Real-time location tracking

### Species Guide
- 8+ species database
- Success rates
- Growing conditions
- Benefits

### Profile
- Personal statistics
- Survival rate
- Impact summary

## ⚙️ Key Configurations

### Permissions (Auto-handled on Android 6.0+)
- Location (fine & coarse)
- Camera
- Storage
- Notifications

### Database
- Automatically initialized on first run
- Located in app's private directory
- Automatic schema migrations

### Notifications
- 90-day reminders via WorkManager
- Runs even when app is closed
- Battery-efficient background processing

## 🐛 Troubleshooting

### Maps Not Showing?
- Verify API key in AndroidManifest.xml
- Check internet permission enabled
- Ensure device has Play Services

### Permissions Issues?
- Grant location permission when prompted
- Enable camera permission for photos
- Allow storage access for images

### Database Errors?
- Clear app cache: Settings → Apps → Namma-Hasiru → Storage → Clear Cache
- Uninstall and reinstall app
- Check device storage space

## 📚 Important Files

- `README.md` - Complete project documentation
- `app/build.gradle` - Dependencies and build config
- `AndroidManifest.xml` - App permissions and components
- `app/src/main/res/navigation/nav_graph.xml` - Fragment navigation
- `gradle.properties` - Gradle configuration

## 🔑 API Keys Needed

1. **Google Maps API Key** (required for map features)
   - Get from [Google Cloud Console](https://console.cloud.google.com/)
   - Enable "Maps SDK for Android"
   - Restrict to Android apps with your app's SHA-1 fingerprint

## 📊 App Architecture

```
MainActivity (Single Activity)
    ├── HomeFragment (Plant list & stats)
    ├── MapFragment (Google Map visualization)
    ├── SpeciesGuideFragment (Database of species)
    └── ProfileFragment (User stats)

Supporting Activities:
    ├── AddPlantActivity (Register new plant)
    ├── PlantDetailActivity (View plant info)
    └── UpdateStatusActivity (Update plant health)
```

## 🧪 Testing Your Build

1. **Open Home Screen** → Should show empty state
2. **Tap Add Plant** → Camera should open
3. **Take Photo** → Preview should show
4. **Tap Get Location** → Should show coordinates
5. **Save Plant** → Should appear in list
6. **Check Map** → Plant marker should appear
7. **View Species** → Should show 8 species

## 💾 Data Storage

- **Database**: Room Database (SQLite)
- **Photos**: App cache directory
- **Preferences**: Android SharedPreferences
- **All data persists** after app close

## 📞 Need Help?

Check these resources:
1. README.md for detailed documentation
2. Android Studio's built-in error messages
3. GitHub Issues for known problems
4. Logcat output (View → Tool Windows → Logcat)

---

**Happy planting! 🌱 Every tree counts toward a greener future!**
