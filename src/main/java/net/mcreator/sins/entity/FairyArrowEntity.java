package net.mcreator.sins.entity;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class FairyArrowEntity extends AbstractArrow {
    public FairyArrowEntity(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
    }

    @Override
    protected ItemStack getDefaultPickupItem() {
        return ItemStack.EMPTY;
    }

    public static FairyArrowEntity spawn(ServerLevel level, LivingEntity owner, Vec3 pos, Vec3 dir, float speed) {
        FairyArrowEntity arrow = new FairyArrowEntity(EntityType.ARROW, level);
        arrow.setOwner(owner);
        arrow.setPos(pos.x, pos.y, pos.z);
        Vec3 n = dir.lengthSqr() < 1.0E-8 ? new Vec3(0, -1, 0) : dir.normalize();
        arrow.setDeltaMovement(n.scale(speed));
        level.addFreshEntity(arrow);
        return arrow;
    }
}