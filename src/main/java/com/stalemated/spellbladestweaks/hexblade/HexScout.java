package com.stalemated.spellbladestweaks.hexblade;

import com.spellbladenext.Spellblades;
import com.spellbladenext.entity.Magister;
import com.spellbladenext.invasions.piglinsummon;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.ai.memory.MemoryModuleType;
import net.minecraft.world.entity.ai.memory.WalkTarget;
import net.minecraft.world.entity.player.Player;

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
        BlockPos ground = piglinsummon.getSafePositionAroundPlayer(level, player.getOnPos(), RANGE);
        if (ground == null) return;
        if (!level.getEntities(Spellblades.REAVER, magister -> isScoutOf(magister, player)).isEmpty()) return;

        Magister scout = new Magister(Spellblades.REAVER, level);
        scout.isScout = true;
        scout.nemesis = player;
        scout.setPos(ground.getX(), ground.getY(), ground.getZ());
        scout.getBrain().setMemory(MemoryModuleType.WALK_TARGET, new WalkTarget(player.position(), ARRIVAL_SPEED, ScoutOrder.STOP_DISTANCE));
        level.addFreshEntity(scout);
    }

    private static boolean isScoutOf(Magister magister, Player player) {
        return magister.isScout() && magister.nemesis == player;
    }
}
