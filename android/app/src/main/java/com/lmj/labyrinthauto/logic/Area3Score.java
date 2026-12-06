package com.lmj.labyrinthauto.logic;

/** Raw area-3 score. A missing count is not a zero count. */
public final class Area3Score {
    private Area3Score() {}
    public static boolean checkpoint(int current, int next) {
        return current == 30601 && next == 30701;
    }
    public static long score(int units, int relics) {
        return units < 0 || relics < 0 ? -1L : units + 2L * relics;
    }
    public static boolean shouldRetreat(long score, int minimum) {
        return minimum > 0 && score >= 0 && score < minimum;
    }
}
