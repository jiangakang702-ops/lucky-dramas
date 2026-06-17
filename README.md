# LuckyDramas Learning Project

LuckyDramas is a learning project based on the public Android short-drama
reference project `luckymatch-web3/luckydramas`.

The goal of this repository is not only to copy an app, but to learn how a
short-drama product is designed, scoped, implemented, checked, and prepared for
real SDK integration.

## What Is Included

- `android/`: the main native Android learning track.
- `src/`: an earlier Next.js web MVP retained for product and UI exploration.
- Product notes and SDK integration notes under `android/*.md`.

## Android Status

The Android app currently includes:

- Splash page
- Home page
- Search page
- For You playback preview
- Welfare task page
- Profile page
- Local reward state
- Mock Dramaverse content adapter
- Mock ad adapter for debug learning mode

The app can build and run on an Android emulator.

```bash
cd android
./gradlew assembleDebug
```

The debug APK is generated at:

```text
android/app/build/outputs/apk/debug/app-debug.apk
```

## Current Learning Boundary

The project intentionally keeps the Dramaverse SDK and TopOn ad SDK behind small
gateway classes first. This makes the product structure easy to understand
before adding real credentials, certificates, release signing, SDK callbacks,
and store packaging.

Important gateway files:

- `android/app/src/main/java/com/qdshort/luckydramas/DramaverseGateway.java`
- `android/app/src/main/java/com/qdshort/luckydramas/ads/AdsGateway.java`
- `android/app/src/main/java/com/qdshort/luckydramas/playback/PlaybackGateway.java`
- `android/app/src/main/java/com/qdshort/luckydramas/reward/RewardStateStore.java`

## Validation

Recently verified:

- Android debug build passes.
- Android app installs and opens on `Pixel6-API34`.
- Home, Search, For You, Welfare, and Profile pages render.
- Basic watch reward flow updates local balance.
- Web MVP TypeScript check and production build pass.

## Not Production Ready Yet

Before release, the project still needs:

- Real Dramaverse SDK integration
- Real TopOn or AdMob ad SDK integration
- Server-side user, reward, anti-fraud, and withdrawal logic
- Privacy policy and user agreement
- Release signing and AAB packaging
- Full Android lint and automated tests
- Store listing assets and review materials
