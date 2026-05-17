# Namma-Hasiru - Plantation Tracker App

## 🌱 Project Overview

**Namma-Hasiru** is an innovative Android application designed to track and manage tree plantation activities. It helps green volunteers monitor the survival rate of seeds and saplings they plant, turning one-time plantation events into long-term sustainability missions.

### Vision
A mobile platform that combines ecological stewardship with community participation, ensuring that "Tree Planting" leads to actual "Tree Growing."

---

## 🎯 Key Features

### 1. **New Plant Registration**
- Capture plant photos using the device camera
- Record GPS location using FusedLocationProviderClient
- Select species from a curated database
- Add soil type and plantation notes
- Automatic 90-day reminder scheduling

### 2. **Status Updates**
- Update plant health status (Healthy, Growing, Struggling, Dead)
- Record plant height progression
- Health score tracking
- Photo documentation of growth progress
- Detailed notes for each update

### 3. **Tree Map**
- View all planted saplings on an interactive Google Map
- Real-time location-based visualization
- Clustering of plantation sites
- Tap to view plant details

### 4. **Species Guide**
- Database of 8+ species with success rates
- Soil type recommendations
- Water and sunlight requirements
- Growth rate information
- Real-time benefits and uses

### 5. **Survival Analytics**
- Village-wide survival rate calculation
- Individual plant health tracking
- Species success statistics
- Data-driven insights for best practices

### 6. **Notifications**
- 90-day reminder to check plant status
- WorkManager-based background tasks
- Daily plantation reports
- Customizable notification preferences

---

## 🛠️ Technical Stack

### Architecture
- **MVVM Pattern** with Jetpack components
- **Coroutines** for asynchronous operations
- **Flow** for reactive data streams

### Database
- **Room Database** for local persistence
- 4 main tables: Plants, Status Updates, Species Guide, Notifications
- Automatic migrations

### Location Services
- **Google Play Services** for precise GPS tagging
- FusedLocationProviderClient for efficient location updates
- Address resolution from coordinates

### Notifications & Background Tasks
- **WorkManager** for reliable scheduled reminders
- 90-day automatic check-up reminders
- Daily report generation

### Maps
- **Google Maps API** for visualization
- Marker clustering for large datasets
- Real-time zoom and pan features

### UI Framework
- **Material Design 3** components
- **Fragment-based** navigation
- **ViewBinding** for type-safe views
- **RecyclerView** with custom adapters
- **ConstraintLayout** for responsive design

### Image Handling
- **Glide** for efficient image loading
- **FileProvider** for secure file sharing
- Camera integration via intent

---

## 📦 Installation & Setup

### Prerequisites
- Android Studio Flamingo or newer
- Android SDK 24 (API level 24) or higher
- Java Development Kit (JDK) 17
- Google Maps API Key

### Step 1: Clone the Repository
```bash
git clone https://github.com/yourusername/Namma-Hasiru.git
cd Namma-Hasiru
```

### Step 2: Copy Local Properties
```bash
cp local.properties.template local.properties
```

Edit `local.properties` and add your SDK path:
```properties
sdk.dir=/path/to/android/sdk
```

