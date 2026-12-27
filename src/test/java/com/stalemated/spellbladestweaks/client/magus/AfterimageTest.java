package com.stalemated.spellbladestweaks.client.magus;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AfterimageTest {
    @Test
    void onlyEvenPositionsLeaveAnAfterimage() {
        assertEquals(List.of(0, 2, 4, 6), Afterimage.of(8).stream().map(Afterimage::position).toList());
    }

    @Test
    void olderAfterimagesAreDarker() {
        assertEquals(List.of(60, 70, 80, 90), Afterimage.of(8).stream().map(image -> image.light(100)).toList());
    }

    @Test
    void aMagusThatJustSpawnedHasNoAfterimages() {
        assertEquals(List.of(), Afterimage.of(0));
    }
}
