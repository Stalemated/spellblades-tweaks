package com.stalemated.spellbladestweaks.hexblade;

import com.spellbladenext.Spellblades;
import com.stalemated.spellbladestweaks.config.SpellbladesTweaksConfigRegistry;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.spell_power.api.SpellSchool;
import net.spell_power.api.SpellSchools;

import java.util.Set;
import java.util.stream.Collectors;

public final class HexThreat {
    private static final Set<ResourceLocation> COUNTED_BY_SPELLBLADES = Set.of(new ResourceLocation("magic"), new ResourceLocation("indirect_magic"));

    private HexThreat() {
    }

    public static void register() {
        ServerLivingEntityEvents.ALLOW_DAMAGE.register((target, source, damage) -> {
            if (SpellbladesTweaksConfigRegistry.CONFIG.get().spellDamageAttractsHexblades) count(source, damage);
            return true;
        });
    }

    static int gainedFrom(ResourceLocation damageType, Set<ResourceLocation> spellTypes, float damage) {
        if (COUNTED_BY_SPELLBLADES.contains(damageType) || !spellTypes.contains(damageType)) return 0;
        return (int) Math.ceil(damage);
    }

    private static void count(DamageSource source, float damage) {
        if (!(source.getEntity() instanceof ServerPlayer caster)) return;

        int threat = source.typeHolder().unwrapKey().map(type -> gainedFrom(type.location(), spellTypes(), damage)).orElse(0);
        if (threat > 0) caster.awardStat(Spellblades.HEXRAID, threat);
    }

    private static Set<ResourceLocation> spellTypes() {
        return SpellSchools.all().stream()
                .filter(school -> school.archetype == SpellSchool.Archetype.MAGIC)
                .map(school -> school.damageType.location())
                .collect(Collectors.toSet());
    }
}
