package com.stalemated.spellbladestweaks.client.magus;

import com.mojang.blaze3d.vertex.PoseStack;
import com.spellbladenext.entity.Magus;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientEntityEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.world.phys.Vec3;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class MagusAfterimages {
    private static final int MAX_MAGUSES = 2;
    private static final float SCALE = 1.05F;
    private static final Set<Magus> LOADED = new LinkedHashSet<>();

    private MagusAfterimages() {
    }

    public static void register() {
        ClientEntityEvents.ENTITY_LOAD.register((entity, level) -> {
            if (entity instanceof Magus magus) LOADED.add(magus);
        });
        ClientEntityEvents.ENTITY_UNLOAD.register((entity, level) -> {
            if (entity instanceof Magus magus) LOADED.remove(magus);
        });
        WorldRenderEvents.AFTER_ENTITIES.register(context ->
                LOADED.stream().limit(MAX_MAGUSES).forEach(magus -> draw(magus, context))
        );
    }

    private static void draw(Magus magus, WorldRenderContext context) {
        EntityRenderDispatcher dispatcher = Minecraft.getInstance().getEntityRenderDispatcher();
        PoseStack poseStack = context.matrixStack();
        Vec3 camera = context.camera().getPosition();
        float tickDelta = context.tickDelta();
        int packedLight = dispatcher.getPackedLightCoords(magus, tickDelta);
        List<Vec3> positions = magus.getPositions();

        for (Afterimage image : Afterimage.of(positions.size())) {
            Vec3 offset = positions.get(image.position()).subtract(camera);
            poseStack.pushPose();
            poseStack.scale(SCALE, SCALE, SCALE);
            dispatcher.render(magus, offset.x, offset.y, offset.z, magus.getViewYRot(tickDelta), tickDelta, poseStack, context.consumers(), image.light(packedLight));
            poseStack.popPose();
        }
    }
}
