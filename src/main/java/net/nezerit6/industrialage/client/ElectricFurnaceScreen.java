package net.nezerit6.industrialage.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.machine.ElectricFurnaceMenu;

public class ElectricFurnaceScreen extends AbstractContainerScreen<ElectricFurnaceMenu> {
    private static final ResourceLocation TEXTURE = IndustrialAge.id("textures/gui/container/electric_furnace.png");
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

    private static final int XP_X = 7;
    private static final int XP_Y = 51;
    private static final int XP_SIZE = 20;
    private static final ItemStack XP_ICON = new ItemStack(Items.EXPERIENCE_BOTTLE);

    public ElectricFurnaceScreen(ElectricFurnaceMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    protected void init() {
        super.init();
        addRenderableWidget(Button.builder(Component.empty(), button -> {
                    minecraft.gameMode.handleInventoryButtonClick(menu.containerId, 0);
                    setFocused(null);
                })
                .bounds(leftPos + XP_X, topPos + XP_Y, XP_SIZE, XP_SIZE)
                .tooltip(Tooltip.create(Component.translatable("gui.industrial_age.collect_experience")))
                .build());
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        graphics.blit(TEXTURE, leftPos, topPos, 0, 0, imageWidth, imageHeight);
        long capacity = menu.capacity();
        if (capacity > 0) {
            int height = (int) Math.min(BOLT_SIZE, BOLT_SIZE * menu.energy() / capacity);
            if (height > 0) {
                graphics.blit(TEXTURE, leftPos + BOLT_X, topPos + BOLT_Y + BOLT_SIZE - height, BOLT_U, BOLT_V + BOLT_SIZE - height, BOLT_SIZE, height);
            }
        }
        if (menu.duration() > 0) {
            int width = (int) Math.min(ARROW_WIDTH, ARROW_WIDTH * menu.progress() / menu.duration());
            if (width > 0) {
                graphics.blitSprite(ARROW, ARROW_WIDTH, ARROW_HEIGHT, 0, 0, leftPos + ARROW_X, topPos + ARROW_Y, width, ARROW_HEIGHT);
            }
        }
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.renderItem(XP_ICON, leftPos + XP_X + 2, topPos + XP_Y + 2);
        if (isHovering(BOLT_X, BOLT_Y, BOLT_SIZE, BOLT_SIZE, mouseX, mouseY)) {
            graphics.renderTooltip(font, Component.translatable("tooltip.industrial_age.energy",
                    String.format("%,d", menu.energy()), String.format("%,d", menu.capacity())), mouseX, mouseY);
        } else {
            renderTooltip(graphics, mouseX, mouseY);
        }
    }
}