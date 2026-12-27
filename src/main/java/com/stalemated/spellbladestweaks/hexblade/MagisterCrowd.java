package com.stalemated.spellbladestweaks.hexblade;

public final class MagisterCrowd {
    private static final int TICKS_BETWEEN_COUNTS = 20;

    private MagisterCrowd() {
    }

    public static boolean isCountTick(int tickCount, int entityId) {
        return (tickCount + entityId) % TICKS_BETWEEN_COUNTS == 0;
    }
}
