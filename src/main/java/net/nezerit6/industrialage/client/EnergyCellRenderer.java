package net.nezerit6.industrialage.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.core.Direction;
import net.minecraft.world.inventory.InventoryMenu;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.storage.EnergyCellBlock;
import net.nezerit6.industrialage.storage.EnergyCellBlockEntity;

public class EnergyCellRenderer implements BlockEntityRenderer<EnergyCellBlockEntity> {
    private static final float OFFSET = 0.002f;
    private static final float BAR_START = 4 / 16f;
    private static final float BAR_TOP = 7 / 16f;
    private static final float BAR_BOTTOM = 10 / 16f;

    public EnergyCellRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public void render(EnergyCellBlockEntity cell, float partialTick, PoseStack poseStack, MultiBufferSource buffers, int packedLight, int packedOverlay) {
        int fill = cell.getBarFill();
        if (fill <= 0 || cell.getLevel() == null) {
            return;
        }
        TextureAtlasSprite sprite = Minecraft.getInstance().getTextureAtlas(InventoryMenu.BLOCK_ATLAS)
                .apply(IndustrialAge.id("block/machine/lv_energy_cell_bar"));
        VertexConsumer consumer = buffers.getBuffer(RenderType.entityCutout(InventoryMenu.BLOCK_ATLAS));
        Direction facing = cell.getBlockState().getValue(EnergyCellBlock.FACING);
        boolean vertical = facing.getAxis().isVertical();
        poseStack.pushPose();
        poseStack.translate(0.5, 0.5, 0.5);
        if (vertical) {
            poseStack.mulPose(Axis.XP.rotationDegrees(facing == Direction.UP ? 90 : -90));
        } else {
            poseStack.mulPose(Axis.YP.rotationDegrees(180 - facing.toYRot()));
        }
        poseStack.translate(-0.5, -0.5, -0.5);
        PoseStack.Pose pose = poseStack.last();
        float end = BAR_START + fill / 16f;
        float u0 = sprite.getU(BAR_START);
        float u1 = sprite.getU(end);
        float v0 = sprite.getV(BAR_TOP);
        float v1 = sprite.getV(BAR_BOTTOM);
        float top = 1 - BAR_TOP;
        float bottom = 1 - BAR_BOTTOM;
        Direction east = vertical ? Direction.EAST : facing.getClockWise();
        int light = LevelRenderer.getLightColor(cell.getLevel(), cell.getBlockPos().relative(east));
        float x = 1 + OFFSET;
        vertex(consumer, pose, x, bottom, 1 - BAR_START, u0, v1, light, packedOverlay, 1);
        vertex(consumer, pose, x, bottom, 1 - end, u1, v1, light, packedOverlay, 1);
        vertex(consumer, pose, x, top, 1 - end, u1, v0, light, packedOverlay, 1);
        vertex(consumer, pose, x, top, 1 - BAR_START, u0, v0, light, packedOverlay, 1);
        light = LevelRenderer.getLightColor(cell.getLevel(), cell.getBlockPos().relative(east.getOpposite()));
        x = -OFFSET;
        vertex(consumer, pose, x, bottom, BAR_START, u0, v1, light, packedOverlay, -1);
        vertex(consumer, pose, x, bottom, end, u1, v1, light, packedOverlay, -1);
        vertex(consumer, pose, x, top, end, u1, v0, light, packedOverlay, -1);
        vertex(consumer, pose, x, top, BAR_START, u0, v0, light, packedOverlay, -1);
        poseStack.popPose();
    }

    private static void vertex(VertexConsumer consumer, PoseStack.Pose pose, float x, float y, float z, float u, float v, int light, int overlay, float normal) {
        consumer.addVertex(pose, x, y, z).setColor(-1).setUv(u, v).setOverlay(overlay).setLight(light).setNormal(pose, normal, 0, 0);
    }
}