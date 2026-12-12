package net.nezerit6.industrialage.rubber;

import net.minecraft.world.entity.vehicle.Boat;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.fml.common.asm.enumextension.EnumProxy;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.registry.ModBlocks;
import net.nezerit6.industrialage.registry.ModItems;

import java.util.function.Supplier;

public final class RubberBoat {
    public static final EnumProxy<Boat.Type> TYPE = new EnumProxy<>(Boat.Type.class,
            (Supplier<Block>) () -> ModBlocks.RUBBER_PLANKS.get(),
            IndustrialAge.MODID + ":rubber",
            (Supplier<Item>) () -> ModItems.RUBBER_BOAT.get(),
            (Supplier<Item>) () -> ModItems.RUBBER_CHEST_BOAT.get(),
            (Supplier<Item>) () -> Items.STICK,
            false);

    private RubberBoat() {
    }
}