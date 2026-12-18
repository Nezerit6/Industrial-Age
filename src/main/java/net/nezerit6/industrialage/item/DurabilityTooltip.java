package net.nezerit6.industrialage.item;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public final class DurabilityTooltip {
    public static void add(ItemStack stack, List<Component> tooltip, TooltipFlag flag) {
        if (flag.isAdvanced() || !stack.isDamageableItem()) {
            return;
        }
        int max = stack.getMaxDamage();
        tooltip.add(Component.translatable("tooltip.industrial_age.durability", max - stack.getDamageValue(), max)
                .withStyle(ChatFormatting.GRAY));
    }

    private DurabilityTooltip() {
    }
}