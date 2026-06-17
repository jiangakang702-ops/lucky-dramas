package com.qdshort.luckydramas.ads;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;

import com.qdshort.luckydramas.BuildConfig;

public final class AdsGateway {
    private static final AdsGateway INSTANCE = new AdsGateway();

    public interface RewardedCallback {
        void onFinished(boolean rewarded);
    }

    public interface InterstitialCallback {
        void onFinished(boolean shown);
    }

    private boolean enabled;

    private AdsGateway() {
    }

    public static AdsGateway getInstance() {
        return INSTANCE;
    }

    public void initialize(Context context) {
        enabled = !TextUtils.isEmpty(BuildConfig.TOPON_APP_ID)
                && !TextUtils.isEmpty(BuildConfig.TOPON_APP_KEY);
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void showRewarded(Activity activity, String scenarioId, RewardedCallback callback) {
        // Learning milestone: debug preview can reward without TopOn. Release
        // builds must never fake ad completion because rewards affect revenue.
        if (callback != null) {
            callback.onFinished(BuildConfig.DEBUG && !enabled);
        }
    }

    public void showInterstitial(Activity activity, String scenarioId, InterstitialCallback callback) {
        // Later this method becomes the real ATInterstitial flow.
        if (callback != null) {
            callback.onFinished(false);
        }
    }
}
