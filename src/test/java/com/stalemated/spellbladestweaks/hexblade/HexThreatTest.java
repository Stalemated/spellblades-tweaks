package com.stalemated.spellbladestweaks.hexblade;

import net.minecraft.resources.ResourceLocation;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HexThreatTest {
    private static final ResourceLocation FIRE_SPELL = new ResourceLocation("spell_power", "fire");
    private static final ResourceLocation MAGIC = new ResourceLocation("magic");
    private static final ResourceLocation INDIRECT_MAGIC = new ResourceLocation("indirect_magic");
    private static final ResourceLocation SWORD = new ResourceLocation("player_attack");

    @Test
    void spellDamageCountsRoundedUp() {
        assertEquals(4, HexThreat.gainedFrom(FIRE_SPELL, Set.of(FIRE_SPELL), 3.2F));
    }

    @Test
    void vanillaMagicIsNotCountedTwice() {
        Set<ResourceLocation> spellTypes = Set.of(FIRE_SPELL, MAGIC, INDIRECT_MAGIC);

        assertEquals(0, HexThreat.gainedFrom(MAGIC, spellTypes, 5.0F));
        assertEquals(0, HexThreat.gainedFrom(INDIRECT_MAGIC, spellTypes, 5.0F));
    }

    @Test
    void aSwordHitDoesNotCount() {
        assertEquals(0, HexThreat.gainedFrom(SWORD, Set.of(FIRE_SPELL), 5.0F));
    }
}
