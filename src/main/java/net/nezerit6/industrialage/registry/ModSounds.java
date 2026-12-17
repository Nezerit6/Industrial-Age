package net.nezerit6.industrialage.registry;

import net.minecraft.core.registries.Registries;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.nezerit6.industrialage.IndustrialAge;

public final class ModSounds {
    public static final DeferredRegister<SoundEvent> REGISTER = DeferredRegister.create(Registries.SOUND_EVENT, IndustrialAge.MODID);

    public static final DeferredHolder<SoundEvent, SoundEvent> WRENCH_USE = REGISTER.register("item.wrench.use",
            () -> SoundEvent.createVariableRangeEvent(IndustrialAge.id("item.wrench.use")));

    private ModSounds() {
    }
}