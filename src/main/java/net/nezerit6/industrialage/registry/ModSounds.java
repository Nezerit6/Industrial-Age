package net.nezerit6.industrialage.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.nezerit6.industrialage.IndustrialAge;

public final class ModSounds {
    public static final DeferredRegister<SoundEvent> REGISTER = DeferredRegister.create(Registries.SOUND_EVENT, IndustrialAge.MODID);

    public static final DeferredHolder<SoundEvent, SoundEvent> WRENCH_USE = register("item.wrench.use");
    public static final DeferredHolder<SoundEvent, SoundEvent> MACERATOR_LOOP = register("block.macerator.loop");
    public static final DeferredHolder<SoundEvent, SoundEvent> ELECTRIC_FURNACE_LOOP = register("block.electric_furnace.loop");
    public static final DeferredHolder<SoundEvent, SoundEvent> GENERATOR_LOOP = register("block.generator.loop");
    public static final DeferredHolder<SoundEvent, SoundEvent> MACHINE_INTERRUPT = register("block.machine.interrupt");
    public static final DeferredHolder<SoundEvent, SoundEvent> MACHINE_OVERLOAD = register("block.machine.overload");

    private ModSounds() {
    }

    private static DeferredHolder<SoundEvent, SoundEvent> register(String name) {
        return REGISTER.register(name, () -> SoundEvent.createVariableRangeEvent(IndustrialAge.id(name)));
    }
}