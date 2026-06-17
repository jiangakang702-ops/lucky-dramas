package com.qdshort.luckydramas.model;

public final class DramaItem {
    public final String id;
    public final String title;
    public final String genre;
    public final String hook;
    public final int episodes;
    public final int startColor;
    public final int endColor;
    public final float reward;

    public DramaItem(String id, String title, String genre, String hook, int episodes, int startColor, int endColor, float reward) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.hook = hook;
        this.episodes = episodes;
        this.startColor = startColor;
        this.endColor = endColor;
        this.reward = reward;
    }
}
