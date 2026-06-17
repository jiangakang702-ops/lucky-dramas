package com.qdshort.luckydramas.reward;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

import java.util.HashSet;
import java.util.Set;

public final class RewardStateStore {
    private static final String PREFS = "luckydramas_cache";
    private static final String KEY_BALANCE = "reward_balance";
    private static final String KEY_BALANCE_CENTS = "reward_balance_cents";
    private static final String KEY_CLAIMED = "claimed_rewards";
    private static final String KEY_WATCHED = "watched_episodes";

    private final SharedPreferences prefs;

    public RewardStateStore(Context context) {
        prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public float balance() {
        if (prefs.contains(KEY_BALANCE_CENTS)) {
            return prefs.getLong(KEY_BALANCE_CENTS, 0L) / 100f;
        }
        return round(prefs.getFloat(KEY_BALANCE, 0f));
    }

    public void addBalance(float amount) {
        if (!isValidAmount(amount)) {
            return;
        }
        long nextCents = Math.max(0L, balanceCents() + toCents(amount));
        prefs.edit().putLong(KEY_BALANCE_CENTS, nextCents).apply();
    }

    public boolean claimOnce(String scenarioId, float amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        Set<String> claimed = readSet(KEY_CLAIMED);
        if (claimed.contains(scenarioId)) {
            return false;
        }
        claimed.add(scenarioId);
        writeSet(KEY_CLAIMED, claimed);
        addBalance(amount);
        return true;
    }

    public boolean completeEpisode(String dramaId, int episode, float reward) {
        if (!isValidAmount(reward)) {
            return false;
        }
        String key = dramaId + ":" + episode;
        Set<String> watched = readSet(KEY_WATCHED);
        if (watched.contains(key)) {
            return false;
        }
        watched.add(key);
        writeSet(KEY_WATCHED, watched);
        addBalance(reward);
        return true;
    }

    public int watchedCount() {
        return readSet(KEY_WATCHED).size();
    }

    private Set<String> readSet(String key) {
        Set<String> result = new HashSet<>();
        String raw = prefs.getString(key, "");
        if (TextUtils.isEmpty(raw)) {
            return result;
        }
        for (String part : raw.split(",")) {
            if (!TextUtils.isEmpty(part)) {
                result.add(part);
            }
        }
        return result;
    }

    private void writeSet(String key, Set<String> values) {
        StringBuilder builder = new StringBuilder();
        for (String value : values) {
            if (builder.length() > 0) {
                builder.append(",");
            }
            builder.append(value);
        }
        prefs.edit().putString(key, builder.toString()).apply();
    }

    private long balanceCents() {
        if (prefs.contains(KEY_BALANCE_CENTS)) {
            return prefs.getLong(KEY_BALANCE_CENTS, 0L);
        }
        return toCents(prefs.getFloat(KEY_BALANCE, 0f));
    }

    private boolean isValidAmount(float amount) {
        return !Float.isNaN(amount) && !Float.isInfinite(amount) && amount > 0f;
    }

    private long toCents(float amount) {
        return Math.max(0L, Math.round(amount * 100f));
    }

    private float round(float value) {
        return Math.round(value * 100f) / 100f;
    }
}
