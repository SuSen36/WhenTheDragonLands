package susen36.dragonlands.mixin;

import net.minecraft.world.entity.AreaEffectCloud;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = AreaEffectCloud.class)
public abstract class MixinAreaEffectCloud {
    @Shadow
    private int duration;

    @Shadow
    private float radiusPerTick;

    @Shadow
    private LivingEntity owner;

    @Shadow
    public abstract float getRadius();

    @Shadow
    public abstract void setRadius(float p_19713_);

    @Inject(method = "setOwner", at = @At("TAIL"))
    private void onSetOwner(LivingEntity owner, CallbackInfo ci) {
        if (owner instanceof EnderDragon) {
            this.getSelf().setDeltaMovement(0, -1, 0);
            this.getSelf().noPhysics = false;
        }
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void dragonBreathTick(CallbackInfo ci) {
        if (this.owner instanceof EnderDragon) {
            this.dragonBreathTick();
        }
    }

    @Unique
    private void dragonBreathTick() {
        AreaEffectCloud self = this.getSelf();
        self.move(MoverType.SELF, self.getDeltaMovement());

        if (!self.level().isClientSide) {
            if (self.tickCount >= this.duration) {
                self.discard();
                return;
            }

            float f = this.getRadius();

            if (this.radiusPerTick != 0.0F) {
                f += this.radiusPerTick;
                this.setRadius(Math.min(f, 4.0F));
            }
        }
    }

    private AreaEffectCloud getSelf() {
        return (AreaEffectCloud) (Object) this;
    }
}