package com.qdshort.luckydramas.ui.login;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.qdshort.luckydramas.MainActivity;
import com.qdshort.luckydramas.ui.common.LuckyUi;

public class SplashActivity extends AppCompatActivity {
    private final Handler launchHandler = new Handler(Looper.getMainLooper());
    private final Runnable openHome = () -> {
        startActivity(new Intent(this, MainActivity.class));
        finish();
        applyNoTransition();
    };

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        FrameLayout root = new FrameLayout(this);
        root.setBackgroundColor(LuckyUi.BLACK);

        LinearLayout brand = new LinearLayout(this);
        brand.setOrientation(LinearLayout.VERTICAL);
        brand.setGravity(Gravity.CENTER);

        TextView logo = LuckyUi.text(this, "Lucky", 34, android.graphics.Color.WHITE, android.graphics.Typeface.BOLD);
        TextView mark = LuckyUi.text(this, "Dramas", 34, LuckyUi.ACCENT, android.graphics.Typeface.BOLD);
        TextView caption = LuckyUi.text(this, "Watch. Earn. Repeat.", 14, LuckyUi.MUTED, android.graphics.Typeface.NORMAL);
        caption.setGravity(Gravity.CENTER);

        brand.addView(logo);
        brand.addView(mark);
        brand.addView(caption);
        root.addView(brand, new FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));

        setContentView(root);

        launchHandler.postDelayed(openHome, 900);
    }

    @Override
    protected void onDestroy() {
        launchHandler.removeCallbacks(openHome);
        super.onDestroy();
    }

    @SuppressWarnings("deprecation")
    private void applyNoTransition() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            overrideActivityTransition(Activity.OVERRIDE_TRANSITION_OPEN, 0, 0);
            return;
        }
        overridePendingTransition(0, 0);
    }
}
