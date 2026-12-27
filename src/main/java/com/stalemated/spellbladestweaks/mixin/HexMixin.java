package com.stalemated.spellbladestweaks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.spellbladenext.effect.Hex;
import com.stalemated.spellbladestweaks.hexblade.HexScout;
import com.stalemated.spellbladestweaks.hexblade.LoadedHexblades;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Optional;
import java.util.function.Predicate;

@SuppressWarnings("resource")
@Mixin(Hex.class)
public abstract class HexMixin {
    @Inject(method = "applyEffectTick", at = @At("HEAD"), cancellable = true)
    private void spellblades_tweaks$keepOneScoutPerPlayer(LivingEntity hexed, int amplifier, CallbackInfo ci) {
        if (!(hexed instanceof Player player) || !(player.level() instanceof ServerLevel level)) return;
        HexScout.tick(level, player);
        ci.cancel();
    }

    @WrapOperation(
            method = "removeAttributeModifiers",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/core/BlockPos;findClosestMatch(Lnet/minecraft/core/BlockPos;IILjava/util/function/Predicate;)Ljava/util/Optional;")
    )
    private Optional<BlockPos> spellblades_tweaks$searchLoadedSections(BlockPos center, int horizontal, int vertical, Predicate<BlockPos> isHexblade, Operation<Optional<BlockPos>> original, @Local(argsOnly = true) LivingEntity hexed) {
        if (!(hexed.level() instanceof ServerLevel level)) return original.call(center, horizontal, vertical, isHexblade);
        return LoadedHexblades.near(level, center, horizontal, vertical);
    }
}
