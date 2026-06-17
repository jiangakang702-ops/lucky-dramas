# GitHub Baseline Map

This Android learning project follows the structure of
`luckymatch-web3/luckydramas`, but starts with mock adapters so the product
loop is understandable before real SDK integration.

## What Has Been Implemented

| GitHub baseline concept | Local learning file |
| --- | --- |
| Application startup SDK init | `LuckyDramasApplication.java` |
| Dramaverse SDK wrapper | `DramaverseGateway.java` |
| TopOn ads manager | `ads/AdsGateway.java` |
| Episode lock/unlock flow | `playback/PlaybackGateway.java` |
| Main tab shell | `MainActivity.java` |
| Splash screen | `ui/login/SplashActivity.java` |
| Search entry | `ui/home/SearchActivity.java` |
| Local reward state | `reward/RewardStateStore.java` |
| Welfare task rules | `welfare/WelfareTask.java` |
| Drama model/feed | `model/DramaItem.java`, `model/MockDramaCatalog.java` |
| Shared UI helpers | `ui/common/LuckyUi.java` |
| Gradle Android app config | `app/build.gradle` |
| Manifest activities/permissions | `AndroidManifest.xml` |

## Current Product Loop

1. Splash opens the app.
2. Home shows mock short dramas.
3. Tapping a drama moves the user to the For You preview.
4. `PlaybackGateway` decides whether an episode needs ad unlock.
5. Completing a watch adds a reward once and advances to the next episode.
6. Welfare shows balance, withdraw target, daily claim, watch task, and task availability.
7. Profile shows balance and watched count.

## Why Mock Adapters Exist First

The GitHub baseline depends on formal Dramaverse credentials, license assets,
TopOn placement IDs, Android SDK tooling, Java 17, and signing setup. For a
learning project, putting all of that first makes the first milestone too
heavy.

The mock adapters keep the same boundaries:

- `DramaverseGateway` will later call `PSSDK.init`, `requestFeedList`, and
  `createDetailFragment`.
- `AdsGateway` will later call TopOn splash, interstitial, and rewarded video
  APIs.
- `PlaybackGateway` already mirrors the "free early episodes, locked later
  episodes" decision used by short-drama apps. Its mock path unlocks directly
  until TopOn is enabled.
- `WelfareTask` centralizes task rules so Product can change task strategy
  without digging through page rendering code.

This is normal company practice: define stable interfaces first, then replace
mock implementations with production integrations.

## Next Milestones

1. Install Java 17, Android Studio, Android SDK 36, and Gradle.
2. Build the current app with `gradle assembleDebug`.
3. Replace `DramaverseGateway.getHomeFeed()` with `PSSDK.requestFeedList`.
4. Replace For You preview with `PSSDK.createDetailFragment`.
5. Replace `AdsGateway.showRewarded()` with TopOn rewarded ads.
6. Add release signing through local or CI secrets.
