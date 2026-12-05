package dev.pharos.pigeoncraft.client;

import dev.pharos.pigeoncraft.PigeonCraft;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.minecraft.client.model.geom.ModelLayerLocation;
import net.minecraft.client.renderer.entity.EntityRenderers;

public class PigeonCraftClient implements ClientModInitializer {
    public static final ModelLayerLocation PIGEON_LAYER =
            new ModelLayerLocation(PigeonCraft.PIGEON_ID, "main");

    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(PIGEON_LAYER, PigeonModel::createBodyLayer);
        EntityRenderers.register(PigeonCraft.PIGEON, PigeonRenderer::new);
    }
}
