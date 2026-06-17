# SDK Integration Plan

This file documents the exact places where the current mock Android learning
project should be connected to the GitHub baseline SDK behavior.

## Dramaverse

Current mock boundary:

- `DramaverseGateway.initialize(Context)`
- `DramaverseGateway.getHomeFeed()`
- `MainActivity.renderForYou()`

Production replacement:

1. Enable dependency in `app/build.gradle`:
   `implementation 'com.bytedance.dramaverse:pssdk:1.9.0.2'`
2. Add required support dependencies from the GitHub baseline if missing.
3. Replace `DramaverseGateway.initialize` with `PSSDK.init(...)`.
4. Replace `getHomeFeed()` with async feed APIs:
   - `PSSDK.requestFeedList`
   - `PSSDK.requestNewDrama`
   - `PSSDK.requestPopularDrama`
   - `PSSDK.searchDrama`
5. Replace the For You mock player with `PSSDK.createDetailFragment`.

## Episode Locking

Current mock boundary:

- `PlaybackGateway.isEpisodeLocked(...)`
- `PlaybackGateway.unlockIfNeeded(...)`

Production replacement:

1. Keep `isEpisodeLocked` logic thin.
2. In the real `IdleDetailPageListener`:
   - implement `isNeedBlock`
   - implement `showAdIfNeed`
3. On rewarded ad success, call `ShortPlayBlockResultListener.onShortPlayUnlocked()`.

## TopOn Ads

Current mock boundary:

- `AdsGateway.initialize(Context)`
- `AdsGateway.showRewarded(...)`
- `AdsGateway.showInterstitial(...)`

Production replacement:

1. Enable TopOn dependencies in `app/build.gradle`.
2. Initialize `ATSDK` using `TOPON_APP_ID` and `TOPON_APP_KEY`.
3. Preload rewarded and interstitial ads.
4. Replace mock callbacks with:
   - `ATRewardVideoAd`
   - `ATInterstitial`
   - `ATSplashAd`
5. Keep all placement IDs in local Gradle properties or CI secrets.

## Reward Safety

Current MVP behavior:

- Rewards are stored in `SharedPreferences`.

Production behavior:

- Balance must move to a backend.
- Client should send watch/ad completion events.
- Server validates the event and writes balance transactions.
- Withdrawal should be server-side with risk checks.
