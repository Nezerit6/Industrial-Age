package net.nezerit6.industrialage.machine;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.block.state.BlockState;
import net.nezerit6.industrialage.Config;
import net.nezerit6.industrialage.recipe.CrushingRecipe;
import net.nezerit6.industrialage.registry.ModBlockEntities;
import net.nezerit6.industrialage.registry.ModRecipes;

import java.util.Optional;

public class MaceratorBlockEntity extends ProcessingMachineBlockEntity {
    public MaceratorBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.MACERATOR.get(), pos, state, Config.MACERATOR_CAPACITY::get,
                Config.MACERATOR_CONSUMPTION::get, Config.MACERATOR_TIME::get);
    }

    private Optional<CrushingRecipe> recipe(ItemStack input) {
        if (level == null || input.isEmpty()) {
            return Optional.empty();
        }
        return level.getRecipeManager().getRecipeFor(ModRecipes.CRUSHING.get(), new SingleRecipeInput(input), level)
                .map(RecipeHolder::value);
    }

    @Override
    protected ItemStack result(ItemStack input) {
        return recipe(input).map(recipe -> recipe.result().copy()).orElse(ItemStack.EMPTY);
    }

    @Override
    protected int inputCount(ItemStack input) {
        return recipe(input).map(recipe -> recipe.ingredient().count()).orElse(1);
    }

    @Override
    public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
        return new MaceratorMenu(id, inventory, this);
    }
}