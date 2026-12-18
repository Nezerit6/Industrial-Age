package net.nezerit6.industrialage.item;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.nezerit6.industrialage.machine.MachineBlock;
import net.nezerit6.industrialage.registry.ModSounds;
import net.nezerit6.industrialage.storage.EnergyCellBlock;

import java.util.List;

public class WrenchItem extends Item {
    public static final int ROTATE_COST = 1;
    public static final int REMOVE_COST = 10;

    public WrenchItem(Properties properties) {
        super(properties.durability(120));
    }

    private static DirectionProperty facing(BlockState state) {
        if (state.getBlock() instanceof MachineBlock) {
            return MachineBlock.FACING;
        }
        if (state.getBlock() instanceof EnergyCellBlock) {
            return EnergyCellBlock.FACING;
        }
        return null;
    }

    @Override
    public InteractionResult onItemUseFirst(ItemStack stack, UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);
        DirectionProperty property = facing(state);
        if (property == null) {
            return InteractionResult.PASS;
        }
        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        }
        Player player = context.getPlayer();
        ItemStack wrench = context.getItemInHand();
        Direction target = player != null && player.isSecondaryUseActive()
                ? context.getClickedFace().getOpposite() : context.getClickedFace();
        if (property.getPossibleValues().contains(target) && state.getValue(property) != target) {
            level.setBlockAndUpdate(pos, state.setValue(property, target));
            damage(wrench, ROTATE_COST, player, context);
        } else {
            level.removeBlock(pos, false);
            Block.popResource(level, pos, new ItemStack(state.getBlock()));
            damage(wrench, REMOVE_COST, player, context);
        }
        level.playSound(null, pos, ModSounds.WRENCH_USE.get(), SoundSource.BLOCKS, 0.8f, 0.9f + level.random.nextFloat() * 0.2f);
        return InteractionResult.CONSUME;
    }

    private static void damage(ItemStack wrench, int amount, Player player, UseOnContext context) {
        if (player != null) {
            wrench.hurtAndBreak(amount, player, LivingEntity.getSlotForHand(context.getHand()));
        }
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        DurabilityTooltip.add(stack, tooltip, flag);
    }
}