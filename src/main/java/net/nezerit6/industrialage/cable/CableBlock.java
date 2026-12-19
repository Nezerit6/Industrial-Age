package net.nezerit6.industrialage.cable;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.PipeBlock;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.nezerit6.industrialage.energy.EnergyCapabilities;
import net.nezerit6.industrialage.energy.IEnergyHandler;

import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class CableBlock extends Block implements EntityBlock {
    public static final MapCodec<CableBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            StringRepresentable.fromEnum(CableType::values).fieldOf("cable").forGetter(CableBlock::getCableType),
            propertiesCodec()
    ).apply(instance, CableBlock::new));
    public static final Map<Direction, BooleanProperty> CONNECTIONS = PipeBlock.PROPERTY_BY_DIRECTION;

    private final CableType type;
    private final Map<BlockState, VoxelShape> shapes = new ConcurrentHashMap<>();

    public CableBlock(CableType type, Properties properties) {
        super(properties);
        this.type = type;
        BlockState state = stateDefinition.any();
        for (BooleanProperty property : CONNECTIONS.values()) {
            state = state.setValue(property, false);
        }
        registerDefaultState(state);
    }

    public CableType getCableType() {
        return type;
    }

    @Override
    protected MapCodec<? extends Block> codec() {
        return CODEC;
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new CableBlockEntity(pos, state);
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(CONNECTIONS.values().toArray(BooleanProperty[]::new));
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = defaultBlockState();
        for (Direction dir : Direction.values()) {
            state = state.setValue(CONNECTIONS.get(dir), connectsTo(context.getLevel(), context.getClickedPos(), dir));
        }
        return state;
    }

    @Override
    protected BlockState updateShape(BlockState state, Direction dir, BlockState neighborState, LevelAccessor level,
                                     BlockPos pos, BlockPos neighborPos) {
        return state.setValue(CONNECTIONS.get(dir), connectsTo(level, pos, dir));
    }

    public static boolean connectsTo(LevelAccessor level, BlockPos pos, Direction dir) {
        BlockPos other = pos.relative(dir);
        if (level.getBlockState(other).getBlock() instanceof CableBlock) {
            return true;
        }
        if (!(level instanceof Level realLevel)) {
            return false;
        }
        Direction side = dir.getOpposite();
        IEnergyHandler handler = realLevel.getCapability(EnergyCapabilities.BLOCK, other, side);
        return handler != null && handler.connectsTo(side);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return shapes.computeIfAbsent(state, this::buildShape);
    }

    private VoxelShape buildShape(BlockState state) {
        double half = type.thickness() / 2.0;
        double lo = 8 - half;
        double hi = 8 + half;
        VoxelShape shape = Block.box(lo, lo, lo, hi, hi, hi);
        for (Direction dir : Direction.values()) {
            if (!state.getValue(CONNECTIONS.get(dir))) {
                continue;
            }
            shape = Shapes.or(shape, switch (dir) {
                case DOWN -> Block.box(lo, 0, lo, hi, lo, hi);
                case UP -> Block.box(lo, hi, lo, hi, 16, hi);
                case NORTH -> Block.box(lo, lo, 0, hi, hi, lo);
                case SOUTH -> Block.box(lo, lo, hi, hi, hi, 16);
                case WEST -> Block.box(0, lo, lo, lo, hi, hi);
                case EAST -> Block.box(hi, lo, lo, 16, hi, hi);
            });
        }
        return shape;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        tooltip.add(Component.translatable("tooltip.industrial_age.cable_capacity", type.capacity()).withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("tooltip.industrial_age.cable_loss", new DecimalFormat("0.00#").format(type.milliLoss() / 1000.0)).withStyle(ChatFormatting.GRAY));
    }
}