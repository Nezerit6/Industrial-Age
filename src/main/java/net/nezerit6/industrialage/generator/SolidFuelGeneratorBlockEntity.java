package net.nezerit6.industrialage.generator;

import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.nezerit6.industrialage.Config;
import net.nezerit6.industrialage.energy.EnergyBuffer;
import net.nezerit6.industrialage.energy.VoltageTier;
import net.nezerit6.industrialage.energy.grid.EnergyNetManager;
import net.nezerit6.industrialage.machine.MachineBlock;
import net.nezerit6.industrialage.registry.ModBlockEntities;

public class SolidFuelGeneratorBlockEntity extends BlockEntity {
    public static final int SLOT_FUEL = 0;
    public static final int SLOT_CHARGE = 1;

    private final EnergyBuffer energy = EnergyBuffer.source(Config.GENERATOR_CAPACITY::get, () -> VoltageTier.LOW,
            EnergyBuffer.all(), this::setChanged);
    private final ItemStackHandler items = new ItemStackHandler(2) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return slot == SLOT_FUEL && isFuel(stack);
        }
    };

    private int burnTime;
    private int burnDuration;

    public SolidFuelGeneratorBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.SOLID_FUEL_GENERATOR.get(), pos, state);
    }

    public static boolean isFuel(ItemStack stack) {
        return stack.getBurnTime(RecipeType.SMELTING) > 0;
    }

    public EnergyBuffer getEnergy() {
        return energy;
    }

    public ItemStackHandler getItems() {
        return items;
    }

    public void serverTick() {
        energy.resetTick();
        int output = Config.GENERATOR_OUTPUT.get();
        if (burnTime <= 0 && energy.getFreeSpace() >= output) {
            consumeFuel();
        }
        if (burnTime > 0) {
            burnTime--;
            energy.generate(output);
            setChanged();
        }
        boolean lit = burnTime > 0;
        BlockState state = getBlockState();
        if (state.getValue(MachineBlock.LIT) != lit) {
            level.setBlockAndUpdate(worldPosition, state.setValue(MachineBlock.LIT, lit));
        }
    }

    private void consumeFuel() {
        ItemStack fuel = items.getStackInSlot(SLOT_FUEL);
        int burn = fuel.getBurnTime(RecipeType.SMELTING);
        if (burn <= 0) {
            return;
        }
        burnDuration = Math.max(1, (int) (burn * Config.GENERATOR_FUEL_MULTIPLIER.get()));
        burnTime = burnDuration;
        ItemStack remainder = fuel.getCraftingRemainingItem();
        if (fuel.getCount() == 1 && !remainder.isEmpty()) {
            items.setStackInSlot(SLOT_FUEL, remainder);
        } else {
            items.extractItem(SLOT_FUEL, 1, false);
        }
    }

    @Override
    public void onLoad() {
        super.onLoad();
        EnergyNetManager.markDirty(level, worldPosition);
    }

    @Override
    public void setRemoved() {
        super.setRemoved();
        EnergyNetManager.markDirty(level, worldPosition);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Items", items.serializeNBT(registries));
        tag.putLong("Energy", energy.getStored());
        tag.putInt("BurnTime", burnTime);
        tag.putInt("BurnDuration", burnDuration);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        items.deserializeNBT(registries, tag.getCompound("Items"));
        energy.setStored(tag.getLong("Energy"));
        burnTime = tag.getInt("BurnTime");
        burnDuration = tag.getInt("BurnDuration");
    }
}