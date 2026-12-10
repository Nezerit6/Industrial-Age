package net.nezerit6.industrialage.registry;

import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.nezerit6.industrialage.IndustrialAge;
import net.nezerit6.industrialage.cable.CableBlock;
import net.nezerit6.industrialage.cable.CableType;

public final class ModBlocks {
    public static final DeferredRegister.Blocks REGISTER = DeferredRegister.createBlocks(IndustrialAge.MODID);

    public static final DeferredBlock<CableBlock> TIN_CABLE = cable(CableType.TIN, MapColor.CLAY, SoundType.METAL);

    private static DeferredBlock<CableBlock> cable(CableType type, MapColor color, SoundType sound) {
        return REGISTER.registerBlock(type.getSerializedName(), properties -> new CableBlock(type, properties),
                BlockBehaviour.Properties.of().mapColor(color).strength(0.4f).sound(sound).noOcclusion()
                        .pushReaction(PushReaction.DESTROY));
    }

    private ModBlocks() {
    }
}