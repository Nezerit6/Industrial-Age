package net.nezerit6.industrialage.storage;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.Connection;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundBlockEntityDataPacket;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.ItemStackHandler;
import net.nezerit6.industrialage.Config;
import net.nezerit6.industrialage.energy.EnergyBuffer;
import net.nezerit6.industrialage.energy.ItemCharging;
import net.nezerit6.industrialage.energy.VoltageTier;
import net.nezerit6.industrialage.energy.grid.EnergyNetManager;
import net.nezerit6.industrialage.registry.ModBlockEntities;

public class EnergyCellBlockEntity extends BlockEntity implements MenuProvider {
    public static final int SLOT_CHARGE = 0;
    public static final int SLOT_DISCHARGE = 1;
    public static final int BAR_LENGTH = 8;
    private static final double WRENCH_RETAINED = 0.8;

    private final EnergyBuffer energy = new EnergyBuffer(Config.ENERGY_CELL_CAPACITY::get, () -> VoltageTier.LOW, () -> VoltageTier.LOW,
            () -> 1, side -> side != facing(), side -> side == facing(), this::setChanged);
    private final ItemStackHandler items = new ItemStackHandler(2) {
        @Override
        protected void onContentsChanged(int slot) {
            setChanged();
        }

        @Override
        public boolean isItemValid(int slot, ItemStack stack) {
            return slot == SLOT_CHARGE ? ItemCharging.canCharge(stack) : ItemCharging.canDischarge(stack);
        }
    };

    private int barFill;

    public EnergyCellBlockEntity(BlockPos pos, BlockState state) {
        super(ModBlockEntities.ENERGY_CELL.get(), pos, state);
    }

    public ItemStack wrenchDrop() {
        ItemStack drop = new ItemStack(getBlockState().getBlock());
        long kept = (long) (energy.getStored() * WRENCH_RETAINED);
        if (kept > 0) {
            CompoundTag tag = new CompoundTag();
            tag.putLong("Energy", kept);
            BlockItem.setBlockEntityData(drop, getType(), tag);
        }
        return drop;
    }

    public Direction facing() {
        return getBlockState().getValue(EnergyCellBlock.FACING);
    }

    public int getBarFill() {
        return barFill;
    }

    public EnergyBuffer getEnergy() {
        return energy;
    }

    public ItemStackHandler getItems() {
        return items;
    }

    public void serverTick() {
        energy.resetTick();
        long moved = ItemCharging.charge(items.getStackInSlot(SLOT_CHARGE), energy, VoltageTier.LOW)
                + ItemCharging.discharge(items.getStackInSlot(SLOT_DISCHARGE), energy, VoltageTier.LOW);
        if (moved > 0) {
            setChanged();
        }
        int fill = (int) (BAR_LENGTH * energy.getStored() / Math.max(1, energy.getCapacity()));
        if (fill != barFill) {
            barFill = fill;
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), Block.UPDATE_CLIENTS);
        }
    }

    public long[] getSyncData() {
        return new long[]{energy.getStored(), energy.getCapacity()};
    }

    @Override
    public Component getDisplayName() {
        return getBlockState().getBlock().getName();
    }

    @Override
    public AbstractContainerMenu createMenu(int id, Inventory inventory, Player player) {
        return new EnergyCellMenu(id, inventory, this);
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
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag tag = new CompoundTag();
        tag.putInt("BarFill", barFill);
        return tag;
    }

    @Override
    public ClientboundBlockEntityDataPacket getUpdatePacket() {
        return ClientboundBlockEntityDataPacket.create(this);
    }

    @Override
    public void handleUpdateTag(CompoundTag tag, HolderLookup.Provider registries) {
        barFill = tag.getInt("BarFill");
    }

    @Override
    public void onDataPacket(Connection connection, ClientboundBlockEntityDataPacket packet, HolderLookup.Provider registries) {
        handleUpdateTag(packet.getTag(), registries);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.put("Items", items.serializeNBT(registries));
        tag.putLong("Energy", energy.getStored());
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        items.deserializeNBT(registries, tag.getCompound("Items"));
        energy.setStored(tag.getLong("Energy"));
    }
}