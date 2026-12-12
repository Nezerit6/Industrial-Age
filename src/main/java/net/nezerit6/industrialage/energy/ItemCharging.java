package net.nezerit6.industrialage.energy;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.nezerit6.industrialage.item.BatteryItem;

public final class ItemCharging {
    public static boolean canCharge(ItemStack stack) {
        if (stack.getItem() instanceof BatteryItem) {
            return true;
        }
        IEnergyStorage storage = stack.getCapability(Capabilities.EnergyStorage.ITEM);
        return storage != null && storage.canReceive();
    }

    public static boolean canDischarge(ItemStack stack) {
        if (stack.getItem() instanceof BatteryItem) {
            return true;
        }
        IEnergyStorage storage = stack.getCapability(Capabilities.EnergyStorage.ITEM);
        return storage != null && storage.canExtract();
    }

    public static long charge(ItemStack stack, EnergyBuffer from, VoltageTier tier) {
        long amount = Math.min(from.getStored(), tier.maxVoltage());
        if (amount <= 0 || stack.isEmpty()) {
            return 0;
        }
        long moved;
        if (stack.getItem() instanceof BatteryItem battery) {
            moved = battery.charge(stack, amount, tier, false);
        } else {
            IEnergyStorage storage = stack.getCapability(Capabilities.EnergyStorage.ITEM);
            moved = storage == null ? 0 : storage.receiveEnergy((int) amount, false);
        }
        if (moved > 0) {
            from.setStored(from.getStored() - moved);
        }
        return moved;
    }

    public static long discharge(ItemStack stack, EnergyBuffer to, VoltageTier tier) {
        long amount = Math.min(to.getFreeSpace(), tier.maxVoltage());
        if (amount <= 0 || stack.isEmpty()) {
            return 0;
        }
        long moved;
        if (stack.getItem() instanceof BatteryItem battery) {
            moved = battery.discharge(stack, amount, tier, false);
        } else {
            IEnergyStorage storage = stack.getCapability(Capabilities.EnergyStorage.ITEM);
            moved = storage == null ? 0 : storage.extractEnergy((int) amount, false);
        }
        if (moved > 0) {
            to.setStored(to.getStored() + moved);
        }
        return moved;
    }

    private ItemCharging() {
    }
}