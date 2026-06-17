package com.qdshort.luckydramas.welfare;

import com.qdshort.luckydramas.reward.RewardStateStore;

public final class WelfareTask {
    public final String id;
    public final String title;
    public final float reward;
    public final boolean available;

    private WelfareTask(String id, String title, float reward, boolean available) {
        this.id = id;
        this.title = title;
        this.reward = reward;
        this.available = available;
    }

    public static WelfareTask[] forState(RewardStateStore rewards) {
        return new WelfareTask[]{
                new WelfareTask("daily_check_in", "Daily Check-in", 1f, true),
                new WelfareTask("watch_one", "Watch 1 episode", 2f, rewards.watchedCount() >= 1),
                new WelfareTask("watch_three", "Watch 3 episodes", 5f, rewards.watchedCount() >= 3)
        };
    }
}
