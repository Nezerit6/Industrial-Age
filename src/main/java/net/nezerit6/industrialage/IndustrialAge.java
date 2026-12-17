package net.nezerit6.industrialage;

import net.minecraft.core.dispenser.BoatDispenseItemBehavior;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.FireBlock;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.nezerit6.industrialage.energy.grid.EnergyNetManager;
import net.nezerit6.industrialage.network.MenuSyncPayload;
import net.nezerit6.industrialage.registry.ModBlockEntities;
import net.nezerit6.industrialage.registry.ModBlocks;
import net.nezerit6.industrialage.registry.ModCapabilities;
import net.nezerit6.industrialage.registry.ModCreativeTabs;
import net.nezerit6.industrialage.registry.ModDataComponents;
import net.nezerit6.industrialage.registry.ModItems;
import net.nezerit6.industrialage.registry.ModMenus;
import net.nezerit6.industrialage.registry.ModRecipes;
import net.nezerit6.industrialage.registry.ModSounds;
import net.nezerit6.industrialage.registry.ModWorldgen;
import net.nezerit6.industrialage.rubber.RubberBoat;

@Mod(IndustrialAge.MODID)
public final class IndustrialAge {
    public static final String MODID = "industrial_age";

    public IndustrialAge(IEventBus modBus, ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        ModBlocks.REGISTER.register(modBus);
        ModItems.REGISTER.register(modBus);
        ModDataComponents.REGISTER.register(modBus);
        ModWorldgen.DECORATORS.register(modBus);
        ModWorldgen.FOLIAGE_PLACERS.register(modBus);
        ModWorldgen.TRUNK_PLACERS.register(modBus);
        ModBlockEntities.REGISTER.register(modBus);
        ModMenus.REGISTER.register(modBus);
        ModSounds.REGISTER.register(modBus);
        ModRecipes.TYPES.register(modBus);
        ModRecipes.SERIALIZERS.register(modBus);
        ModCreativeTabs.REGISTER.register(modBus);
        modBus.addListener(ModCapabilities::register);
        modBus.addListener(MenuSyncPayload::register);
        EnergyNetManager.register(NeoForge.EVENT_BUS);
        modBus.addListener(IndustrialAge::commonSetup);
        modBus.addListener(IndustrialAge::addSignBlocks);
    }

    private static void addSignBlocks(BlockEntityTypeAddBlocksEvent event) {
        event.modify(BlockEntityType.SIGN, ModBlocks.RUBBER_SIGN.get(), ModBlocks.RUBBER_WALL_SIGN.get());
        event.modify(BlockEntityType.HANGING_SIGN, ModBlocks.RUBBER_HANGING_SIGN.get(), ModBlocks.RUBBER_WALL_HANGING_SIGN.get());
    }

    private static void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            DispenserBlock.registerBehavior(ModItems.RUBBER_BOAT.get(), new BoatDispenseItemBehavior(RubberBoat.TYPE.getValue()));
            DispenserBlock.registerBehavior(ModItems.RUBBER_CHEST_BOAT.get(), new BoatDispenseItemBehavior(RubberBoat.TYPE.getValue(), true));
            FireBlock fire = (FireBlock) Blocks.FIRE;
            fire.setFlammable(ModBlocks.RUBBER_LOG.get(), 5, 5);
            fire.setFlammable(ModBlocks.STRIPPED_RUBBER_LOG.get(), 5, 5);
            fire.setFlammable(ModBlocks.RUBBER_WOOD.get(), 5, 5);
            fire.setFlammable(ModBlocks.STRIPPED_RUBBER_WOOD.get(), 5, 5);
            fire.setFlammable(ModBlocks.RUBBER_PLANKS.get(), 5, 20);
            fire.setFlammable(ModBlocks.RUBBER_STAIRS.get(), 5, 20);
            fire.setFlammable(ModBlocks.RUBBER_SLAB.get(), 5, 20);
            fire.setFlammable(ModBlocks.RUBBER_FENCE.get(), 5, 20);
            fire.setFlammable(ModBlocks.RUBBER_FENCE_GATE.get(), 5, 20);
            fire.setFlammable(ModBlocks.RUBBER_LEAVES.get(), 30, 60);
        });
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}