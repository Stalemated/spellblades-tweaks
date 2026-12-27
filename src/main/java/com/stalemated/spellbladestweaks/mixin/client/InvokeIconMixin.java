package com.stalemated.spellbladestweaks.mixin.client;

import com.bawnorton.mixinsquared.TargetHandler;
import com.stalemated.lib.mixin.RequiresMod;
import com.stalemated.spellbladestweaks.client.spell.ChangingIcon;
import net.minecraft.resources.ResourceLocation;
import net.spell_engine.client.util.SpellRender;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@RequiresMod("invoke")
@Mixin(value = SpellRender.class, priority = 1500)
public abstract class InvokeIconMixin {
    @TargetHandler(mixin = "com.invoke.mixin.SpellRenderMixin", name = "iconTextureReplaceInvoke")
    @Inject(method = "@MixinSquared:Handler", at = @At("HEAD"), cancellable = true, require = 0)
    private static void spellblades_tweaks$skipInvokeIconsThatNeverChange(ResourceLocation spell, CallbackInfoReturnable<ResourceLocation> icon, CallbackInfo ci) {
        if (!ChangingIcon.RUNIC_INVOCATION.belongsTo(spell)) ci.cancel();
    }
}
