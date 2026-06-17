package com.qdshort.luckydramas.ui.home;

import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.qdshort.luckydramas.DramaverseGateway;
import com.qdshort.luckydramas.model.DramaItem;
import com.qdshort.luckydramas.ui.common.LuckyUi;

public class SearchActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scrollView = new ScrollView(this);
        LinearLayout page = LuckyUi.page(this);
        scrollView.addView(page);

        TextView title = LuckyUi.text(this, "Top Search", 28, android.graphics.Color.WHITE, android.graphics.Typeface.BOLD);
        page.addView(title);
        page.addView(LuckyUi.spacer(this, 14));

        TextView searchBox = LuckyUi.text(this, "  Search dramas, actors, genres", 14, android.graphics.Color.WHITE, android.graphics.Typeface.BOLD);
        searchBox.setGravity(Gravity.CENTER_VERTICAL);
        searchBox.setBackground(LuckyUi.round(LuckyUi.SURFACE_2, LuckyUi.dp(this, 12), LuckyUi.ACCENT));
        page.addView(searchBox, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LuckyUi.dp(this, 48)));
        page.addView(LuckyUi.spacer(this, 18));

        for (DramaItem item : DramaverseGateway.getInstance().getHomeFeed()) {
            TextView row = LuckyUi.text(this, item.title + "\n" + item.hook, 15, android.graphics.Color.WHITE, android.graphics.Typeface.BOLD);
            row.setPadding(LuckyUi.dp(this, 12), LuckyUi.dp(this, 12), LuckyUi.dp(this, 12), LuckyUi.dp(this, 12));
            row.setBackground(LuckyUi.round(LuckyUi.SURFACE, LuckyUi.dp(this, 10), 0));
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            params.setMargins(0, 0, 0, LuckyUi.dp(this, 10));
            page.addView(row, params);
        }

        setContentView(scrollView);
    }
}
