package net.nezerit6.industrialage.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.nezerit6.industrialage.energy.EnergyFormat;
import net.nezerit6.industrialage.machine.ProcessingMenu;

public class ProcessingScreen<M extends ProcessingMenu> extends AbstractContainerScreen<M> {
    private static final ResourceLocation ARROW = ResourceLocation.withDefaultNamespace("container/furnace/burn_progress");
    private static final int ARROW_X = 79;
    private static final int ARROW_Y = 34;
    private static final int ARROW_WIDTH = 24;
    private static final int ARROW_HEIGHT = 16;
    private static final int BOLT_X = 57;
    private static final int BOLT_Y = 36;
    private static final int BOLT_SIZE = 14;
    private static final int BOLT_U = 176;
    private static final int BOLT_V = 0;

    private final ResourceLocation texture;

    public ProcessingScreen(M menu, Inventory inventory, Component title, ResourceLocation texture) {
        super(menu, inventory, title);
        this.texture = texture;
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(texture, leftPos, topPos, 0, 0, imageWidth, imageHeight);
        long capacity = menu.capacity();
        if (capacity > 0) {
            float height = Math.min(BOLT_SIZE, (float) BOLT_SIZE * menu.energy() / capacity);
            SmoothBlit.texture(graphics, texture, leftPos + BOLT_X, topPos + BOLT_Y + BOLT_SIZE - height, BOLT_SIZE, height,
                    BOLT_U, BOLT_V + BOLT_SIZE - height);
        }
        if (menu.duration() > 0) {
            float width = Math.min(ARROW_WIDTH, (float) ARROW_WIDTH * menu.progress() / menu.duration());
            SmoothBlit.sprite(graphics, ARROW, ARROW_WIDTH, ARROW_HEIGHT, leftPos + ARROW_X, topPos + ARROW_Y, 0, 0, width, ARROW_HEIGHT);
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        if (isHovering(BOLT_X, BOLT_Y, BOLT_SIZE, BOLT_SIZE, mouseX, mouseY)) {
            graphics.renderTooltip(font, Component.translatable("tooltip.industrial_age.energy",
                    EnergyFormat.si(menu.energy()), EnergyFormat.si(menu.capacity())), mouseX, mouseY);
        } else {
            renderTooltip(graphics, mouseX, mouseY);
        }
    }
}