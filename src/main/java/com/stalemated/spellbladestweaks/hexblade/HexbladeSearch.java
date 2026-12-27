package com.stalemated.spellbladestweaks.hexblade;

import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;

import java.util.Optional;
import java.util.function.Predicate;

public final class HexbladeSearch {
    private HexbladeSearch() {
    }

    public static Optional<BlockPos> find(BlockPos center, int horizontal, int vertical, Predicate<SectionPos> mayHold, Predicate<BlockPos> isHexblade) {
        BlockPos min = center.offset(-horizontal, -vertical, -horizontal);
        BlockPos max = center.offset(horizontal, vertical, horizontal);
        SectionPos firstSection = SectionPos.of(min);
        SectionPos lastSection = SectionPos.of(max);

        return SectionPos.betweenClosedStream(firstSection.x(), firstSection.y(), firstSection.z(), lastSection.x(), lastSection.y(), lastSection.z())
                .filter(mayHold)
                .flatMap(section -> BlockPos.betweenClosedStream(
                        Math.max(min.getX(), section.minBlockX()),
                        Math.max(min.getY(), section.minBlockY()),
                        Math.max(min.getZ(), section.minBlockZ()),
                        Math.min(max.getX(), section.maxBlockX()),
                        Math.min(max.getY(), section.maxBlockY()),
                        Math.min(max.getZ(), section.maxBlockZ())
                ))
                .filter(isHexblade)
                .map(BlockPos::immutable)
                .findFirst();
    }
}
