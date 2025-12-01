package net.xiaoyu.drop_force;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.*;
import net.minecraft.world.damagesource.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.registries.*;

@Mod(DropForce.MOD_ID)
public class DropForce {
    public static final String MOD_ID = "drop_force";

    public static final DeferredRegister<DamageType> DAMAGE_TYPES = DeferredRegister.create(Registries.DAMAGE_TYPE, MOD_ID);

    public static final ResourceKey<DamageType> DROP_FORCE_DAMAGE_TYPE = ResourceKey.create(
        Registries.DAMAGE_TYPE, ResourceLocation.fromNamespaceAndPath(MOD_ID, MOD_ID)
    );
    
    public DropForce(IEventBus modEventBus) {
        DAMAGE_TYPES.register(modEventBus);
    }
}