package net.nezerit6.industrialage.machine;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.items.IItemHandler;
import net.nezerit6.industrialage.client.MachineSound;
import net.nezerit6.industrialage.registry.ModBlockEntities;
import net.nezerit6.industrialage.registry.ModSounds;
import org.jetbrains.annotations.Nullable;

public class CompressorBlock extends MachineBlock {
    public static final MapCodec<CompressorBlock> CODEC = simpleCodec(CompressorBlock::new);

    public CompressorBlock(Properties properties) {
        super(properties);
    }

    @Override
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    protected IItemHandler inventory(BlockEntity be) {
        return ((CompressorBlockEntity) be).getItems();
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CompressorBlockEntity(pos, state);
    }

    @Nullable
    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (level.isClientSide) {
            return createTickerHelper(type, ModBlockEntities.COMPRESSOR.get(),
                    (tickLevel, pos, tickState, compressor) -> MachineSound.tick(pos, tickState, ModSounds.MACERATOR_LOOP.get(), ModSounds.MACHINE_INTERRUPT.get()));
        }
        return createTickerHelper(type, ModBlockEntities.COMPRESSOR.get(), (tickLevel, pos, tickState, compressor) -> compressor.serverTick());
    }
}