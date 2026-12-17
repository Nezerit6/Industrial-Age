package net.nezerit6.industrialage.machine;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.nezerit6.industrialage.registry.ModMenus;

public class ElectricFurnaceMenu extends ProcessingMenu {
    public ElectricFurnaceMenu(int id, Inventory inventory, RegistryFriendlyByteBuf buf) {
        this(id, inventory, (ElectricFurnaceBlockEntity) inventory.player.level().getBlockEntity(buf.readBlockPos()));
    }

    public ElectricFurnaceMenu(int id, Inventory inventory, ElectricFurnaceBlockEntity furnace) {
        super(ModMenus.ELECTRIC_FURNACE.get(), id, inventory, furnace);
    }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        if (id != 0) {
            return false;
        }
        ((ElectricFurnaceBlockEntity) machine).collectExperience(player);
        return true;
    }
}