package com.cybercat5555.morphlame.common.init;

import com.cybercat5555.morphlame.common.Morphlame;
import com.cybercat5555.morphlame.common.entity.DevilmothEntity;
import com.google.common.reflect.Reflection;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.ai.attributes.Attributes;
import survivalblock.atmosphere.registrar.delayed.DelayedEntityTypeRegistrant;

public final class MorphlameEntityTypes {
    private MorphlameEntityTypes() {
    }

    public static final DelayedEntityTypeRegistrant REGISTRANT = new DelayedEntityTypeRegistrant(Morphlame.MOD_ID);

    public static final EntityType<DevilmothEntity> DEVILMOTH = REGISTRANT.register(
            Ids.DEVILMOTH,
            EntityType.Builder.of(DevilmothEntity::new, MobCategory.MISC)
                    .sized(0.8F, 0.8F)
                    .eyeHeight(0.4F)
    );

    public static void init() {
        REGISTRANT.consumeAll();
        //noinspection DataFlowIssue
        FabricDefaultAttributeRegistry.register(
                DEVILMOTH,
                DevilmothEntity.createMonsterAttributes()
                        .add(Attributes.MOVEMENT_SPEED, 0.1F)
                        .add(Attributes.FLYING_SPEED, 0.15F)
                        .add(Attributes.ATTACK_DAMAGE, 0.05F)
        );
        Reflection.initialize(DevilmothEntity.class); // ensure
    }

    public static final class Ids {
        private Ids() {
        }

        public static final ResourceKey<EntityType<?>> DEVILMOTH = REGISTRANT.createKey("devilmoth");
    }
}
