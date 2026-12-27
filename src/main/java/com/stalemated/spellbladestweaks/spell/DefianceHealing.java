package com.stalemated.spellbladestweaks.spell;

public final class DefianceHealing {
    private DefianceHealing() {
    }

    public static float healing(float amount) {
        return Math.max(0.0F, amount);
    }
}
