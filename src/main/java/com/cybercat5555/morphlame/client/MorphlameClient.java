package com.cybercat5555.morphlame.client;

import com.cybercat5555.morphlame.client.render.entity.DevilmothEntityRenderer;
import com.cybercat5555.morphlame.common.Morphlame;
import com.cybercat5555.morphlame.common.entity.DevilmothEntity;
import com.cybercat5555.morphlame.common.init.MorphlameEntityTypes;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.registries.BuiltInRegistries;
import survivalblock.atmosphere.registrar.Registrant;

public class MorphlameClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        Registrant<EntityRendererProvider<?>> entityRenderers = new Registrant<>(Morphlame.MOD_ID, BuiltInClientRegistries.ENTITY_RENDERER);

        entityRenderers.<EntityRendererProvider<DevilmothEntity>>register(BuiltInRegistries.ENTITY_TYPE.getKey(MorphlameEntityTypes.DEVILMOTH).getPath(), DevilmothEntityRenderer::new);
    }
}
