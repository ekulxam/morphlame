package com.cybercat5555.morphlame.common.init;

import com.cybercat5555.morphlame.common.Morphlame;
import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import survivalblock.atmosphere.registrar.special.AttachmentTypeRegistrant;

public final class MorphlameAttachments {
    public static final int SWARM_TICKS_PER_LEVEL = 40;
    public static final int MAX_SWARM_LEVELS = 4;
    public static final int MAX_SWARM_TICKS = SWARM_TICKS_PER_LEVEL * MAX_SWARM_LEVELS;

    private MorphlameAttachments() {
    }

    public static final AttachmentTypeRegistrant REGISTRANT = new AttachmentTypeRegistrant(Morphlame.MOD_ID);

    public static final AttachmentType<Integer> SEARING_TICKS = integerAttachment("searing_ticks", false);
    public static final AttachmentType<Integer> STEAL_TICKS = integerAttachment("steal_ticks", true);
    public static final AttachmentType<Integer> SWARM_TICKS = integerAttachment("swarm_ticks", true);

    private static AttachmentType<Integer> integerAttachment(String name, boolean synced) {
        return REGISTRANT.register(name, builder -> {
                builder.initializer(() -> 0).persistent(Codec.INT);
                if (synced) {
                    builder.syncWith(ByteBufCodecs.INT, AttachmentSyncPredicate.all());
                }
            }
        );
    }

    public static void init() {
        ServerTickEvents.END_LEVEL_TICK.register(serverLevel -> {
            for (ServerPlayer player : serverLevel.players()) {
                if (player.hasAttached(STEAL_TICKS)) {
                    //noinspection DataFlowIssue
                    int updated = player.getAttached(STEAL_TICKS) - 1;
                    if (updated <= 0) {
                        player.removeAttached(STEAL_TICKS);
                    } else {
                        player.setAttached(STEAL_TICKS, Math.min(10, updated));

                        int swarmTicks = player.getAttachedOrElse(SWARM_TICKS, 0) + 1;
                        player.setAttached(SWARM_TICKS, Math.min(MAX_SWARM_TICKS, swarmTicks));
                    }
                } else {
                    if (player.hasAttached(SWARM_TICKS)) {
                        //noinspection DataFlowIssue
                        int updated = player.getAttached(SWARM_TICKS) - 1;
                        if (updated <= 0) {
                            player.removeAttached(SWARM_TICKS);
                        } else {
                            player.setAttached(SWARM_TICKS, Math.min(MAX_SWARM_TICKS, updated));
                        }
                    }
                }
            }
        });
    }

    public static void buildupSteal(Player player) {
        player.setAttached(STEAL_TICKS, 2);
    }

    public static int getSwarmLevel(Player player) {
        return Math.clamp(Math.floorDiv(player.getAttachedOrElse(SWARM_TICKS, 0), MAX_SWARM_LEVELS), 0, MAX_SWARM_LEVELS);
    }

    public static float getSwarmOverlayAlpha(Player player) {
        return Math.clamp((float) player.getAttachedOrElse(SWARM_TICKS, 0) / (SWARM_TICKS_PER_LEVEL * (MAX_SWARM_LEVELS - 1)), 0F, 1F);
    }
}
