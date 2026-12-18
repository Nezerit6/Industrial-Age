package net.nezerit6.industrialage.client;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.machine.ElectricFurnaceMenu;

public class ElectricFurnaceScreen extends ProcessingScreen<ElectricFurnaceMenu> {
    private static final int XP_X = 7;
    private static final int XP_Y = 51;
    private static final int XP_SIZE = 20;
    private static final ItemStack XP_ICON = new ItemStack(Items.EXPERIENCE_BOTTLE);

    public ElectricFurnaceScreen(ElectricFurnaceMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, IndustrialAge.id("textures/gui/container/electric_furnace.png"));
    }

    @Override
    protected void init() {
        super.init();
        addRenderableWidget(Button.builder(Component.empty(), button -> {
                    minecraft.gameMode.handleInventoryButtonClick(menu.containerId, 0);
                })
                .bounds(leftPos + XP_X, topPos + XP_Y, XP_SIZE, XP_SIZE)
                .tooltip(Tooltip.create(Component.translatable("gui.industrial_age.collect_experience")))
                .build());
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        boolean handled = super.mouseClicked(mouseX, mouseY, button);
        setFocused(null);
        return handled;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.renderItem(XP_ICON, leftPos + XP_X + 2, topPos + XP_Y + 2);
    }
}