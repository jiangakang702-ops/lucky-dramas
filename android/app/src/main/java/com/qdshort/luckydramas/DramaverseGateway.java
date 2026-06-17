package com.qdshort.luckydramas;

import android.content.Context;
import android.text.TextUtils;

import com.qdshort.luckydramas.model.DramaItem;
import com.qdshort.luckydramas.model.MockDramaCatalog;

import java.util.List;

public final class DramaverseGateway {
    private static final DramaverseGateway INSTANCE = new DramaverseGateway();

    private boolean ready;
    private String status = "Not initialized";

    private DramaverseGateway() {
    }

    public static DramaverseGateway getInstance() {
        return INSTANCE;
    }

    public void initialize(Context context) {
        String appId = BuildConfig.DRAMAVERSE_APP_ID.trim();
        String securityKey = BuildConfig.DRAMAVERSE_SECURITY_KEY.trim();

        if (TextUtils.isEmpty(appId) || TextUtils.isEmpty(securityKey)) {
            ready = false;
            status = "Preview mode: missing Dramaverse credentials";
            return;
        }

        // Learning milestone: this is where PSSDK.init(...) will be wired.
        ready = true;
        status = "Dramaverse credentials present";
    }

    public boolean isReady() {
        return ready;
    }

    public String getStatus() {
        return status;
    }

    public List<DramaItem> getHomeFeed() {
        // Real implementation will call PSSDK.requestFeedList.
        return MockDramaCatalog.all();
    }
}
