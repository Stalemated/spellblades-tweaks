package com.stalemated.spellbladestweaks.hexblade;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import org.junit.jupiter.api.Test;

import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OpenGroundTest {
    private static final OpenGround SURFACE_AT_TEN = new OpenGround(pos -> pos.getY() > 10);
    private static final OpenGround SOLID_ROCK = new OpenGround(pos -> false);

    @Test
    void aStartInTheAirGoesDownToTheGround() {
        assertEquals(Optional.of(at(11)), SURFACE_AT_TEN.below(at(15)));
    }

    @Test
    void theGroundCanBeUpToTwentyBlocksBelow() {
        assertEquals(Optional.of(at(11)), SURFACE_AT_TEN.below(at(30)));
        assertEquals(Optional.empty(), SURFACE_AT_TEN.below(at(31)));
    }

    @Test
    void aStartInsideTheRockDoesNotLeadToTheSurfaceAbove() {
        assertEquals(Optional.empty(), SURFACE_AT_TEN.below(at(5)));
    }

    @Test
    void solidRockHasNoOpenGround() {
        assertEquals(Optional.empty(), SOLID_ROCK.below(at(5)));
    }

    @Test
    void startsKeepTheDistancesOfSpellblades() {
        RandomSource random = RandomSource.create(1L);
        List<BlockPos> starts = Stream.generate(() -> OpenGround.startNear(new BlockPos(100, 64, -300), random)).limit(2000).toList();

        assertRange(91, 109, starts.stream().mapToInt(BlockPos::getX).summaryStatistics());
        assertRange(59, 68, starts.stream().mapToInt(BlockPos::getY).summaryStatistics());
        assertRange(-309, -291, starts.stream().mapToInt(BlockPos::getZ).summaryStatistics());
    }

    private static void assertRange(int min, int max, IntSummaryStatistics coordinates) {
        assertEquals(min, coordinates.getMin());
        assertEquals(max, coordinates.getMax());
    }

    private static BlockPos at(int y) {
        return new BlockPos(0, y, 0);
    }
}
