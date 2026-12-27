package com.cybercat5555.morphlame.common.init;

import com.cybercat5555.morphlame.common.Morphlame;
import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.core.particles.SimpleParticleType;
import survivalblock.atmosphere.registrar.delayed.DelayedParticleTypeRegistrant;

import java.util.List;

public final class MorphlameParticleTypes {
    private MorphlameParticleTypes() {
    }

    public static final DelayedParticleTypeRegistrant REGISTRANT = new DelayedParticleTypeRegistrant(Morphlame.MOD_ID);

    public static final SimpleParticleType MOTH_CENTER = REGISTRANT.register("moth_center", FabricParticleTypes.simple());
    public static final SimpleParticleType MOTH_LEFT = REGISTRANT.register("moth_left", FabricParticleTypes.simple());
    public static final SimpleParticleType MOTH_RIGHT = REGISTRANT.register("moth_right", FabricParticleTypes.simple());
    public static final SimpleParticleType BURNING_MOTH_CENTER = REGISTRANT.register("burning_moth_center", FabricParticleTypes.simple());
    public static final SimpleParticleType BURNING_MOTH_LEFT = REGISTRANT.register("burning_moth_left", FabricParticleTypes.simple());
    public static final SimpleParticleType BURNING_MOTH_RIGHT = REGISTRANT.register("burning_moth_right", FabricParticleTypes.simple());

    public static final List<SimpleParticleType> MOTH = List.of(MOTH_CENTER, MOTH_LEFT, MOTH_RIGHT);
    public static final List<SimpleParticleType> BURNING_MOTH = List.of(BURNING_MOTH_CENTER, BURNING_MOTH_LEFT, BURNING_MOTH_RIGHT);

    public static void init() {
        REGISTRANT.consumeAll();
    }
}
