package com.stalemated.spellbladestweaks.mixin;

import com.bawnorton.mixinsquared.TargetHandler;
import com.stalemated.spellbladestweaks.spell.SpellstrikeWeapon;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.spell_engine.internals.SpellContainerHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ItemStack.class, priority = 1500)
public abstract class SpellbladesItemStackMixin {
    @TargetHandler(mixin = "com.spellbladenext.mixin.ItemStackMixin", name = "postDamageEntitySpellblades")
    @Inject(method = "@MixinSquared:Handler", at = @At("HEAD"), cancellable = true)
    private void spellblades_tweaks$skipItemsWithoutSpells(LivingEntity target, Player player, CallbackInfo hitInfo, CallbackInfo ci) {
        if (!SpellstrikeWeapon.holdsSpells(SpellContainerHelper.getEquipped(player.getMainHandItem(), player))) ci.cancel();
    }
}
