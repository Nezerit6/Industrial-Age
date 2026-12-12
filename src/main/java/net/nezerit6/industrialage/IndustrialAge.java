package net.nezerit6.industrialage;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FireBlock;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.nezerit6.industrialage.energy.grid.EnergyNetManager;
import net.nezerit6.industrialage.network.MenuSyncPayload;
import net.nezerit6.industrialage.registry.ModBlockEntities;
import net.nezerit6.industrialage.registry.ModBlocks;
import net.nezerit6.industrialage.registry.ModCapabilities;
import net.nezerit6.industrialage.registry.ModCreativeTabs;
import net.nezerit6.industrialage.registry.ModItems;
import net.nezerit6.industrialage.registry.ModMenus;
import net.nezerit6.industrialage.registry.ModWorldgen;

@Mod(IndustrialAge.MODID)
public final class IndustrialAge {
    public static final String MODID = "industrial_age";

    public IndustrialAge(IEventBus modBus, ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
        ModBlocks.REGISTER.register(modBus);
        ModItems.REGISTER.register(modBus);
        ModWorldgen.DECORATORS.register(modBus);
        ModWorldgen.FOLIAGE_PLACERS.register(modBus);
        ModBlockEntities.REGISTER.register(modBus);
        ModMenus.REGISTER.register(modBus);
        ModCreativeTabs.REGISTER.register(modBus);
        modBus.addListener(ModCapabilities::register);
        modBus.addListener(MenuSyncPayload::register);
        EnergyNetManager.register(NeoForge.EVENT_BUS);
        modBus.addListener(IndustrialAge::commonSetup);
    }

    private static void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            FireBlock fire = (FireBlock) Blocks.FIRE;
            fire.setFlammable(ModBlocks.RUBBER_LOG.get(), 5, 5);
            fire.setFlammable(ModBlocks.STRIPPED_RUBBER_LOG.get(), 5, 5);
            fire.setFlammable(ModBlocks.RUBBER_WOOD.get(), 5, 5);
            fire.setFlammable(ModBlocks.STRIPPED_RUBBER_WOOD.get(), 5, 5);
            fire.setFlammable(ModBlocks.RUBBER_PLANKS.get(), 5, 20);
            fire.setFlammable(ModBlocks.RUBBER_STAIRS.get(), 5, 20);
            fire.setFlammable(ModBlocks.RUBBER_SLAB.get(), 5, 20);
            fire.setFlammable(ModBlocks.RUBBER_LEAVES.get(), 30, 60);
        });
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}