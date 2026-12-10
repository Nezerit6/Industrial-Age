package net.nezerit6.industrialage.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.cable.CableBlockEntity;

public final class ModBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> REGISTER = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, IndustrialAge.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<CableBlockEntity>> CABLE = REGISTER.register("cable",
            () -> BlockEntityType.Builder.of(CableBlockEntity::new, ModBlocks.TIN_CABLE.get()).build(null));

    private ModBlockEntities() {
    }
}