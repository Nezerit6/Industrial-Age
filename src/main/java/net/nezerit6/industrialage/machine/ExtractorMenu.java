package net.nezerit6.industrialage.machine;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.nezerit6.industrialage.registry.ModMenus;

public class ExtractorMenu extends ProcessingMenu {
    public ExtractorMenu(int id, Inventory inventory, RegistryFriendlyByteBuf buf) {
        this(id, inventory, (ExtractorBlockEntity) inventory.player.level().getBlockEntity(buf.readBlockPos()));
    }

    public ExtractorMenu(int id, Inventory inventory, ExtractorBlockEntity extractor) {
        super(ModMenus.EXTRACTOR.get(), id, inventory, extractor);
    }
}