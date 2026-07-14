package com.growthdummy.demo;

import java.util.List;

/** Extra helper (build variant 3). */
public final class HabitStats {

    private HabitStats() {
    }

    public static int count(List<Habit> items) {
        return items == null ? 0 : items.size();
    }
}
