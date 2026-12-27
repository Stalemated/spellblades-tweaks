package com.stalemated.spellbladestweaks.mixin;

import com.bawnorton.mixinsquared.TargetHandler;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.stalemated.spellbladestweaks.spell.DeathchillFreeze;
import com.stalemated.spellbladestweaks.spell.DefianceHealing;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(value = LivingEntity.class, priority = 1500)
public abstract class SpellbladesLivingEntityMixin {
    @TargetHandler(mixin = "com.spellbladenext.mixin.LivingEntityMixin", name = "tick_SB_HEAD")
    @WrapWithCondition(
            method = "@MixinSquared:Handler",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;setTicksFrozen(I)V")
    )
    private boolean spellblades_tweaks$freezeUnlessBurning(LivingEntity wielder, int ticksFrozen) {
        return DeathchillFreeze.canFreeze(wielder.getRemainingFireTicks());
    }

    @TargetHandler(mixin = "com.spellbladenext.mixin.LivingEntityMixin", name = "hurtreal")
    @ModifyArg(
            method = "@MixinSquared:Handler",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;heal(F)V")
    )
    private float spellblades_tweaks$neverHealBelowZero(float amount) {
        return DefianceHealing.healing(amount);
    }
}
