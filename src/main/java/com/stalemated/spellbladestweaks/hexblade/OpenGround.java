package com.stalemated.spellbladestweaks.hexblade;

import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;

import java.util.Optional;
import java.util.function.Predicate;
import java.util.stream.IntStream;

public record OpenGround(Predicate<BlockPos> isAir) {
    private static final int REACH = 20;
    private static final int SPREAD = 10;

    public static OpenGround in(Level level) {
        return new OpenGround(pos -> level.getBlockState(pos).isAir());
    }

    public static BlockPos startNear(BlockPos center, RandomSource random) {
        return center.offset(horizontalOffset(random), random.nextInt(SPREAD) - SPREAD / 2, horizontalOffset(random));
    }

    public Optional<BlockPos> below(BlockPos start) {
        if (!isAir.test(start)) return Optional.empty();
        return IntStream.rangeClosed(1, REACH)
                .mapToObj(start::below)
                .filter(isAir.negate())
                .findFirst()
                .map(BlockPos::above);
    }

    private static int horizontalOffset(RandomSource random) {
        int distance = random.nextInt(SPREAD);
        return random.nextBoolean() ? distance : -distance;
    }
}
