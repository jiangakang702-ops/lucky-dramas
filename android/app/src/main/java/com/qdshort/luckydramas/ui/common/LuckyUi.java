package com.qdshort.luckydramas.ui.common;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

public final class LuckyUi {
    public static final int BLACK = Color.rgb(8, 9, 11);
    public static final int SURFACE = Color.rgb(20, 22, 27);
    public static final int SURFACE_2 = Color.rgb(28, 31, 38);
    public static final int ACCENT = Color.rgb(255, 58, 132);
    public static final int GOLD = Color.rgb(255, 211, 86);
    public static final int MUTED = Color.rgb(165, 166, 172);

    private LuckyUi() {
    }

    public static LinearLayout page(Context context) {
        LinearLayout page = new LinearLayout(context);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setPadding(dp(context, 14), dp(context, 38), dp(context, 14), dp(context, 88));
        page.setBackgroundColor(BLACK);
        return page;
    }

    public static TextView text(Context context, String value, int sizeSp, int color, int style) {
        TextView text = new TextView(context);
        text.setText(value);
        text.setTextColor(color);
        text.setTextSize(sizeSp);
        text.setTypeface(Typeface.DEFAULT, style);
        text.setIncludeFontPadding(true);
        return text;
    }

    public static TextView button(Context context, String value) {
        TextView button = text(context, value, 14, Color.WHITE, Typeface.BOLD);
        button.setGravity(Gravity.CENTER);
        button.setBackground(round(ACCENT, dp(context, 10), 0));
        return button;
    }

    public static GradientDrawable round(int color, int radiusPx, int strokeColor) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(radiusPx);
        if (strokeColor != 0) {
            drawable.setStroke(1, strokeColor);
        }
        return drawable;
    }

    public static GradientDrawable poster(int startColor, int endColor, int radiusPx) {
        GradientDrawable drawable = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{startColor, endColor}
        );
        drawable.setCornerRadius(radiusPx);
        return drawable;
    }

    public static View spacer(Context context, int heightDp) {
        View spacer = new View(context);
        spacer.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(context, heightDp)));
        return spacer;
    }

    public static int dp(Context context, int value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }
}
