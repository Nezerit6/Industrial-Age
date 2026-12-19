package net.nezerit6.industrialage.client;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.machine.MetalFormerMenu;
import net.nezerit6.industrialage.recipe.MetalFormingRecipe;

public class MetalFormerScreen extends ProcessingScreen<MetalFormerMenu> {
    private static final ResourceLocation TEXTURE = IndustrialAge.id("textures/gui/container/metal_former.png");
    private static final int BUTTON_X = 81;
    private static final int BUTTON_Y = 52;
    private static final int BUTTON_WIDTH = 20;
    private static final int BUTTON_HEIGHT = 20;
    private static final int ICON_X = 83;
    private static final int ICON_Y = 54;
    private static final int ICON_V = 16;

    private Button modeButton;
    private MetalFormingRecipe.Mode shown;

    public MetalFormerScreen(MetalFormerMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, TEXTURE);
    }

    private static Component modeName(MetalFormingRecipe.Mode mode) {
        return Component.translatable("gui.industrial_age.metal_former.mode." + mode.getSerializedName());
    }

    private static int iconU(MetalFormingRecipe.Mode mode) {
        return switch (mode) {
            case ROLLING -> 176;
            case CUTTING -> 192;
            case EXTRUDING -> 208;
        };
    }

    @Override
    protected void init() {
        super.init();
        modeButton = addRenderableWidget(Button.builder(Component.empty(),
                        button -> minecraft.gameMode.handleInventoryButtonClick(menu.containerId, 0))
                .bounds(leftPos + BUTTON_X, topPos + BUTTON_Y, BUTTON_WIDTH, BUTTON_HEIGHT)
                .createNarration(narration -> modeName(menu.mode()).copy())
                .build());
        shown = null;
        updateTooltip();
    }

    private void updateTooltip() {
        MetalFormingRecipe.Mode mode = menu.mode();
        if (mode == shown) {
            return;
        }
        shown = mode;
        modeButton.setTooltip(Tooltip.create(modeName(mode).copy().append("\n")
                .append(Component.translatable("gui.industrial_age.metal_former.switch").withStyle(ChatFormatting.GRAY))));
    }

    @Override
    protected void containerTick() {
        super.containerTick();
        updateTooltip();
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        boolean handled = super.mouseClicked(mouseX, mouseY, button);
        setFocused(null);
        return handled;
    }

    @Override
    protected void renderLabels(GuiGraphics graphics, int mouseX, int mouseY) {
        super.renderLabels(graphics, mouseX, mouseY);
        graphics.blit(TEXTURE, ICON_X, ICON_Y, iconU(menu.mode()), ICON_V, 16, 16);
    }
}