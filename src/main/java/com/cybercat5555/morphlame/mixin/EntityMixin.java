package com.cybercat5555.morphlame.mixin;

import com.cybercat5555.morphlame.common.init.MorphlameAttachments;
import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityMixin implements AttachmentTarget {

    @Shadow
    public abstract Level level();

    @Shadow
    public abstract boolean fireImmune();

    @Shadow
    public abstract Vec3 getDeltaMovement();

    @Inject(method = "baseTick", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/Entity;setRemainingFireTicks(I)V"))
    private void decrementSearingTicks(CallbackInfo ci) {
        if (!(this.level() instanceof ServerLevel)) {
            return;
        }
        if (!this.hasAttached(MorphlameAttachments.SEARING_TICKS)) {
            return;
        }
        Vec3 velocity = this.getDeltaMovement();
        long length = Math.round(velocity.length());
        int vecDec = length != (int) length ? Integer.MAX_VALUE : (int) length;
        //noinspection DataFlowIssue
        int updatedSearingTicks = this.getAttached(MorphlameAttachments.SEARING_TICKS) - 1 - vecDec;
        if (updatedSearingTicks <= 0) {
            this.removeAttached(MorphlameAttachments.SEARING_TICKS);
        } else {
            this.setAttached(MorphlameAttachments.SEARING_TICKS, updatedSearingTicks);
        }
    }

    @ModifyVariable(method = "setRemainingFireTicks", at = @At("HEAD"), argsOnly = true, name = "remainingTicks")
    private int searOverride(int remainingTicks) {
        if (this.fireImmune() || !this.hasAttached(MorphlameAttachments.SEARING_TICKS)) {
            return remainingTicks;
        }

        //noinspection DataFlowIssue
        return Math.max(remainingTicks, this.getAttached(MorphlameAttachments.SEARING_TICKS));
    }
}