### Step 3: Add Google Maps API Key
1. Get your API key from [Google Cloud Console](https://console.cloud.google.com/)
2. Open `app/src/main/AndroidManifest.xml`
3. Replace the placeholder API key:
```xml
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="YOUR_ACTUAL_API_KEY_HERE" />
```

### Step 4: Build and Run
```bash
# Using Android Studio
1. Open the project in Android Studio
2. Sync Gradle files (File > Sync Now)
3. Connect an Android device or start an emulator
4. Click Run (Shift + F10)

# Using command line
./gradlew build
./gradlew installDebug
```

---

## 📱 App Structure

```
Namma-Hasiru/
├── app/
│   ├── src/
│   │   └── main/
│   │       ├── java/com/nammahasiru/plantation/
│   │       │   ├── PlantationApplication.kt
│   │       │   ├── database/
│   │       │   │   ├── Entities.kt
│   │       │   │   ├── Daos.kt
│   │       │   │   └── PlantationDatabase.kt
│   │       │   ├── ui/
│   │       │   │   ├── activities/
│   │       │   │   ├── fragments/
│   │       │   │   └── adapters/
│   │       │   ├── workers/
│   │       │   └── utils/
│   │       ├── res/
│   │       │   ├── layout/
│   │       │   ├── drawable/
│   │       │   ├── values/
│   │       │   ├── menu/
│   │       │   ├── navigation/
│   │       │   └── xml/
│   │       └── AndroidManifest.xml
│   ├── build.gradle
│   └── proguard-rules.pro
├── settings.gradle
├── build.gradle
└── gradle.properties
```

---

## 🔄 Data Flow

### Plant Registration Flow
```
User → Camera Intent → Photo Saved
    → GPS Location Captured → Map Preview
    → Species Selected
    → Plant Entity Created → Room DB
    → 90-day Reminder Scheduled → WorkManager
    → Success Notification
```

### Status Update Flow
```
Notification → Plant Detail View
    → Update Status Activity
    → Photo Capture (optional)
    → Health Score Set
    → StatusUpdateEntity Created → Room DB
    → Plant Entity Updated
    → Analytics Refreshed
```

---

## 📊 Database Schema

### Plants Table
```sql
- id (Primary Key)
- speciesName
- dateAdded
- latitude, longitude (GPS)
- soilType
- notes
- photoPath
- status (Healthy, Growing, Struggling, Dead)
- healthScore (0-100)
```

### Status Updates Table
```sql
- id (Primary Key)
- plantId (Foreign Key)
- updateDate
- status
- height
- notes
- photoPath
- healthScore
```

### Species Guide Table
```sql
- id (Primary Key)
- commonName
- scientificName
- description
- bestSoilType
- waterRequirement
- sunlight
- growthRate
- successRate
```

### Notifications Table
```sql
- id (Primary Key)
- plantId (Foreign Key)
- plantSpecies
- notificationType
- createdDate
- isDismissed
```

---

## ✅ Permissions Required

```xml
<!-- Location -->
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />

<!-- Camera -->
<uses-permission android:name="android.permission.CAMERA" />

<!-- Storage -->
<uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE" />
<uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" />

<!-- Notifications -->
<uses-permission android:name="android.permission.POST_NOTIFICATIONS" />

<!-- Internet (for Maps) -->
<uses-permission android:name="android.permission.INTERNET" />
```

---

## 🎨 UI/UX Design

### Color Scheme
- **Primary Green**: `#2D6A4F` - Nature-inspired, represents growth
- **Light Green**: `#52B788` - Healthy plants
- **Dark Green**: `#1B4332` - Depth and stability
- **Secondary Brown**: `#8B6F47` - Earth tones
- **Accent Gold**: `#F5D76E` - Success and achievement

### Typography
- Headlines: Bold, 20-24sp, Dark Green
- Body Text: Regular, 14-16sp, Dark Gray
- Captions: Light, 12sp, Medium Gray

### Status Colors
- **Healthy**: Green (#52B788)
- **Growing**: Light Green (#95D5B2)
- **Struggling**: Orange (#FFB703)
- **Dead**: Red (#D62828)

---

## 🔧 Dependencies

### Core Android
- androidx.appcompat:appcompat:1.6.1
- androidx.constraintlayout:constraintlayout:2.1.4
- com.google.android.material:material:1.10.0

### Database
- androidx.room:room-runtime:2.6.1
- androidx.room:room-ktx:2.6.1

### Location & Maps
- com.google.android.gms:play-services-location:21.0.1
- com.google.android.gms:play-services-maps:18.2.0

### Background Tasks
- androidx.work:work-runtime-ktx:2.8.1

### Other
- com.github.bumptech.glide:glide:4.16.0
- org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3

See `app/build.gradle` for the complete dependency list.

---

## 🧪 Testing

### Unit Tests
```bash
./gradlew test
```

### Instrumented Tests
```bash
./gradlew connectedAndroidTest
```

### Build and Lint
```bash
./gradlew check
```

---

## 📈 Future Enhancements

- [ ] Cloud synchronization with Firebase
- [ ] Community leaderboards
- [ ] AI-powered plant health diagnosis
- [ ] Social sharing of plantation achievements
- [ ] Offline mode with sync
- [ ] Multi-language support
- [ ] Advanced analytics dashboard
- [ ] Integration with environmental agencies
- [ ] Gamification features
- [ ] Weather-based notifications

---

## 🤝 Contributing

We welcome contributions! Please follow these steps:

1. Fork the repository
2. Create a feature branch: `git checkout -b feature/amazing-feature`
3. Commit changes: `git commit -m 'Add amazing feature'`
4. Push to branch: `git push origin feature/amazing-feature`
5. Open a Pull Request

### Code Style
- Follow [Kotlin Coding Conventions](https://kotlinlang.org/docs/coding-conventions.html)
- Use meaningful variable names
- Add comments for complex logic
- Keep functions small and focused

---

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

---

## 👥 Team

**Namma-Hasiru** (Kannada: "Our Green Journey") is built with ❤️ for environmental sustainability.

---

## 🌍 Impact Goals

- **Ecological Stewardship**: Ensure that tree planting leads to actual tree growth
- **Citizen Science**: Create a database of species success rates by region
- **Climate Action**: Contribute to India's carbon sequestration goals (Net Zero)
- **Community Engagement**: Empower green volunteers with data-driven insights

---

## 📞 Support

For issues, feature requests, or questions:
- Open an [GitHub Issue](https://github.com/yourusername/Namma-Hasiru/issues)
- Email: contact@namma-hasiru.app

---

## 🙏 Acknowledgments

- Android Architecture Components team
- Google Play Services team
- Material Design team
- All contributors and testers

---

**"Plant today, prosper tomorrow. Track every growth, ensure every survival."** 🌳
