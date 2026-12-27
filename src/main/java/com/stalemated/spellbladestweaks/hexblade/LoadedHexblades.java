package com.stalemated.spellbladestweaks.hexblade;

import com.spellbladenext.Spellblades;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;

import java.util.Optional;

public final class LoadedHexblades {
    private LoadedHexblades() {
    }

    public static Optional<BlockPos> near(ServerLevel level, BlockPos center, int horizontal, int vertical) {
        return HexbladeSearch.find(
                center,
                horizontal,
                vertical,
                section -> mayHoldOne(level, section),
                pos -> isHexblade(level.getBlockState(pos))
        );
    }

    private static boolean mayHoldOne(ServerLevel level, SectionPos section) {
        if (section.y() < level.getMinSection() || section.y() >= level.getMaxSection()) return false;

        LevelChunk chunk = level.getChunkSource().getChunkNow(section.x(), section.z());
        return chunk != null && chunk.getSection(chunk.getSectionIndexFromSectionY(section.y())).maybeHas(LoadedHexblades::isHexblade);
    }

    private static boolean isHexblade(BlockState state) {
        return state.is(Spellblades.HEXBLADE);
    }
}
