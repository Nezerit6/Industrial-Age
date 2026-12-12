package net.nezerit6.industrialage.item;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.energy.IEnergyStorage;

public record BatteryEnergyStorage(ItemStack stack, BatteryItem battery) implements IEnergyStorage {
    @Override
    public int receiveEnergy(int amount, boolean simulate) {
        return (int) battery.charge(stack, amount, battery.getTier(), simulate);
    }

    @Override
    public int extractEnergy(int amount, boolean simulate) {
        return (int) battery.discharge(stack, amount, battery.getTier(), simulate);
    }

    @Override
    public int getEnergyStored() {
        return (int) BatteryItem.getStored(stack);
    }

    @Override
    public int getMaxEnergyStored() {
        return (int) battery.getCapacity();
    }

    @Override
    public boolean canExtract() {
        return true;
    }

    @Override
    public boolean canReceive() {
        return true;
    }
}