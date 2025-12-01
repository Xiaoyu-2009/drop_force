package net.xiaoyu.drop_force;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

@EventBusSubscriber(modid = DropForce.MOD_ID)
public class DropForceEvent {

    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        if (event.getEntity() instanceof ItemEntity) {
            ItemEntity itemEntity = (ItemEntity) event.getEntity();

            /*if (itemEntity.hasImpulse*/double speedSquared = itemEntity.getDeltaMovement().lengthSqr();
                if (speedSquared > 0.1) {
                var nearbyEntities = itemEntity.level().getEntitiesOfClass(LivingEntity.class, itemEntity.getBoundingBox());
                
                for (LivingEntity livingEntity : nearbyEntities) {
                    int stackSize = itemEntity.getItem().getCount();
                    double speed = itemEntity.getDeltaMovement().length();

                    float damage = (float) (stackSize * speed/* * 10*/);

                    ResourceKey<DamageType> dropForceDamageType = DropForce.DROP_FORCE_DAMAGE_TYPE;
                    DamageSource dropForceDamageSource = livingEntity.damageSources().source(dropForceDamageType, itemEntity);

                    livingEntity.hurt(dropForceDamageSource, damage);
                }
            }
        }
    }
}