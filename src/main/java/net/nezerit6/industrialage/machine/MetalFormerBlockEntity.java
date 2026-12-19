package net.nezerit6.industrialage.machine;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.block.state.BlockState;
import net.nezerit6.industrialage.Config;
import net.nezerit6.industrialage.recipe.MetalFormingRecipe;
import net.nezerit6.industrialage.registry.ModBlockEntities;
import net.nezerit6.industrialage.registry.ModRecipes;

import java.util.Arrays;
import java.util.Optional;

public class MetalFormerBlockEntity extends ProcessingMachineBlockEntity {
    public static final int SYNC_MODE = 4;

    private MetalFormingRecipe.Mode mode = MetalFormingRecipe.Mode.EXTRUDING;

    public MetalFormerBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.METAL_FORMER.get(), pos, state, Config.METAL_FORMER_CAPACITY::get,
                Config.METAL_FORMER_CONSUMPTION::get, Config.METAL_FORMER_TIME::get);
    }

    private Optional<MetalFormingRecipe> recipe(ItemStack input) {
        if (level == null || input.isEmpty()) {
            return Optional.empty();
        }
        return level.getRecipeManager().getRecipeFor(ModRecipes.METAL_FORMING.get(), new MetalFormingRecipe.Input(input, mode), level)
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
        return new MetalFormerMenu(id, inventory, this);
    }

    public MetalFormingRecipe.Mode mode() {
        return mode;
    }

    public void switchMode() {
        mode = mode.next();
        resetProgress();
    }

    @Override
    public long[] getSyncData() {
        long[] data = Arrays.copyOf(super.getSyncData(), SYNC_MODE + 1);
        data[SYNC_MODE] = mode.ordinal();
        return data;
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putString("Mode", mode.getSerializedName());
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        mode = Arrays.stream(MetalFormingRecipe.Mode.values()).filter(value -> value.getSerializedName().equals(tag.getString("Mode")))
                .findFirst().orElse(MetalFormingRecipe.Mode.EXTRUDING);
    }
}