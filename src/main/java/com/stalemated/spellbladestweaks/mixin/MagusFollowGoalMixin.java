package com.stalemated.spellbladestweaks.mixin;

import com.spellbladenext.entity.Magus;
import com.spellbladenext.entity.ai.MagusFollowGoal;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MagusFollowGoal.class)
public abstract class MagusFollowGoalMixin {
    @Shadow
    @Final
    private Magus magus;

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void spellblades_tweaks$waitForATarget(CallbackInfo ci) {
        if (this.magus.getTarget() == null) ci.cancel();
    }
}
