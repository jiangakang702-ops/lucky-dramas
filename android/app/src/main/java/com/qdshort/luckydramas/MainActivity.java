package com.qdshort.luckydramas;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.qdshort.luckydramas.ads.AdsGateway;
import com.qdshort.luckydramas.model.DramaItem;
import com.qdshort.luckydramas.playback.PlaybackGateway;
import com.qdshort.luckydramas.reward.RewardStateStore;
import com.qdshort.luckydramas.ui.common.LuckyUi;
import com.qdshort.luckydramas.ui.home.SearchActivity;
import com.qdshort.luckydramas.welfare.WelfareTask;

import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private static final float WITHDRAW_TARGET = 300f;

    private LinearLayout content;
    private LinearLayout bottomNav;
    private RewardStateStore rewards;
    private List<DramaItem> dramas;
    private int selectedTab = 0;
    private DramaItem selectedDrama;
    private int selectedEpisode = 1;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        rewards = new RewardStateStore(this);
        dramas = DramaverseGateway.getInstance().getHomeFeed();
        selectedDrama = dramas.isEmpty() ? null : dramas.get(0);
        buildShell();
    }

    private void buildShell() {
        LinearLayout shell = new LinearLayout(this);
        shell.setOrientation(LinearLayout.VERTICAL);
        shell.setBackgroundColor(LuckyUi.BLACK);

        content = new LinearLayout(this);
        content.setOrientation(LinearLayout.VERTICAL);
        shell.addView(content, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f));

        bottomNav = new LinearLayout(this);
        bottomNav.setGravity(Gravity.CENTER);
        bottomNav.setPadding(LuckyUi.dp(this, 4), LuckyUi.dp(this, 4), LuckyUi.dp(this, 4), LuckyUi.dp(this, 4));
        bottomNav.setBackgroundColor(Color.rgb(12, 13, 16));
        shell.addView(bottomNav, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LuckyUi.dp(this, 62)));

        setContentView(shell);
        renderSelectedTab();
    }

    private void renderSelectedTab() {
        content.removeAllViews();
        if (selectedTab == 0) {
            renderHome();
        } else if (selectedTab == 1) {
            renderForYou();
        } else if (selectedTab == 2) {
            renderWelfare();
        } else {
            renderProfile();
        }
        renderBottomNav();
    }

    private void renderHome() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout page = LuckyUi.page(this);
        scroll.addView(page);

        LinearLayout header = new LinearLayout(this);
        header.setGravity(Gravity.CENTER_VERTICAL);
        TextView title = LuckyUi.text(this, "LuckyDramas", 26, Color.WHITE, Typeface.BOLD);
        header.addView(title, new LinearLayout.LayoutParams(0, LuckyUi.dp(this, 48), 1f));
        TextView balance = cashBadge();
        header.addView(balance, new LinearLayout.LayoutParams(LuckyUi.dp(this, 128), LuckyUi.dp(this, 38)));
        page.addView(header);

        TextView search = LuckyUi.button(this, "Search");
        search.setOnClickListener(v -> startActivity(new Intent(this, SearchActivity.class)));
        page.addView(search, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LuckyUi.dp(this, 44)));
        page.addView(sectionTitle("Featured"));
        page.addView(featuredRail());
        page.addView(sectionTitle("All Genre"));

        for (DramaItem item : dramas) {
            page.addView(dramaRow(item));
        }

        content.addView(scroll, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
    }

    private View featuredRail() {
        HorizontalScrollView scroll = new HorizontalScrollView(this);
        scroll.setHorizontalScrollBarEnabled(false);
        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        for (DramaItem item : dramas) {
            row.addView(posterCard(item));
        }
        scroll.addView(row);
        return scroll;
    }

    private View posterCard(DramaItem item) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(LuckyUi.dp(this, 8), LuckyUi.dp(this, 8), LuckyUi.dp(this, 8), LuckyUi.dp(this, 8));
        card.setOnClickListener(v -> openDrama(item));

        FrameLayout poster = new FrameLayout(this);
        poster.setBackground(LuckyUi.poster(item.startColor, item.endColor, LuckyUi.dp(this, 10)));
        TextView label = LuckyUi.text(this, item.genre + "\n" + item.title, 18, Color.WHITE, Typeface.BOLD);
        label.setGravity(Gravity.BOTTOM | Gravity.LEFT);
        label.setPadding(LuckyUi.dp(this, 10), LuckyUi.dp(this, 10), LuckyUi.dp(this, 10), LuckyUi.dp(this, 12));
        poster.addView(label, new FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        card.addView(poster, new LinearLayout.LayoutParams(LuckyUi.dp(this, 168), LuckyUi.dp(this, 224)));

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LuckyUi.dp(this, 184), LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(0, 0, LuckyUi.dp(this, 8), 0);
        card.setLayoutParams(params);
        return card;
    }

    private View dramaRow(DramaItem item) {
        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(LuckyUi.dp(this, 10), LuckyUi.dp(this, 10), LuckyUi.dp(this, 10), LuckyUi.dp(this, 10));
        row.setBackground(LuckyUi.round(LuckyUi.SURFACE, LuckyUi.dp(this, 10), 0));
        row.setOnClickListener(v -> openDrama(item));

        View poster = new View(this);
        poster.setBackground(LuckyUi.poster(item.startColor, item.endColor, LuckyUi.dp(this, 8)));
        row.addView(poster, new LinearLayout.LayoutParams(LuckyUi.dp(this, 64), LuckyUi.dp(this, 92)));

        LinearLayout copy = new LinearLayout(this);
        copy.setOrientation(LinearLayout.VERTICAL);
        copy.setPadding(LuckyUi.dp(this, 12), 0, 0, 0);
        copy.addView(LuckyUi.text(this, item.title, 17, Color.WHITE, Typeface.BOLD));
        copy.addView(LuckyUi.text(this, item.hook, 13, LuckyUi.MUTED, Typeface.NORMAL));
        copy.addView(LuckyUi.text(this, item.episodes + " episodes  +" + money(item.reward), 13, LuckyUi.GOLD, Typeface.BOLD));
        row.addView(copy, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(0, 0, 0, LuckyUi.dp(this, 10));
        row.setLayoutParams(params);
        return row;
    }

    private void renderForYou() {
        DramaItem item = selectedDrama == null ? (dramas.isEmpty() ? null : dramas.get(0)) : selectedDrama;
        if (item == null) {
            return;
        }

        FrameLayout page = new FrameLayout(this);
        page.setBackground(LuckyUi.poster(item.startColor, item.endColor, 0));

        String lockText = PlaybackGateway.getInstance().isEpisodeLocked(item, selectedEpisode)
                ? "\nLocked: watch rewarded ad to unlock"
                : "";
        TextView title = LuckyUi.text(this, item.title + "\nEP." + selectedEpisode + lockText + "\n" + item.hook, 22, Color.WHITE, Typeface.BOLD);
        title.setPadding(LuckyUi.dp(this, 16), 0, LuckyUi.dp(this, 16), LuckyUi.dp(this, 118));
        title.setGravity(Gravity.BOTTOM | Gravity.LEFT);
        page.addView(title, new FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));

        TextView complete = LuckyUi.button(this, "Complete Watch  +" + money(item.reward));
        complete.setOnClickListener(v -> {
            PlaybackGateway.getInstance().unlockIfNeeded(this, item, selectedEpisode, unlocked -> {
                if (!unlocked) {
                    toast("Ad required to unlock");
                    return;
                }

                boolean added = rewards.completeEpisode(item.id, selectedEpisode, item.reward);
                toast(added ? "Reward added" : "Already completed");
                AdsGateway.getInstance().showInterstitial(this, "watch_complete", shown -> {
                });
                selectedEpisode = Math.min(selectedEpisode + 1, item.episodes);
                renderSelectedTab();
            });
        });
        FrameLayout.LayoutParams params = new FrameLayout.LayoutParams(FrameLayout.LayoutParams.MATCH_PARENT, LuckyUi.dp(this, 48), Gravity.BOTTOM);
        params.setMargins(LuckyUi.dp(this, 16), 0, LuckyUi.dp(this, 16), LuckyUi.dp(this, 24));
        page.addView(complete, params);

        content.addView(page, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
    }

    private void renderWelfare() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout page = LuckyUi.page(this);
        scroll.addView(page);

        page.addView(LuckyUi.text(this, "Welfare Center", 26, Color.WHITE, Typeface.BOLD));
        page.addView(balanceHero());
        for (WelfareTask task : WelfareTask.forState(rewards)) {
            page.addView(taskRow(task.title, money(task.reward), task.available ? "Claim" : "Go", v -> {
                if (task.available) {
                    claim(task.id, task.reward);
                    return;
                }
                selectedTab = 1;
                renderSelectedTab();
            }));
        }

        content.addView(scroll, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
    }

    private View balanceHero() {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(LuckyUi.dp(this, 14), LuckyUi.dp(this, 14), LuckyUi.dp(this, 14), LuckyUi.dp(this, 14));
        card.setBackground(LuckyUi.round(LuckyUi.SURFACE, LuckyUi.dp(this, 12), LuckyUi.GOLD));
        card.addView(LuckyUi.text(this, "My Balance", 14, LuckyUi.GOLD, Typeface.BOLD));
        card.addView(LuckyUi.text(this, money(rewards.balance()), 34, Color.WHITE, Typeface.BOLD));
        float remain = Math.max(0f, WITHDRAW_TARGET - rewards.balance());
        card.addView(LuckyUi.text(this, "Earn " + money(remain) + " more to withdraw $300", 13, LuckyUi.MUTED, Typeface.BOLD));

        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(0, LuckyUi.dp(this, 14), 0, LuckyUi.dp(this, 14));
        card.setLayoutParams(params);
        return card;
    }

    private View taskRow(String title, String reward, String action, View.OnClickListener listener) {
        LinearLayout row = new LinearLayout(this);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(LuckyUi.dp(this, 12), LuckyUi.dp(this, 10), LuckyUi.dp(this, 12), LuckyUi.dp(this, 10));
        row.setBackground(LuckyUi.round(LuckyUi.SURFACE, LuckyUi.dp(this, 10), 0));
        TextView copy = LuckyUi.text(this, title + "\nReward " + reward, 15, Color.WHITE, Typeface.BOLD);
        row.addView(copy, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        TextView button = LuckyUi.button(this, action);
        button.setOnClickListener(listener);
        row.addView(button, new LinearLayout.LayoutParams(LuckyUi.dp(this, 96), LuckyUi.dp(this, 42)));
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        params.setMargins(0, 0, 0, LuckyUi.dp(this, 10));
        row.setLayoutParams(params);
        return row;
    }

    private void renderProfile() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout page = LuckyUi.page(this);
        scroll.addView(page);
        page.addView(LuckyUi.text(this, "Profile", 26, Color.WHITE, Typeface.BOLD));
        page.addView(LuckyUi.spacer(this, 12));
        page.addView(LuckyUi.text(this, "Balance: " + money(rewards.balance()), 20, LuckyUi.GOLD, Typeface.BOLD));
        page.addView(LuckyUi.text(this, "Watched episodes: " + rewards.watchedCount(), 18, Color.WHITE, Typeface.NORMAL));
        page.addView(LuckyUi.text(this, "Language: English", 18, Color.WHITE, Typeface.NORMAL));
        page.addView(LuckyUi.text(this, "Privacy Policy", 18, Color.WHITE, Typeface.NORMAL));
        content.addView(scroll, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.MATCH_PARENT));
    }

    private void openDrama(DramaItem item) {
        selectedDrama = item;
        selectedEpisode = 1;
        selectedTab = 1;
        renderSelectedTab();
        toast("Opening " + item.title + " in For You preview");
    }

    private TextView sectionTitle(String value) {
        TextView title = LuckyUi.text(this, value, 20, Color.WHITE, Typeface.BOLD);
        title.setPadding(0, LuckyUi.dp(this, 18), 0, LuckyUi.dp(this, 10));
        return title;
    }

    private TextView cashBadge() {
        TextView badge = LuckyUi.text(this, money(rewards.balance()), 17, LuckyUi.GOLD, Typeface.BOLD);
        badge.setGravity(Gravity.CENTER);
        badge.setBackground(LuckyUi.round(Color.rgb(18, 18, 20), LuckyUi.dp(this, 20), LuckyUi.GOLD));
        return badge;
    }

    private void renderBottomNav() {
        bottomNav.removeAllViews();
        String[] labels = {"Home", "For You", "Welfare", "Profile"};
        for (int i = 0; i < labels.length; i++) {
            final int index = i;
            TextView tab = LuckyUi.text(this, labels[i], 12, i == selectedTab ? LuckyUi.ACCENT : LuckyUi.MUTED, Typeface.BOLD);
            tab.setGravity(Gravity.CENTER);
            tab.setOnClickListener(v -> {
                selectedTab = index;
                renderSelectedTab();
            });
            bottomNav.addView(tab, new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 1f));
        }
    }

    private void claim(String scenarioId, float amount) {
        boolean added = rewards.claimOnce(scenarioId, amount);
        toast(added ? "Claim successful" : "Already claimed");
        AdsGateway.getInstance().showInterstitial(this, scenarioId, shown -> {
        });
        renderSelectedTab();
    }

    private String money(float amount) {
        return "$ " + String.format(Locale.US, "%.2f", amount);
    }

    private void toast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
