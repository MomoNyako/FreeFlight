package io.github.momonyako.freeflight.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {

    private static final double ACCELERATION = 0.05;   // 2 m/s²
    private static final double MAX_SPEED = 1.675;     // 33.5 m/s 烟花火箭上限

    @Inject(method = "travel", at = @At("TAIL"))
    private void onTravelTail(Vec3 travelVector, CallbackInfo ci) {
        LivingEntity self = (LivingEntity) (Object) this;
        if (self != Minecraft.getInstance().player) return;
        if (!self.isFallFlying()) return;
        if (self.zza <= 0) return;
        if (self.isInWater()) return;

        double pitch = self.getXRot();
        if (pitch > 30.0) return;

        Vec3 velocity = self.getDeltaMovement();
        Vec3 lookAngle = self.getLookAngle();

        double forwardSpeed = velocity.dot(lookAngle);
        double targetSpeed = Math.min(forwardSpeed + ACCELERATION, MAX_SPEED);
        double boost = targetSpeed - forwardSpeed;

        self.setDeltaMovement(velocity.add(lookAngle.scale(boost)));
    }
}
