package net.nezerit6.industrialage.machine;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.nezerit6.industrialage.registry.ModMenus;

public class CompressorMenu extends ProcessingMenu {
    public CompressorMenu(int id, Inventory inventory, RegistryFriendlyByteBuf buf) {
        this(id, inventory, (CompressorBlockEntity) inventory.player.level().getBlockEntity(buf.readBlockPos()));
    }

    public CompressorMenu(int id, Inventory inventory, CompressorBlockEntity compressor) {
        super(ModMenus.COMPRESSOR.get(), id, inventory, compressor);
    }
}