package com.cybercat5555.morphlame.mixin;

import com.cybercat5555.morphlame.common.entity.DevilmothEntity;
import com.cybercat5555.morphlame.common.init.MorphlameItems;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.sensing.PlayerSensor;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(PlayerSensor.class)
public class PlayerSensorMixin {
    @WrapOperation(method = "lambda$doTick$0", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;closerThan(Lnet/minecraft/world/entity/Entity;D)Z"))
    private <T> boolean playersWithLight(LivingEntity instance, Entity entity, double distance, Operation<Boolean> original) {
        if (!(instance instanceof DevilmothEntity devilmoth) || !(entity instanceof Player player)) {
            return original.call(instance, entity, distance);
        }
        return !devilmoth.isNeutral() && !devilmoth.shouldPacify(player) && original.call(devilmoth, player, distance);
    }
}
