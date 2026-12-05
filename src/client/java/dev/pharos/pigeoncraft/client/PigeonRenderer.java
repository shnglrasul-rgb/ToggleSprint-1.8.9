package dev.pharos.pigeoncraft.client;

import dev.pharos.pigeoncraft.PigeonCraft;
import dev.pharos.pigeoncraft.PigeonEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.Identifier;

public class PigeonRenderer extends MobRenderer<PigeonEntity, PigeonRenderState, PigeonModel> {
    private static final Identifier TEXTURE =
            Identifier.fromNamespaceAndPath(PigeonCraft.MOD_ID, "textures/entity/pigeon.png");

    public PigeonRenderer(EntityRendererProvider.Context context) {
        super(context, new PigeonModel(context.bakeLayer(PigeonCraftClient.PIGEON_LAYER)), 0.25F);
    }

    @Override
    public PigeonRenderState createRenderState() {
        return new PigeonRenderState();
    }

    @Override
    public Identifier getTextureLocation(PigeonRenderState state) {
        return TEXTURE;
    }
}
