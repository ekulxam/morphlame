package com.cybercat5555.morphlame.common.init;

import com.cybercat5555.morphlame.common.Morphlame;
import com.mojang.serialization.Codec;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import survivalblock.atmosphere.registrar.special.AttachmentTypeRegistrant;

public final class MorphlameAttachments {
    private MorphlameAttachments() {
    }

    public static final AttachmentTypeRegistrant REGISTRANT = new AttachmentTypeRegistrant(Morphlame.MOD_ID);

    public static final AttachmentType<Integer> SEARING_TICKS = REGISTRANT.register("searing", builder -> builder
            .initializer(() -> 0)
            .persistent(Codec.INT)
    );

    public static void init() {
        // NO-OP
    }
}
