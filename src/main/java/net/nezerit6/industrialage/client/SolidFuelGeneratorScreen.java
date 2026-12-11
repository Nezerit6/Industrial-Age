package net.nezerit6.industrialage.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.generator.SolidFuelGeneratorMenu;

public class SolidFuelGeneratorScreen extends AbstractContainerScreen<SolidFuelGeneratorMenu> {
    private static final ResourceLocation TEXTURE = IndustrialAge.id("textures/gui/container/solid_fuel_generator.png");
    private static final ResourceLocation FLAME = ResourceLocation.withDefaultNamespace("container/furnace/lit_progress");
    private static final int ENERGY_U = 176;
    private static final int ENERGY_V = 0;
    private static final int ENERGY_X = 106;
    private static final int ENERGY_Y = 36;
    private static final int ENERGY_WIDTH = 52;
    private static final int ENERGY_HEIGHT = 14;
    private static final int FLAME_X = 81;
    private static final int FLAME_Y = 36;
    private static final int FLAME_SIZE = 14;

    public SolidFuelGeneratorScreen(SolidFuelGeneratorMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(TEXTURE, leftPos, topPos, 0, 0, imageWidth, imageHeight);
        long capacity = menu.capacity();
        if (capacity > 0) {
            int width = (int) Math.min(ENERGY_WIDTH, ENERGY_WIDTH * menu.energy() / capacity);
            if (width > 0) {
                graphics.blit(TEXTURE, leftPos + ENERGY_X, topPos + ENERGY_Y, ENERGY_U, ENERGY_V, width, ENERGY_HEIGHT);
            }
        }
        if (menu.burnTime() > 0 && menu.burnDuration() > 0) {
            int height = (int) Math.max(1, FLAME_SIZE * menu.burnTime() / menu.burnDuration());
            int bottom = topPos + FLAME_Y + FLAME_SIZE;
            graphics.blitSprite(FLAME, FLAME_SIZE, FLAME_SIZE, 0, FLAME_SIZE - height, leftPos + FLAME_X, bottom - height, FLAME_SIZE, height);
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        if (isHovering(ENERGY_X, ENERGY_Y, ENERGY_WIDTH, ENERGY_HEIGHT, mouseX, mouseY)) {
            graphics.renderTooltip(font, Component.translatable("tooltip.industrial_age.energy",
                    String.format("%,d", menu.energy()), String.format("%,d", menu.capacity())), mouseX, mouseY);
        } else {
            renderTooltip(graphics, mouseX, mouseY);
        }
    }
}