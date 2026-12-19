package net.nezerit6.industrialage.machine;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.block.state.BlockState;
import net.nezerit6.industrialage.Advancements;
import net.nezerit6.industrialage.Config;
import net.nezerit6.industrialage.registry.ModBlockEntities;

public class ElectricFurnaceBlockEntity extends ProcessingMachineBlockEntity {
    private float experience;

    public ElectricFurnaceBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.ELECTRIC_FURNACE.get(), pos, state, Config.FURNACE_CAPACITY::get,
                Config.FURNACE_CONSUMPTION::get, Config.FURNACE_TIME::get);
    }

    @Override
    protected ItemStack result(ItemStack input) {
        if (level == null || input.isEmpty()) {
            return ItemStack.EMPTY;
        }
        return level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, new SingleRecipeInput(input), level)
                .map(recipe -> recipe.value().getResultItem(level.registryAccess()).copy())
                .orElse(ItemStack.EMPTY);
    }

    @Override
    protected void onProcessed(ItemStack input) {
        owner().award(level, Advancements.SMELT_THE_DIFFERENCE);
        experience += level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, new SingleRecipeInput(input), level)
                .map(recipe -> recipe.value().getExperience())
                .orElse(0f);
    }

    public void collectExperience(Player player) {
        int whole = (int) experience;
        if (whole > 0 && level instanceof ServerLevel server) {
            ExperienceOrb.award(server, player.position(), whole);
            experience -= whole;
            setChanged();
        }
    }

    @Override
    public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
        return new ElectricFurnaceMenu(id, inventory, this);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putFloat("Experience", experience);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        experience = tag.getFloat("Experience");
    }
}