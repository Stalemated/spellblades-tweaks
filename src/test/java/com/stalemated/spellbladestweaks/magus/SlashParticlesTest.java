package com.stalemated.spellbladestweaks.magus;

import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientboundLevelParticlesPacket;
import net.minecraft.world.phys.Vec3;
import net.spell_engine.particle.Particles;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SlashParticlesTest {
    private static final Vec3 FIRST = new Vec3(1.0, 2.0, 3.0);
    private static final Vec3 SECOND = new Vec3(4.0, 5.0, 6.0);

    @Test
    void theSnowflakeOfAPointIsSentBeforeItsShard() {
        List<ParticleOptions> particles = sent().stream().<ParticleOptions>map(ClientboundLevelParticlesPacket::getParticle).toList();

        assertEquals(List.of(Particles.frost_shard.particleType, Particles.snowflake.particleType, Particles.frost_shard.particleType), particles);
    }

    @Test
    void eachParticleIsSentAloneAtItsPoint() {
        assertEquals(List.of(FIRST, SECOND, SECOND), sent().stream().map(packet -> new Vec3(packet.getX(), packet.getY(), packet.getZ())).toList());
        assertTrue(sent().stream().allMatch(packet -> packet.getCount() == 1 && packet.getMaxSpeed() == 0.0F && packet.isOverrideLimiter()));
    }

    private static List<ClientboundLevelParticlesPacket> sent() {
        List<ClientboundLevelParticlesPacket> packets = new ArrayList<>();
        for (Packet<?> packet : SlashParticles.bundle(List.of(new SlashArc.Point(FIRST, false), new SlashArc.Point(SECOND, true))).subPackets()) {
            packets.add((ClientboundLevelParticlesPacket) packet);
        }
        return packets;
    }
}
