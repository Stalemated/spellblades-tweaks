package com.stalemated.spellbladestweaks.mixin.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@Mixin(targets = {
        "com.spellbladenext.items.Orb$1",
        "com.spellbladenext.items.Rifle$1",
        "com.spellbladenext.items.armor.MagisterArmor$1",
        "com.spellbladenext.items.armor.MagusArmor$1"
})
public abstract class ItemRendererProviderMixin {
    @Unique
    private BlockEntityWithoutLevelRenderer spellblades_tweaks$itemRenderer;

    @WrapMethod(method = "getCustomRenderer")
    private BlockEntityWithoutLevelRenderer spellblades_tweaks$reuseItemRenderer(Operation<BlockEntityWithoutLevelRenderer> original) {
        if (this.spellblades_tweaks$itemRenderer == null) this.spellblades_tweaks$itemRenderer = original.call();
        return this.spellblades_tweaks$itemRenderer;
    }
}
