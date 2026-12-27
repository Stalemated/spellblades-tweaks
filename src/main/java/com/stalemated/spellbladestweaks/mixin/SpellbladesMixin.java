package com.stalemated.spellbladestweaks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.spellbladenext.Spellblades;
import com.stalemated.spellbladestweaks.hexblade.LoadedHexblades;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Optional;
import java.util.function.Predicate;

@Mixin(Spellblades.class)
public abstract class SpellbladesMixin {
    @WrapOperation(
            method = "lambda$onInitialize$65",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/core/BlockPos;findClosestMatch(Lnet/minecraft/core/BlockPos;IILjava/util/function/Predicate;)Ljava/util/Optional;")
    )
    private static Optional<BlockPos> spellblades_tweaks$searchLoadedSections(BlockPos center, int horizontal, int vertical, Predicate<BlockPos> isHexblade, Operation<Optional<BlockPos>> original, @Local ServerPlayer player) {
        return LoadedHexblades.near(player.serverLevel(), center, horizontal, vertical);
    }
}
