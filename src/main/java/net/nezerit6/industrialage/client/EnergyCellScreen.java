package net.nezerit6.industrialage.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.storage.EnergyCellMenu;

public class EnergyCellScreen extends AbstractContainerScreen<EnergyCellMenu> {
    private static final ResourceLocation TEXTURE = IndustrialAge.id("textures/gui/container/lv_energy_cell.png");
    private static final int ENERGY_U = 176;
    private static final int ENERGY_V = 0;
    private static final int ENERGY_X = 80;
    private static final int ENERGY_Y = 36;
    private static final int ENERGY_WIDTH = 52;
    private static final int ENERGY_HEIGHT = 14;
    private static final int TEXT_X = 79;
    private static final int TEXT_COLOR = 0x404040;

    public EnergyCellScreen(EnergyCellMenu menu, Inventory inventory, Component title) {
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
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        super.renderLabels(graphics, mouseX, mouseY);
        graphics.drawString(font, Component.translatable("gui.industrial_age.stored"), TEXT_X, 24, TEXT_COLOR, false);
        graphics.drawString(font, Component.translatable("tooltip.industrial_age.energy", compact(menu.energy()), compact(menu.capacity())),
                TEXT_X, 54, TEXT_COLOR, false);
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

    private static String compact(long value) {
        if (value >= 1_000_000) {
            return trim(value / 1_000_000.0) + "M";
        }
        if (value >= 10_000) {
            return trim(value / 1_000.0) + "k";
        }
        return Long.toString(value);
    }

    private static String trim(double value) {
        String text = String.format(java.util.Locale.ROOT, "%.1f", value);
        return text.endsWith(".0") ? text.substring(0, text.length() - 2) : text;
    }
}