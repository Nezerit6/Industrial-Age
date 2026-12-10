package net.nezerit6.industrialage;

import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;

@Mod(IndustrialAge.MODID)
public final class IndustrialAge {
    public static final String MODID = "industrial_age";

    public IndustrialAge(IEventBus modBus, ModContainer container) {
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }
}