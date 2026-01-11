# Basic Alarm

A monorepo containing a simple Android alarm clock app and its marketing website.

## Repository Structure

```
/
├── apps/
│   ├── android/          # Android Studio project (Kotlin + Jetpack Compose)
│   └── web/              # Next.js marketing website
└── README.md             # This file
```

---

## Android App

### Overview

**Basic Alarm** is a simple, reliable alarm clock app for Android. It focuses on doing one thing well: waking you up on time.

### Features

- ⏰ Create unlimited alarms with custom times
- 🏷️ Add labels to identify your alarms
- 🔁 Set repeat days (Mon-Sun) for recurring alarms
- 📳 Toggle vibration per alarm
- 😴 Snooze for 9 minutes
- 🔔 Full-screen alarm notification that works on lock screen
- 🔄 Alarms persist after device restart
- 🎨 Material 3 design with dynamic colors

### Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose with Material 3
- **Database:** Room
- **Architecture:** MVVM with Repository pattern
- **Scheduling:** AlarmManager with exact alarms

### Requirements

- Android Studio Hedgehog (2023.1.1) or newer
- Android SDK 34
- Kotlin 1.9.20+
- Minimum Android version: API 26 (Android 8.0)

### Running the Android App

1. Open Android Studio
2. Select **File → Open** and navigate to `/apps/android`
3. Wait for Gradle sync to complete
4. Connect an Android device or start an emulator
5. Click **Run** (▶️) or press `Shift + F10`

### Building a Release APK

```bash
cd apps/android
./gradlew assembleRelease
```

The APK will be at `app/build/outputs/apk/release/app-release.apk`

### Building a Signed Release AAB (for Play Store)

