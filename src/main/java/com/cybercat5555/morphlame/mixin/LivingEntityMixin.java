package com.cybercat5555.morphlame.mixin;

import com.cybercat5555.morphlame.common.init.MorphlameAttachments;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.Holder;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(LivingEntity.class)
public class LivingEntityMixin {
    @WrapOperation(method = "hurtServer", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;hasEffect(Lnet/minecraft/core/Holder;)Z"))
    private boolean noFireRes(LivingEntity instance, Holder<MobEffect> effect, Operation<Boolean> original) {
        return original.call(instance, effect) && (effect != MobEffects.FIRE_RESISTANCE || instance.getAttachedOrElse(MorphlameAttachments.SEARING_TICKS, 0) <= 0);
    }
}
