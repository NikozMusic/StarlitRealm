package net.zmods.starlit.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.data.*;
import net.minecraft.entity.mob.PathAwareEntity;
import net.minecraft.world.World;

public abstract class StarlitEntity extends PathAwareEntity {

    private static final TrackedData<Long> HEALTH = DataTracker.registerData(StarlitEntity.class, TrackedDataHandlerRegistry.LONG);

    protected StarlitEntity(EntityType<? extends PathAwareEntity> entityType, World world) {
        super(entityType, world);
    }
}
