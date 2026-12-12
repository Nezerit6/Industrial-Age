package net.nezerit6.industrialage.machine;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.nezerit6.industrialage.Config;
import net.nezerit6.industrialage.energy.EnergyBuffer;
import net.nezerit6.industrialage.energy.ItemCharging;
import net.nezerit6.industrialage.energy.VoltageTier;
import net.nezerit6.industrialage.energy.grid.EnergyNetManager;
import net.nezerit6.industrialage.registry.ModBlockEntities;
import org.jetbrains.annotations.Nullable;

public class ElectricFurnaceBlockEntity extends BlockEntity implements MenuProvider {
    public static final int SLOT_INPUT = 0;
    public static final int SLOT_BATTERY = 1;
    public static final int SLOT_OUTPUT = 2;

    private final EnergyBuffer energy = EnergyBuffer.sink(Config.FURNACE_CAPACITY::get, () -> VoltageTier.LOW,
            EnergyBuffer.all(), this::setChanged);
    private final ItemStackHandler items = new ItemStackHandler(3) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return slot == SLOT_INPUT ? !result(stack).isEmpty() : slot == SLOT_BATTERY && ItemCharging.canDischarge(stack);
        }
    };
    private final IItemHandler automation = new IItemHandler() {
        @Override
        public int getSlots() {
            return 2;
        }

        @Override
        public ItemStack getStackInSlot(int slot) {
            return items.getStackInSlot(handlerSlot(slot));
        }

        @Override
        public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
            return slot == 0 ? items.insertItem(SLOT_INPUT, stack, simulate) : stack;
        }

        @Override
        public ItemStack extractItem(int slot, int amount, boolean simulate) {
            return slot == 1 ? items.extractItem(SLOT_OUTPUT, amount, simulate) : ItemStack.EMPTY;
        }

        @Override
        public int getSlotLimit(int slot) {
            return items.getSlotLimit(handlerSlot(slot));
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return slot == 0 && items.isItemValid(SLOT_INPUT, stack);
        }

        private int handlerSlot(int slot) {
            return slot == 0 ? SLOT_INPUT : SLOT_OUTPUT;
        }
    };

    private int progress;
    private float experience;

    public ElectricFurnaceBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.ELECTRIC_FURNACE.get(), pos, state);
    }

    public EnergyBuffer getEnergy() {
        return energy;
    }

    public ItemStackHandler getItems() {
        return items;
    }

    public IItemHandler getItemHandler(@Nullable Direction side) {
        return side == null ? items : automation;
    }

    private ItemStack result(ItemStack input) {
        if (level == null || input.isEmpty()) {
            return ItemStack.EMPTY;
        }
        return level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, new SingleRecipeInput(input), level)
                .map(recipe -> recipe.value().getResultItem(level.registryAccess()).copy())
                .orElse(ItemStack.EMPTY);
    }

    private float experience(ItemStack input) {
        return level.getRecipeManager().getRecipeFor(RecipeType.SMELTING, new SingleRecipeInput(input), level)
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

    public void serverTick() {
        if (ItemCharging.discharge(items.getStackInSlot(SLOT_BATTERY), energy, VoltageTier.LOW) > 0) {
            setChanged();
        }
        ItemStack result = result(items.getStackInSlot(SLOT_INPUT));
        ItemStack output = items.getStackInSlot(SLOT_OUTPUT);
        boolean fits = !result.isEmpty() && (output.isEmpty()
                || ItemStack.isSameItemSameComponents(output, result) && output.getCount() + result.getCount() <= output.getMaxStackSize());
        int consumption = Config.FURNACE_CONSUMPTION.get();
        boolean working = fits && energy.getStored() >= consumption;
        if (working) {
            energy.setStored(energy.getStored() - consumption);
            progress++;
            if (progress >= Config.FURNACE_TIME.get()) {
                progress = 0;
                experience += experience(items.getStackInSlot(SLOT_INPUT));
                items.getStackInSlot(SLOT_INPUT).shrink(1);
                items.setStackInSlot(SLOT_INPUT, items.getStackInSlot(SLOT_INPUT));
                items.setStackInSlot(SLOT_OUTPUT, output.isEmpty() ? result : output.copyWithCount(output.getCount() + result.getCount()));
            }
            setChanged();
        } else if (!fits && progress > 0) {
            progress = 0;
            setChanged();
        }
        BlockState state = getBlockState();
        if (state.getValue(MachineBlock.LIT) != working) {
            level.setBlockAndUpdate(worldPosition, state.setValue(MachineBlock.LIT, working));
        }
    }

    public long[] getSyncData() {
        return new long[]{energy.getStored(), energy.getCapacity(), progress, Config.FURNACE_TIME.get()};
    }

    @Override
    public Component getDisplayName() {
        return getBlockState().getBlock().getName();
    }

    @Override
    public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
        return new ElectricFurnaceMenu(id, inventory, this);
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
        tag.putInt("Progress", progress);
        tag.putFloat("Experience", experience);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        items.deserializeNBT(registries, tag.getCompound("Items"));
        energy.setStored(tag.getLong("Energy"));
        progress = tag.getInt("Progress");
        experience = tag.getFloat("Experience");
    }
}