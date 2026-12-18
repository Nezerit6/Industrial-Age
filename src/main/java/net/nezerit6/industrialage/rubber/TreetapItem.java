package net.nezerit6.industrialage.rubber;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.nezerit6.industrialage.item.DurabilityTooltip;
import net.nezerit6.industrialage.registry.ModItems;

import java.util.List;

public class TreetapItem extends Item {
    public TreetapItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);
        if (!(state.getBlock() instanceof RubberLogBlock)) {
            return InteractionResult.PASS;
        }
        Direction face = context.getClickedFace();
        ResinState resin = state.getValue(RubberLogBlock.RESIN);
        if (resin == ResinState.NONE || state.getValue(RubberLogBlock.FACING) != face) {
            return InteractionResult.PASS;
        }
        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        }
        RandomSource random = level.random;
        int count;
        if (resin == ResinState.WET) {
            count = 1 + random.nextInt(3);
            level.setBlock(pos, state.setValue(RubberLogBlock.RESIN, ResinState.DRY), 3);
        } else {
            count = random.nextBoolean() ? 1 : 0;
            if (random.nextInt(4) == 0) {
                level.setBlock(pos, state.setValue(RubberLogBlock.RESIN, ResinState.NONE), 3);
            }
        }
        if (count > 0) {
            Block.popResourceFromFace(level, pos, face, new ItemStack(ModItems.STICKY_RESIN.get(), count));
        }
        level.playSound(null, pos, SoundEvents.HONEY_DRINK, SoundSource.BLOCKS, 0.6f, 1.2f);
        if (context.getPlayer() != null) {
            context.getItemInHand().hurtAndBreak(1, context.getPlayer(), LivingEntity.getSlotForHand(context.getHand()));
        }
        return InteractionResult.CONSUME;
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        DurabilityTooltip.add(stack, tooltip, flag);
    }
}