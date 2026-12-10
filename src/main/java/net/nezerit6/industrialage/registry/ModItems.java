package net.nezerit6.industrialage.registry;

import net.minecraft.world.item.BlockItem;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.nezerit6.industrialage.IndustrialAge;

public final class ModItems {
    public static final DeferredRegister.Items REGISTER = DeferredRegister.createItems(IndustrialAge.MODID);

    public static final DeferredItem<BlockItem> TIN_CABLE = REGISTER.registerSimpleBlockItem(ModBlocks.TIN_CABLE);

    private ModItems() {
    }
}