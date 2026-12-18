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
import net.nezerit6.industrialage.recipe.CrushingRecipe;

import java.util.List;

public class CrushingCategory implements IRecipeCategory<RecipeHolder<CrushingRecipe>> {
    private final RecipeType<RecipeHolder<CrushingRecipe>> type;
    private final Component title;
    private final IDrawable icon;
    private final int time;

    public CrushingCategory(IGuiHelper gui, RecipeType<RecipeHolder<CrushingRecipe>> type, ItemLike machine, int time) {
        this.type = type;
        this.title = new ItemStack(machine).getHoverName();
        this.icon = gui.createDrawableItemLike(machine);
        this.time = time;
    }

    @Override
    public RecipeType<RecipeHolder<CrushingRecipe>> getRecipeType() {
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
    public void setRecipe(IRecipeLayoutBuilder builder, RecipeHolder<CrushingRecipe> holder, IFocusGroup focuses) {
        CrushingRecipe recipe = holder.value();
        builder.addSlot(RecipeIngredientRole.INPUT, 1, 5).addItemStacks(List.of(recipe.ingredient().getItems())).setStandardSlotBackground();
        builder.addSlot(RecipeIngredientRole.OUTPUT, 61, 5).addItemStack(recipe.result()).setStandardSlotBackground();
    }

    @Override
    public void createRecipeExtras(IRecipeExtrasBuilder builder, RecipeHolder<CrushingRecipe> holder, IFocusGroup focuses) {
        builder.addAnimatedRecipeArrow(time).setPosition(26, 5);
    }
}