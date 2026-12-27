package com.stalemated.spellbladestweaks.hexblade;

import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HexbladeSearchTest {
    private static final BlockPos PLAYER = new BlockPos(100, 70, -300);
    private static final int HORIZONTAL = 64;
    private static final int VERTICAL = 128;

    @ParameterizedTest
    @CsvSource({"0, 0, 0", "64, 128, -64", "-64, -128, 64"})
    void aHexbladeUpToTheEdgeOfTheBoxIsFound(int x, int y, int z) {
        BlockPos hexblade = PLAYER.offset(x, y, z);

        assertEquals(Optional.of(hexblade), searchWithHexbladeAt(hexblade));
    }

    @ParameterizedTest
    @CsvSource({"65, 0, 0", "-65, 0, 0", "0, 129, 0", "0, -129, 0", "0, 0, 65", "0, 0, -65"})
    void aHexbladeOneBlockPastTheEdgeIsNot(int x, int y, int z) {
        assertEquals(Optional.empty(), searchWithHexbladeAt(PLAYER.offset(x, y, z)));
    }

    @Test
    void sectionsWithoutTheBlockAreNotRead() {
        AtomicInteger blocksRead = new AtomicInteger();

        HexbladeSearch.find(PLAYER, HORIZONTAL, VERTICAL, section -> false, pos -> blocksRead.incrementAndGet() < 0);

        assertEquals(0, blocksRead.get());
    }

    private static Optional<BlockPos> searchWithHexbladeAt(BlockPos hexblade) {
        return HexbladeSearch.find(PLAYER, HORIZONTAL, VERTICAL, SectionPos.of(hexblade)::equals, hexblade::equals);
    }
}
