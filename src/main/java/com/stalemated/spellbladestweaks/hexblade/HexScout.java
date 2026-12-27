package com.stalemated.spellbladestweaks.hexblade;

import com.spellbladenext.Spellblades;
import com.spellbladenext.entity.Magister;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.WalkTarget;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;

import java.util.List;

public final class HexScout {
    private static final int RANGE = 50;
    private static final float ARRIVAL_SPEED = 2.0F;
    private static final float FOLLOW_SPEED = 1.4F;

    private HexScout() {
    }

    public static void tick(ServerLevel level, Player player) {
        List<Magister> scouts = level.getEntitiesOfClass(Magister.class, player.getBoundingBox().inflate(RANGE), magister -> isScoutOf(magister, player));
        if (scouts.isEmpty()) {
            send(level, player);
            return;
        }

        Magister scout = scouts.get(0);
        switch (ScoutOrder.of(player.distanceTo(scout), scout.returninghome, player.hasEffect(MobEffects.INVISIBILITY))) {
            case FOLLOW -> scout.getBrain().setMemory(MemoryModuleType.WALK_TARGET, new WalkTarget(player, FOLLOW_SPEED, ScoutOrder.STOP_DISTANCE));
            case LOOK -> scout.getLookControl().setLookAt(player);
            case WAIT -> {
            }
        }
    }

    private static void send(ServerLevel level, Player player) {
        OpenGround.in(level)
                .below(OpenGround.startNear(player.getOnPos(), level.getRandom()))
                .filter(ground -> isDrySolidGround(level, ground))
                .filter(ground -> !hasScoutAnywhere(level, player))
                .ifPresent(ground -> spawn(level, player, ground));
    }

    private static boolean isDrySolidGround(ServerLevel level, BlockPos ground) {
        return level.getFluidState(ground).isEmpty() && level.getBlockState(ground.below()).canOcclude();
    }

    private static boolean hasScoutAnywhere(ServerLevel level, Player player) {
        return !level.getEntities(Spellblades.REAVER, magister -> isScoutOf(magister, player)).isEmpty();
    }

    private static void spawn(ServerLevel level, Player player, BlockPos ground) {
        Magister scout = new Magister(Spellblades.REAVER, level);
        scout.isScout = true;
        scout.nemesis = player;
        scout.setPos(Vec3.atBottomCenterOf(ground));
        scout.getBrain().setMemory(MemoryModuleType.WALK_TARGET, new WalkTarget(player.position(), ARRIVAL_SPEED, ScoutOrder.STOP_DISTANCE));
        level.addFreshEntity(scout);
    }

    private static boolean isScoutOf(Magister magister, Player player) {
        return magister.isScout() && magister.nemesis == player;
    }
}
