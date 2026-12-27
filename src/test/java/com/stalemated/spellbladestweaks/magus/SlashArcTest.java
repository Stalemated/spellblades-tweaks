package com.stalemated.spellbladestweaks.magus;

import net.minecraft.world.phys.Vec3;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.List;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SlashArcTest {
    private static final float MAGUS_WIDTH = 0.6F;
    private static final float FACING = 30.0F;
    private static final Vec3 EYES = new Vec3(10.0, 65.5, -20.0);

    @ParameterizedTest
    @CsvSource({
            "45, 0, 0, 11.698248, 67.466384, -19.008683",
            "180, 1, 17, 8.915969, 63.252429, -18.122404",
            "0, 2, 40, 8.555917, 65.477251, -17.498775",
            "-90, 4, 79, 12.438032, 65.500000, -18.607002"
    })
    void thePointsStayWhereSpellbladesPutsThem(float pitch, int tick, int index, double x, double y, double z) {
        Vec3 position = slash(pitch, tick, EYES).get(index).position();

        assertEquals(x, position.x, 1.0E-5);
        assertEquals(y, position.y, 1.0E-5);
        assertEquals(z, position.z, 1.0E-5);
    }

    @Test
    void theFiveTicksDrawFourHundredDifferentPoints() {
        long positions = IntStream.range(0, SlashArc.TICKS)
                .boxed()
                .flatMap(tick -> slash(45.0F, tick, EYES).stream())
                .map(SlashArc.Point::position)
                .distinct()
                .count();

        assertEquals(400, positions);
    }

    @Test
    void everySecondPointAlsoLeavesASnowflake() {
        List<Boolean> firstFour = slash(45.0F, 0, EYES).stream().limit(4).map(SlashArc.Point::snowflake).toList();

        assertEquals(List.of(false, true, false, true), firstFour);
        assertEquals(40, slash(45.0F, 0, EYES).stream().filter(SlashArc.Point::snowflake).count());
    }

    @Test
    void theArcMovesWithTheMagus() {
        Vec3 step = new Vec3(3.0, 0.0, -1.0);
        Vec3 before = slash(45.0F, 3, EYES).get(12).position();
        Vec3 after = slash(45.0F, 3, EYES.add(step)).get(12).position();

        assertEquals(0.0, after.distanceTo(before.add(step)), 1.0E-9);
    }

    private static List<SlashArc.Point> slash(float pitch, int tick, Vec3 eyes) {
        return new SlashArc(-90.0F, pitch).points(tick, MAGUS_WIDTH, FACING, eyes);
    }
}
