package net.xiaoyu.drop_force;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

@EventBusSubscriber
public class DropForceEvent {

    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        if (event.getEntity() instanceof ItemEntity itemEntity) {
            if (/*!itemEntity.hasImpulse*/!(itemEntity.getDeltaMovement().lengthSqr() > 0.1)) return;
            for (LivingEntity livingEntity : itemEntity.level().getEntitiesOfClass(LivingEntity.class, itemEntity.getBoundingBox())) {
                livingEntity.hurt(livingEntity.damageSources().source(DropForce.DROP_FORCE_DAMAGE_TYPE, itemEntity),
                    (float) (itemEntity.getItem().getCount() * itemEntity.getDeltaMovement().length()/* * 10*/)
                );
            }
        }
    }
}