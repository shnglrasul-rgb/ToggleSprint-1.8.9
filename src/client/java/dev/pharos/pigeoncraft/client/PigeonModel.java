package dev.pharos.pigeoncraft.client;

import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.CubeListBuilder;
import net.minecraft.client.model.geom.builders.LayerDefinition;
import net.minecraft.client.model.geom.builders.MeshDefinition;
import net.minecraft.client.model.geom.builders.PartDefinition;

public class PigeonModel extends EntityModel<PigeonRenderState> {
    private final ModelPart head;
    private final ModelPart leftWing;
    private final ModelPart rightWing;

    public PigeonModel(ModelPart root) {
        super(root);
        head = root.getChild("head");
        leftWing = root.getChild("left_wing");
        rightWing = root.getChild("right_wing");
    }

    public static LayerDefinition createBodyLayer() {
        MeshDefinition mesh = new MeshDefinition();
        PartDefinition root = mesh.getRoot();
        root.addOrReplaceChild("body", CubeListBuilder.create().texOffs(0, 0)
                .addBox(-3.0F, -2.0F, -4.0F, 6.0F, 5.0F, 8.0F), PartPose.offset(0, 17, 0));
        root.addOrReplaceChild("head", CubeListBuilder.create().texOffs(0, 14)
                .addBox(-2.0F, -5.0F, -2.0F, 4.0F, 4.0F, 4.0F)
                .texOffs(16, 14).addBox(-0.5F, -3.5F, -4.0F, 1.0F, 1.0F, 2.0F),
                PartPose.offset(0, 15, -3));
        root.addOrReplaceChild("left_wing", CubeListBuilder.create().texOffs(24, 0)
                .addBox(-1.0F, 0, -3.0F, 2.0F, 5.0F, 6.0F), PartPose.offset(3, 16, 0));
        root.addOrReplaceChild("right_wing", CubeListBuilder.create().texOffs(24, 0)
                .addBox(-1.0F, 0, -3.0F, 2.0F, 5.0F, 6.0F), PartPose.offset(-3, 16, 0));
        return LayerDefinition.create(mesh, 64, 32);
    }

    @Override
    public void setupAnim(PigeonRenderState state) {
        super.setupAnim(state);
        float flap = (float) Math.sin(state.ageInTicks * 0.8F) * 0.08F;
        leftWing.zRot = flap;
        rightWing.zRot = -flap;
        head.xRot = state.xRot * ((float) Math.PI / 180F);
    }
}
