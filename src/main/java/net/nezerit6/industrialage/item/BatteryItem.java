package net.nezerit6.industrialage.item;

import net.minecraft.ChatFormatting;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.nezerit6.industrialage.energy.EnergyFormat;
import net.nezerit6.industrialage.energy.VoltageTier;
import net.nezerit6.industrialage.registry.ModDataComponents;

import java.util.List;

public class BatteryItem extends Item {
    private final long capacity;
    private final long transferLimit;
    private final VoltageTier tier;

    public BatteryItem(Properties properties, long capacity, long transferLimit, VoltageTier tier) {
        super(properties.stacksTo(1));
        this.capacity = capacity;
        this.transferLimit = transferLimit;
        this.tier = tier;
    }

    public long getCapacity() {
        return capacity;
    }

    public long getTransferLimit() {
        return transferLimit;
    }

    public VoltageTier getTier() {
        return tier;
    }

    public static long getStored(ItemStack stack) {
        return stack.getOrDefault(ModDataComponents.ENERGY.get(), 0L);
    }

    public static void setStored(ItemStack stack, long value) {
        stack.set(ModDataComponents.ENERGY.get(), value);
    }

    public long charge(ItemStack stack, long amount, VoltageTier sourceTier, boolean simulate) {
        if (tier.ordinal() > sourceTier.ordinal() || stack.getCount() != 1) {
            return 0;
        }
        long stored = getStored(stack);
        long moved = Math.max(0, Math.min(Math.min(amount, transferLimit), capacity - stored));
        if (!simulate && moved > 0) {
            setStored(stack, stored + moved);
        }
        return moved;
    }

    public long discharge(ItemStack stack, long amount, VoltageTier sinkTier, boolean simulate) {
        if (tier.ordinal() > sinkTier.ordinal() || stack.getCount() != 1) {
            return 0;
        }
        long stored = getStored(stack);
        long moved = Math.max(0, Math.min(Math.min(amount, transferLimit), stored));
        if (!simulate && moved > 0) {
            setStored(stack, stored - moved);
        }
        return moved;
    }

    @Override
    public boolean isBarVisible(ItemStack stack) {
        return true;
    }

    @Override
    public int getBarWidth(ItemStack stack) {
        return Math.round(13.0f * getStored(stack) / capacity);
    }

    @Override
    public int getBarColor(ItemStack stack) {
        return Mth.hsvToRgb(0.5f, 0.6f, 1.0f);
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.industrial_age.energy", EnergyFormat.si(getStored(stack)), EnergyFormat.si(capacity)).withStyle(ChatFormatting.GRAY));
        if (Screen.hasShiftDown()) {
            tooltip.add(Component.translatable("tooltip.industrial_age.tier", tier.level()).withStyle(ChatFormatting.GRAY));
        }
    }
}