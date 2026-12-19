package net.nezerit6.industrialage.machine;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.IItemHandler;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.nezerit6.industrialage.Advancements;
import net.nezerit6.industrialage.client.MachineSound;
import net.nezerit6.industrialage.energy.EnergyBuffer;
import net.nezerit6.industrialage.energy.ItemCharging;
import net.nezerit6.industrialage.energy.VoltageTier;
import net.nezerit6.industrialage.energy.grid.EnergyNetManager;
import org.jetbrains.annotations.Nullable;

import java.util.function.IntSupplier;

public abstract class ProcessingMachineBlockEntity extends BlockEntity implements MenuProvider, Advancements.Holder {
    private static final int EVENT_INTERRUPT = 1;
    public static final int SLOT_INPUT = 0;
    public static final int SLOT_BATTERY = 1;
    public static final int SLOT_OUTPUT = 2;

    private final EnergyBuffer energy;
    private final ItemStackHandler items = new ItemStackHandler(3) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return slot == SLOT_INPUT ? canProcess(stack) : slot == SLOT_BATTERY && ItemCharging.canDischarge(stack);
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
    private final IntSupplier consumption;
    private final IntSupplier time;
    private int progress;
    private final Advancements.Owner owner = new Advancements.Owner();

    protected ProcessingMachineBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state,
                                           IntSupplier capacity, IntSupplier consumption, IntSupplier time) {
        super(type, pos, state);
        this.energy = EnergyBuffer.sink(capacity::getAsInt, () -> VoltageTier.LOW, EnergyBuffer.all(), this::setChanged);
        this.consumption = consumption;
        this.time = time;
    }

    protected boolean canProcess(ItemStack input) {
        return !result(input).isEmpty();
    }

    protected abstract ItemStack result(ItemStack input);

    protected int inputCount(ItemStack input) {
        return 1;
    }

    protected void onProcessed(ItemStack input) {
    }

    protected void resetProgress() {
        progress = 0;
        setChanged();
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

    public void serverTick() {
        if (ItemCharging.discharge(items.getStackInSlot(SLOT_BATTERY), energy, VoltageTier.LOW) > 0) {
            setChanged();
        }
        ItemStack input = items.getStackInSlot(SLOT_INPUT);
        ItemStack result = result(input);
        ItemStack output = items.getStackInSlot(SLOT_OUTPUT);
        boolean fits = !result.isEmpty() && input.getCount() >= inputCount(input) && (output.isEmpty()
                || ItemStack.isSameItemSameComponents(output, result) && output.getCount() + result.getCount() <= output.getMaxStackSize());
        int perTick = consumption.getAsInt();
        boolean working = fits && energy.getStored() >= perTick;
        boolean interrupted = !working && progress > 0 && getBlockState().getValue(MachineBlock.LIT);
        if (working) {
            energy.setStored(energy.getStored() - perTick);
            progress++;
            if (progress >= time.getAsInt()) {
                progress = 0;
                onProcessed(input);
                int count = inputCount(input);
                items.setStackInSlot(SLOT_INPUT, input.copyWithCount(input.getCount() - count));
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
        if (interrupted && fits) {
            owner.award(level, Advancements.RUNNING_ON_EMPTY);
        }
        if (interrupted) {
            level.blockEvent(worldPosition, state.getBlock(), EVENT_INTERRUPT, 0);
        }
    }

    @Override
    public boolean triggerEvent(int id, int param) {
        if (id != EVENT_INTERRUPT) {
            return super.triggerEvent(id, param);
        }
        if (level != null && level.isClientSide) {
            MachineSound.interrupt(worldPosition);
        }
        return true;
    }

    public long[] getSyncData() {
        return new long[]{energy.getStored(), energy.getCapacity(), progress, time.getAsInt()};
    }

    @Override
    public Advancements.Owner owner() {
        return owner;
    }

    @Override
    public Component getDisplayName() {
        return getBlockState().getBlock().getName();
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
        owner.save(tag);
        tag.put("Items", items.serializeNBT(registries));
        tag.putLong("Energy", energy.getStored());
        tag.putInt("Progress", progress);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        owner.load(tag);
        items.deserializeNBT(registries, tag.getCompound("Items"));
        energy.setStored(tag.getLong("Energy"));
        progress = tag.getInt("Progress");
    }
}