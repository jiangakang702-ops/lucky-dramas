# LuckyDramas Android Learning Track

This directory is the native Android line based on the GitHub baseline
`luckymatch-web3/luckydramas`.

The first milestone intentionally keeps Dramaverse and TopOn as small adapter
classes with mock behavior. This lets us learn the Android product structure
before turning on heavy third-party SDKs, credentials, certificates, and store
packaging.

## Baseline Alignment

- Package: `com.qdshort.luckydramas`
- Min SDK: 23
- Target SDK: 36
- Main pages: Splash, Home, For You, Welfare, Profile, Search
- Business loop: browse dramas -> watch -> earn reward -> welfare tasks
- Future SDKs: Dramaverse PSSDK, TopOn mediation ads

## How To Build

Use the project wrapper so every machine uses the same Gradle version:

```bash
cd android
./gradlew assembleDebug
```

The debug APK is generated at:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## Current Learning Boundary

The app can already build as a native Android debug package. Dramaverse and
TopOn are represented by small gateway classes for now:

- `DramaverseGateway` returns mock drama data.
- `AdsGateway` simulates rewarded and interstitial ads.
- `PlaybackGateway` owns the rule for free episodes and ad-gated episodes.
- `WelfareTask` owns the welfare task list shown in the app.

This shape matches the GitHub baseline without requiring production SDK
credentials on day one.

## Next Steps

1. Install Android Studio and Android SDK 36.
2. Run `./gradlew assembleDebug` from this directory.
3. Replace the mock `DramaverseGateway` with the real PSSDK calls.
4. Replace the mock `AdsGateway` with the real TopOn implementation.
5. Add release signing only through local secrets or CI secrets.
