package net.nezerit6.industrialage.rubber;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.Vec3;

public class RubberItem extends Item {
    private static final String FALL_SPEED = "industrial_age:fall_speed";
    private static final double MIN_BOUNCE = 0.1;

    public RubberItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean onEntityItemUpdate(ItemStack stack, ItemEntity entity) {
        CompoundTag data = entity.getPersistentData();
        Vec3 motion = entity.getDeltaMovement();
        double impact = data.getDouble(FALL_SPEED) - entity.getGravity();
        if (entity.onGround() && impact < -MIN_BOUNCE && !entity.isInWater() && !entity.isInLava()) {
            entity.setDeltaMovement(motion.x, -impact, motion.z);
            entity.setOnGround(false);
            data.remove(FALL_SPEED);
        } else if (motion.y < 0) {
            data.putDouble(FALL_SPEED, motion.y);
        } else {
            data.remove(FALL_SPEED);
        }
        return false;
    }
}