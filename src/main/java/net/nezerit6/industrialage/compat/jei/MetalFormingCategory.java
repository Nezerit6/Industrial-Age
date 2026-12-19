package net.nezerit6.industrialage.compat.jei;

import mezz.jei.api.gui.builder.IRecipeLayoutBuilder;
import mezz.jei.api.gui.drawable.IDrawable;
import mezz.jei.api.gui.widgets.IRecipeExtrasBuilder;
import mezz.jei.api.helpers.IGuiHelper;
import mezz.jei.api.recipe.IFocusGroup;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.RecipeType;
import mezz.jei.api.recipe.category.IRecipeCategory;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.ItemLike;
import net.nezerit6.industrialage.recipe.MetalFormingRecipe;

import java.util.List;

public class MetalFormingCategory implements IRecipeCategory<RecipeHolder<MetalFormingRecipe>> {
    private final RecipeType<RecipeHolder<MetalFormingRecipe>> type;
    private final Component title;
    private final IDrawable icon;
    private final int time;

    public MetalFormingCategory(IGuiHelper gui, RecipeType<RecipeHolder<MetalFormingRecipe>> type, ItemLike machine, int time) {
        this.type = type;
        this.title = new ItemStack(machine).getHoverName();
        this.icon = gui.createDrawableItemLike(machine);
        this.time = time;
    }

    @Override
    public RecipeType<RecipeHolder<MetalFormingRecipe>> getRecipeType() {
        return type;
    }

    @Override
    public Component getTitle() {
        return title;
    }

    @Override
    public IDrawable getIcon() {
        return icon;
    }

    @Override
    public int getWidth() {
        return 82;
    }

    @Override
    public int getHeight() {
        return 26;
    }

    @Override
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<MetalFormingRecipe> holder, IFocusGroup focuses) {
        MetalFormingRecipe recipe = holder.value();
        builder.addSlot(RecipeIngredientRole.INPUT, 1, 5).addItemStacks(List.of(recipe.ingredient().getItems())).setStandardSlotBackground();
        builder.addSlot(RecipeIngredientRole.OUTPUT, 61, 5).addItemStack(recipe.result()).setStandardSlotBackground();
    }

    @Override
    public void createRecipeExtras(IRecipeExtrasBuilder builder, RecipeHolder<MetalFormingRecipe> holder, IFocusGroup focuses) {
        builder.addAnimatedRecipeArrow(time).setPosition(26, 5);
    }
}