package com.stalemated.spellbladestweaks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.spellbladenext.entity.Magister;
import com.stalemated.spellbladestweaks.hexblade.MagisterCrowd;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.entity.EntityTypeTest;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.List;
import java.util.function.Predicate;

@Mixin(Magister.class)
public abstract class MagisterMixin {
    @WrapOperation(
            method = "tick",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerLevel;getEntities(Lnet/minecraft/world/level/entity/EntityTypeTest;Ljava/util/function/Predicate;)Ljava/util/List;")
    )
    private List<? extends Magister> spellblades_tweaks$countOncePerSecond(ServerLevel level, EntityTypeTest<Entity, Magister> type, Predicate<? super Magister> isAlive, Operation<List<? extends Magister>> original) {
        Magister magister = (Magister) (Object) this;
        return MagisterCrowd.isCountTick(magister.tickCount, magister.getId()) ? original.call(level, type, isAlive) : List.of();
    }
}
