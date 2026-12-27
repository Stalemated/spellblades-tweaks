package com.stalemated.spellbladestweaks.spell;

public final class DeathchillFreeze {
    private DeathchillFreeze() {
    }

    public static boolean canFreeze(int remainingFireTicks) {
        return remainingFireTicks <= 0;
    }
}
