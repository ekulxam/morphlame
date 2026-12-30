package com.cybercat5555.morphlame.common.init;

import com.cybercat5555.morphlame.common.Morphlame;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.damagesource.DamageType;
import survivalblock.atmosphere.registrar.dynamic.DamageTypeRegistrant;

public class MorphlameDamageTypes {
    public static final DamageTypeRegistrant REGISTRANT = new DamageTypeRegistrant(Morphlame.MOD_ID);

    public static final ResourceKey<DamageType> DEVILMOTH_STING = REGISTRANT.register("devilmoth_sting", "morphlame.devilmoth_sting");
}
