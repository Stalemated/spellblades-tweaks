package com.stalemated.spellbladestweaks.hexblade;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ScoutOrderTest {
    @Test
    void theScoutWalksUntilItIsTwoBlocksAway() {
        assertEquals(ScoutOrder.FOLLOW, ScoutOrder.of(2.1, false, false));
        assertEquals(ScoutOrder.LOOK, ScoutOrder.of(2.0, false, false));
    }

    @Test
    void theScoutIgnoresAnInvisiblePlayer() {
        assertEquals(ScoutOrder.WAIT, ScoutOrder.of(10.0, false, true));
    }

    @Test
    void aScoutReturningHomeStopsFollowing() {
        assertEquals(ScoutOrder.WAIT, ScoutOrder.of(10.0, true, false));
    }
}
