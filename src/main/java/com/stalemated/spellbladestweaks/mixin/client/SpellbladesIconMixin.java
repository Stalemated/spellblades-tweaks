package com.stalemated.spellbladestweaks.mixin.client;

import com.bawnorton.mixinsquared.TargetHandler;
import com.stalemated.spellbladestweaks.client.spell.ChangingIcon;
import net.minecraft.resources.ResourceLocation;
import net.spell_engine.client.util.SpellRender;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = SpellRender.class, priority = 1500)
public abstract class SpellbladesIconMixin {
    @TargetHandler(mixin = "com.spellbladenext.mixin.SpellRenderMixin", name = "iconTextureReplaceSpellblade")
    @Inject(method = "@MixinSquared:Handler", at = @At("HEAD"), cancellable = true)
    private static void spellblades_tweaks$skipSpellbladesIconsThatNeverChange(ResourceLocation spell, CallbackInfoReturnable<ResourceLocation> icon, CallbackInfo ci) {
        if (!ChangingIcon.RUNIC_ECHOES.belongsTo(spell)) ci.cancel();
    }
}
