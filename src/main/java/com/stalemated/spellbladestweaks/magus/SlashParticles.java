package com.stalemated.spellbladestweaks.magus;

import com.spellbladenext.entity.Magus;
import net.fabricmc.fabric.api.networking.v1.PlayerLookup;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundBundlePacket;
import net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.phys.Vec3;
import net.spell_engine.internals.WorldScheduler;
import net.spell_engine.particle.Particles;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public final class SlashParticles {
    private SlashParticles() {
    }

    @SuppressWarnings("resource")
    public static void schedule(Magus magus, SlashArc arc) {
        for (int tick = 0; tick < SlashArc.TICKS; tick++) {
            int arcTick = tick;
            ((WorldScheduler) magus.level()).schedule(tick + 1, () -> send(magus, arc, arcTick));
        }
    }

    private static void send(Magus magus, SlashArc arc, int tick) {
        Collection<ServerPlayer> watchers = PlayerLookup.tracking(magus);
        if (watchers.isEmpty()) return;

        ClientboundBundlePacket bundle = bundle(arc.points(tick, magus.getBbWidth(), magus.getYRot(), magus.getEyePosition()));
        watchers.forEach(player -> player.connection.send(bundle));
    }

    static ClientboundBundlePacket bundle(List<SlashArc.Point> points) {
        List<Packet<ClientGamePacketListener>> particles = new ArrayList<>();
        for (SlashArc.Point point : points) {
            if (point.snowflake()) particles.add(particle(Particles.snowflake.particleType, point.position()));
            particles.add(particle(Particles.frost_shard.particleType, point.position()));
        }
        return new ClientboundBundlePacket(particles);
    }

    private static ClientboundLevelParticlesPacket particle(ParticleOptions particle, Vec3 position) {
        return new ClientboundLevelParticlesPacket(particle, true, position.x, position.y, position.z, 0.0F, 0.0F, 0.0F, 0.0F, 1);
    }
}
