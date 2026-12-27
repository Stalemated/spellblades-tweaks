package com.stalemated.spellbladestweaks.spell;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DefianceHealingTest {
    @Test
    void aHitBelowOneDoesNotHurtThroughDefiance() {
        assertEquals(0.0F, DefianceHealing.healing(-0.35F));
    }

    @Test
    void biggerHitsHealTheSameAsBefore() {
        assertEquals(2.5F, DefianceHealing.healing(2.5F));
    }
}
