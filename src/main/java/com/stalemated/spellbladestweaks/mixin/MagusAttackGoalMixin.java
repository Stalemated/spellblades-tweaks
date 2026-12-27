package com.stalemated.spellbladestweaks.mixin;

import com.spellbladenext.entity.Magus;
import com.spellbladenext.entity.ai.MagusAttackGoal;
import com.stalemated.spellbladestweaks.magus.SlashArc;
import com.stalemated.spellbladestweaks.magus.SlashParticles;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MagusAttackGoal.class)
public abstract class MagusAttackGoalMixin {
    @Shadow
    @Final
    protected Magus mob;

    @Inject(method = "spawnParticlesSlash", at = @At("HEAD"), cancellable = true)
    private void spellblades_tweaks$bundleSlashParticles(float yaw, float pitch, CallbackInfo ci) {
        SlashParticles.schedule(this.mob, new SlashArc(yaw, pitch));
        ci.cancel();
    }
}
