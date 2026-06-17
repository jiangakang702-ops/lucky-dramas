package com.qdshort.luckydramas;

import android.app.Application;

import com.qdshort.luckydramas.ads.AdsGateway;

public class LuckyDramasApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();

        // Same responsibility as the GitHub baseline:
        // initialize content and ads once at process startup.
        DramaverseGateway.getInstance().initialize(this);
        AdsGateway.getInstance().initialize(this);
    }
}
