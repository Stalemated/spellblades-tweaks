package com.stalemated.spellbladestweaks.mixin;

import com.stalemated.spellbladestweaks.SpellbladesTweaks;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftServer.class)
public abstract class MinecraftServerMixin {
    @Inject(method = "loadLevel", at = @At("HEAD"))
    private void spellblades_tweaks$logLevelLoad(CallbackInfo ci) {
        SpellbladesTweaks.LOGGER.info("{} sees the level loading", SpellbladesTweaks.MOD_ID);
    }
}
