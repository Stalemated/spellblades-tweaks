package com.stalemated.spellbladestweaks.hexblade;

import org.junit.jupiter.api.Test;

import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MagisterCrowdTest {
    @Test
    void aMagisterCountsTheCrowdOncePerSecond() {
        assertEquals(1, IntStream.range(0, 20).filter(tick -> MagisterCrowd.isCountTick(tick, 7)).count());
    }

    @Test
    void magistersThatArriveTogetherDoNotCountOnTheSameTick() {
        assertEquals(1, IntStream.range(100, 120).filter(entityId -> MagisterCrowd.isCountTick(5, entityId)).count());
    }
}
