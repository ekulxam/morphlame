package com.cybercat5555.morphlame.mixin.client;

import com.cybercat5555.morphlame.common.Morphlame;
import com.cybercat5555.morphlame.common.init.MorphlameAttachments;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.Map;

@Mixin(Hud.class)
public abstract class HudMixin {
    @Unique
    private static final Map<Integer, Identifier> morphlame$MOTH_OVERLAY_LOCATIONS = Map.of(
            1, Morphlame.id("textures/misc/moth_swarm_1.png"),
            2, Morphlame.id("textures/misc/moth_swarm_2.png"),
            3, Morphlame.id("textures/misc/moth_swarm_3.png"),
            4, Morphlame.id("textures/misc/moth_swarm_3.png")
    );

    @Shadow
    @Final
    private Minecraft minecraft;

    @Shadow
    protected abstract void extractTextureOverlay(GuiGraphicsExtractor graphics, Identifier texture, float alpha);

    @Inject(method = "extractCameraOverlays", at = @At("HEAD"))
    private void mothVignette(GuiGraphicsExtractor graphics, CallbackInfo ci) {
        Player player = this.minecraft.getCameraEntity() instanceof Player p ? p : this.minecraft.player;
        if (player == null) {
            return;
        }
        int level = MorphlameAttachments.getSwarmLevel(player);
        if (level > 0 && level <= 4) {
            this.extractTextureOverlay(graphics, morphlame$MOTH_OVERLAY_LOCATIONS.get(level), MorphlameAttachments.getSwarmOverlayAlpha(player));
        }
    }
}
