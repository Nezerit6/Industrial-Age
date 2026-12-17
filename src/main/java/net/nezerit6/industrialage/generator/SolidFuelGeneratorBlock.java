package net.nezerit6.industrialage.generator;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.IItemHandler;
import net.nezerit6.industrialage.machine.MachineBlock;
import net.nezerit6.industrialage.client.MachineSound;
import net.nezerit6.industrialage.registry.ModBlockEntities;
import net.nezerit6.industrialage.registry.ModSounds;
import org.jetbrains.annotations.Nullable;

public class SolidFuelGeneratorBlock extends MachineBlock {
    public static final MapCodec<SolidFuelGeneratorBlock> CODEC = simpleCodec(SolidFuelGeneratorBlock::new);

    public SolidFuelGeneratorBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected IItemHandler inventory(BlockEntity be) {
        return ((SolidFuelGeneratorBlockEntity) be).getItems();
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new SolidFuelGeneratorBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide) {
            return createTickerHelper(type, ModBlockEntities.SOLID_FUEL_GENERATOR.get(),
                    (tickLevel, pos, tickState, generator) -> MachineSound.tick(pos, tickState, ModSounds.GENERATOR_LOOP.get(), null));
        }
        return createTickerHelper(type, ModBlockEntities.SOLID_FUEL_GENERATOR.get(), (tickLevel, pos, tickState, generator) -> generator.serverTick());
    }

    @Override
    public void animateTick(BlockState state, Level level, BlockPos pos, RandomSource random) {
        if (!state.getValue(LIT)) {
            return;
        }
        double x = pos.getX() + 0.5;
        double y = pos.getY() + 1.02;
        double z = pos.getZ() + 0.5;
        level.addParticle(ParticleTypes.SMOKE, x + (random.nextDouble() - 0.5) * 0.4, y, z + (random.nextDouble() - 0.5) * 0.4, 0, 0.03, 0);
        if (random.nextDouble() < 0.1) {
            level.playLocalSound(x, y, z, SoundEvents.FURNACE_FIRE_CRACKLE, SoundSource.BLOCKS, 1.0f, 1.0f, false);
        }
    }
}