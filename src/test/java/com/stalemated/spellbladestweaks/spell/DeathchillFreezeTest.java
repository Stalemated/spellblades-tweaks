package com.stalemated.spellbladestweaks.spell;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DeathchillFreezeTest {
    @Test
    void aBurningPlayerIsNotFrozen() {
        assertFalse(DeathchillFreeze.canFreeze(1));
    }

    @Test
    void aPlayerThatStoppedBurningIsFrozenAgain() {
        assertTrue(DeathchillFreeze.canFreeze(0));
    }

    @Test
    void aPlayerThatNeverBurnedIsFrozen() {
        assertTrue(DeathchillFreeze.canFreeze(-20));
    }
}
