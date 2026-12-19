package net.nezerit6.industrialage.machine;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.nezerit6.industrialage.recipe.MetalFormingRecipe;
import net.nezerit6.industrialage.registry.ModMenus;

public class MetalFormerMenu extends ProcessingMenu {
    public MetalFormerMenu(int id, Inventory inventory, RegistryFriendlyByteBuf buf) {
        this(id, inventory, (MetalFormerBlockEntity) inventory.player.level().getBlockEntity(buf.readBlockPos()));
    }

    public MetalFormerMenu(int id, Inventory inventory, MetalFormerBlockEntity former) {
        super(ModMenus.METAL_FORMER.get(), id, inventory, former, MetalFormerBlockEntity.SYNC_MODE + 1);
    }

    public MetalFormingRecipe.Mode mode() {
        MetalFormingRecipe.Mode[] modes = MetalFormingRecipe.Mode.values();
        return modes[(int) Math.min(data(MetalFormerBlockEntity.SYNC_MODE), modes.length - 1)];
    }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        if (id != 0) {
            return false;
        }
        ((MetalFormerBlockEntity) machine).switchMode();
        return true;
    }
}