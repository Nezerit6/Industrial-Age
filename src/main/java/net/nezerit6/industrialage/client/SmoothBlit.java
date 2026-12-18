package net.nezerit6.industrialage.client;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.BufferUploader;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.resources.ResourceLocation;
import org.joml.Matrix4f;

public final class SmoothBlit {
    private static final float TEXTURE_SIZE = 256;

    public static void texture(GuiGraphics graphics, ResourceLocation texture, float x, float y, float width, float height, float u, float v) {
        quad(graphics, texture, x, y, width, height, u / TEXTURE_SIZE, v / TEXTURE_SIZE,
                (u + width) / TEXTURE_SIZE, (v + height) / TEXTURE_SIZE);
    }

    public static void sprite(GuiGraphics graphics, ResourceLocation id, int spriteWidth, int spriteHeight,
                              float x, float y, float u, float v, float width, float height) {
        TextureAtlasSprite sprite = Minecraft.getInstance().getGuiSprites().getSprite(id);
        quad(graphics, sprite.atlasLocation(), x, y, width, height,
                sprite.getU(u / spriteWidth), sprite.getV(v / spriteHeight),
                sprite.getU((u + width) / spriteWidth), sprite.getV((v + height) / spriteHeight));
    }

    private static void quad(GuiGraphics graphics, ResourceLocation texture, float x, float y, float width, float height,
                             float u0, float v0, float u1, float v1) {
        if (width <= 0 || height <= 0) {
            return;
        }
        RenderSystem.setShaderTexture(0, texture);
        RenderSystem.setShader(GameRenderer::getPositionTexShader);
        RenderSystem.enableBlend();
        Matrix4f matrix = graphics.pose().last().pose();
        BufferBuilder builder = Tesselator.getInstance().begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
        builder.addVertex(matrix, x, y, 0).setUv(u0, v0);
        builder.addVertex(matrix, x, y + height, 0).setUv(u0, v1);
        builder.addVertex(matrix, x + width, y + height, 0).setUv(u1, v1);
        builder.addVertex(matrix, x + width, y, 0).setUv(u1, v0);
        BufferUploader.drawWithShader(builder.buildOrThrow());
        RenderSystem.disableBlend();
    }

    private SmoothBlit() {
    }
}