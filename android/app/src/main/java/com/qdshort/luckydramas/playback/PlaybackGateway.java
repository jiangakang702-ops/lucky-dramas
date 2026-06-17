package com.qdshort.luckydramas.playback;

import android.app.Activity;

import com.qdshort.luckydramas.ads.AdsGateway;
import com.qdshort.luckydramas.model.DramaItem;

public final class PlaybackGateway {
    public interface UnlockCallback {
        void onResult(boolean unlocked);
    }

    private static final PlaybackGateway INSTANCE = new PlaybackGateway();

    private PlaybackGateway() {
    }

    public static PlaybackGateway getInstance() {
        return INSTANCE;
    }

    public boolean isEpisodeLocked(DramaItem drama, int episode) {
        // Mirrors the GitHub baseline behavior: early episodes are free,
        // later episodes can require a rewarded ad unlock.
        return episode > 3 && AdsGateway.getInstance().isEnabled();
    }

    public void unlockIfNeeded(Activity activity, DramaItem drama, int episode, UnlockCallback callback) {
        if (!isEpisodeLocked(drama, episode)) {
            callback.onResult(true);
            return;
        }

        AdsGateway.getInstance().showRewarded(activity, "sdk_episode_unlock", rewarded -> callback.onResult(rewarded));
    }
}
