package com.qdshort.luckydramas.model;

import android.graphics.Color;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class MockDramaCatalog {
    private static final List<DramaItem> ITEMS = build();

    private MockDramaCatalog() {
    }

    public static List<DramaItem> all() {
        return ITEMS;
    }

    public static DramaItem first() {
        return ITEMS.get(0);
    }

    private static List<DramaItem> build() {
        List<DramaItem> items = new ArrayList<>();
        items.add(new DramaItem(
                "hidden-heiress",
                "The Hidden Heiress",
                "Revenge",
                "She returns under a new name to reclaim everything that was taken.",
                68,
                Color.rgb(115, 20, 47),
                Color.rgb(5, 5, 8),
                0.35f
        ));
        items.add(new DramaItem(
                "contract-wife",
                "Contract Wife",
                "Romance",
                "A fake marriage turns into the most dangerous secret in the city.",
                72,
                Color.rgb(148, 76, 16),
                Color.rgb(8, 8, 10),
                0.30f
        ));
        items.add(new DramaItem(
                "rogue-doctor",
                "The Rogue Doctor",
                "Action",
                "A street doctor saves one patient and becomes the target of an empire.",
                64,
                Color.rgb(20, 84, 92),
                Color.rgb(5, 5, 8),
                0.32f
        ));
        items.add(new DramaItem(
                "mist-of-love",
                "Mist of Love",
                "Drama",
                "One lost memory pulls two families into an old unfinished promise.",
                56,
                Color.rgb(116, 31, 112),
                Color.rgb(6, 6, 9),
                0.25f
        ));
        return Collections.unmodifiableList(items);
    }
}