1. **Create a keystore** (if you don't have one):
   ```bash
   keytool -genkey -v -keystore release-key.jks -keyalg RSA -keysize 2048 -validity 10000 -alias release
   ```

2. **Create `keystore.properties`** in `/apps/android`:
   ```properties
   storeFile=release-key.jks
   storePassword=your_store_password
   keyAlias=release
   keyPassword=your_key_password
   ```

3. **Update `app/build.gradle.kts`** to include signing config:
   ```kotlin
   signingConfigs {
       create("release") {
           val keystorePropertiesFile = rootProject.file("keystore.properties")
           val keystoreProperties = Properties().apply {
               load(FileInputStream(keystorePropertiesFile))
           }
           storeFile = file(keystoreProperties["storeFile"] as String)
           storePassword = keystoreProperties["storePassword"] as String
           keyAlias = keystoreProperties["keyAlias"] as String
           keyPassword = keystoreProperties["keyPassword"] as String
       }
   }

   buildTypes {
       release {
           signingConfig = signingConfigs.getByName("release")
           // ... existing config
       }
   }
   ```

4. **Build the AAB**:
   ```bash
   cd apps/android
   ./gradlew bundleRelease
   ```

   The AAB will be at `app/build/outputs/bundle/release/app-release.aab`

---

## Marketing Website

### Overview

A modern landing page for Basic Alarm built with Next.js 14 and Tailwind CSS.

### Features

- 🏠 Home page with hero, features, how-it-works, and FAQ sections
- 📖 How It Works page with setup guide
- 🔒 Privacy Policy page
- 📱 Responsive design
- 🌙 Dark mode support
- 🔍 SEO optimized with meta tags and Open Graph
- 🎯 "Coming Soon" banner when Play Store link is not available

### Tech Stack

- **Framework:** Next.js 14 (App Router)
- **Language:** TypeScript
- **Styling:** Tailwind CSS
- **Fonts:** Outfit, JetBrains Mono

### Running the Website Locally

```bash
cd apps/web
npm install
npm run dev
```

Open [http://localhost:3000](http://localhost:3000) in your browser.

### Building for Production

```bash
cd apps/web
npm run build
npm start
```

### Environment Variables

Create a `.env.local` file in `/apps/web`:

```env
# Play Store URL - set to actual URL when available, or "TBD" for coming soon banner
NEXT_PUBLIC_PLAY_STORE_URL=TBD
```

When you have a Play Store listing:
```env
NEXT_PUBLIC_PLAY_STORE_URL=https://play.google.com/store/apps/details?id=com.example.basicalarm
```

### Deploying to Vercel

1. Push your code to GitHub
2. Go to [vercel.com](https://vercel.com) and sign in
3. Click **New Project** and import your repository
4. Set the **Root Directory** to `apps/web`
5. Add environment variable:
   - `NEXT_PUBLIC_PLAY_STORE_URL` = `TBD` (or your actual Play Store URL)
6. Click **Deploy**

**Custom Domain Setup:**
1. Go to your project settings in Vercel
2. Navigate to **Domains**
3. Add your custom domain
4. Update your DNS records as instructed

---

## Play Store Launch Checklist

Before submitting to Google Play Console:

### Required Assets

- [ ] **App Icon**: 512x512px PNG (no transparency, no rounded corners)
- [ ] **Feature Graphic**: 1024x500px JPG or PNG
- [ ] **Screenshots**: 
  - Minimum 2 screenshots per device type
  - Phone: 16:9 or 9:16 aspect ratio
  - Recommended: 1080x1920px or similar
- [ ] **Short Description**: Max 80 characters
- [ ] **Full Description**: Max 4000 characters

### Content & Privacy

- [ ] **Privacy Policy URL**: Deploy website and use `https://yourdomain.com/privacy`
- [ ] **App Category**: Tools or Productivity
- [ ] **Content Rating**: Complete the content rating questionnaire
- [ ] **Target Audience**: Select appropriate age group
- [ ] **Ads Declaration**: Declare "No ads"
- [ ] **Data Safety**: Complete the data safety form
  - No data collected
  - No data shared with third parties

### App Content Declarations

In the **App Content** section:
- [ ] Target age group: All ages (no restricted content)
- [ ] News app: No
- [ ] Contains ads: No
- [ ] Access to data: Local storage only

### Technical Requirements

- [ ] Signed AAB file (not APK)
- [ ] `minSdk` 26 or higher
- [ ] `targetSdk` 34 (latest required by Play Store)
- [ ] ProGuard/R8 enabled for release builds
- [ ] All permissions declared in manifest

### Testing Recommendations

- [ ] Test on multiple devices/Android versions
- [ ] Test alarm firing with screen off
- [ ] Test alarm persistence after reboot
- [ ] Test exact alarm permission flow on Android 12+
- [ ] Test notification permission on Android 13+
- [ ] Verify alarm works with battery optimization disabled

---

## Android OS Caveats & How They're Handled

### Exact Alarm Permission (Android 12+)

**Issue:** Starting with Android 12, apps need `SCHEDULE_EXACT_ALARM` permission to use exact alarms.

**Solution:** 
- Permission declared in manifest
- UI banner shown when permission not granted
- Deep link to settings provided for easy enablement
- Falls back gracefully (user is warned)

### Battery Optimization

**Issue:** Many OEMs (Samsung, Xiaomi, Huawei, etc.) aggressively kill background apps.

**Solution:**
- Using `setExactAndAllowWhileIdle()` for maximum reliability
- Foreground service with high-priority notification
- Documentation provided for users to disable battery optimization
- Boot receiver to reschedule alarms after restart

### Notification Permission (Android 13+)

**Issue:** Apps must request POST_NOTIFICATIONS permission at runtime.

**Solution:**
- Permission requested on first launch with explanation dialog
- App continues to work but warns user about missing functionality

### Full-Screen Notifications

**Issue:** Alarm needs to show over lock screen.

**Solution:**
- Activity configured with `showWhenLocked`, `turnScreenOn`, `showOnLockScreen`
- High-priority notification channel
- Full-screen intent in notification
- `USE_FULL_SCREEN_INTENT` permission declared

### Doze Mode

**Issue:** Android's Doze mode can delay alarm delivery.

**Solution:**
- Using `setExactAndAllowWhileIdle()` which bypasses Doze restrictions
- Foreground service keeps alarm playing reliably

---

## Project Architecture

### Android App

```
com.example.basicalarm/
├── BasicAlarmApp.kt         # Application class, notification channel setup
├── MainActivity.kt          # Main entry point, navigation host
├── alarm/
│   ├── AlarmReceiver.kt     # BroadcastReceiver for alarm triggers
│   ├── AlarmScheduler.kt    # AlarmManager scheduling logic
│   ├── AlarmService.kt      # Foreground service for alarm playback
│   └── BootReceiver.kt      # Reschedule alarms after reboot
├── data/
│   ├── Alarm.kt             # Room entity
│   ├── AlarmDao.kt          # Data Access Object
│   ├── AlarmDatabase.kt     # Room database
│   └── AlarmRepository.kt   # Repository pattern
└── ui/
    ├── AlarmViewModel.kt    # ViewModel for alarm operations
    ├── theme/Theme.kt       # Material 3 theme
    ├── home/HomeScreen.kt   # Main alarm list screen
    ├── edit/EditAlarmScreen.kt  # Add/edit alarm screen
    ├── alarm/AlarmRingingActivity.kt  # Full-screen alarm UI
    └── permissions/PermissionScreen.kt  # Permission handling UI
```

### Website

```
apps/web/src/
├── app/
│   ├── layout.tsx           # Root layout with header/footer
│   ├── page.tsx             # Home page
│   ├── globals.css          # Global styles
│   ├── how-it-works/page.tsx
│   └── privacy/page.tsx
├── components/
│   ├── Header.tsx
│   ├── Footer.tsx
│   ├── ComingSoonBanner.tsx
│   └── DownloadButton.tsx
└── lib/
    └── config.ts            # Play Store URL configuration
```

---

## License

This project is provided as-is for educational purposes.

---

## Support

For questions or issues:
- Website: [basicalarm.app](https://basicalarm.app)
- Email: contact@basicalarm.app

