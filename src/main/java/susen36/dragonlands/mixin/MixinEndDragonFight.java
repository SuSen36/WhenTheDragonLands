package susen36.dragonlands.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.level.dimension.end.EndDragonFight;
import net.minecraft.world.level.levelgen.feature.SpikeFeature;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EndDragonFight.class)
public abstract class MixinEndDragonFight {

    @Shadow @Final
    private ServerBossEvent dragonEvent;

    @Shadow @Final
    private ServerLevel level;

    @Shadow
    private int crystalsAlive;

    @Unique
    private int getTotalCrystals() {
        return SpikeFeature.getSpikesForLevel(this.level).size();
    }

    @Inject(method = "<init>", at = @At("RETURN"))
    private void initBossBar(CallbackInfo ci) {
        dragonEvent.setOverlay(BossEvent.BossBarOverlay.NOTCHED_10);
        updateCrystalBossBar();
    }

    @Inject(method = "updateCrystalCount", at = @At("RETURN"), require = 1)
    private void refreshCrystalBar(CallbackInfo ci) {
        updateCrystalBossBar();
    }

    // Leave vanilla's dragon UUID check and ticksSinceDragonSeen reset intact.
    @ModifyArg(method = "updateDragon", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerBossEvent;setProgress(F)V"), index = 0, require = 1)
    private float crystalBarProgress(float healthProgress) {
        return crystalProgress(getTotalCrystals());
    }

    @ModifyArg(method = "updateDragon", at = @At(value = "INVOKE", target = "Lnet/minecraft/server/level/ServerBossEvent;setName(Lnet/minecraft/network/chat/Component;)V"), index = 0, require = 1)
    private Component crystalBarName(Component dragonName) {
        return crystalName(getTotalCrystals());
    }

    @ModifyExpressionValue(method = "tick", at = @At(value = "CONSTANT", args = "intValue=100"), require = 1)
    private int fasterCrystalScan(int original) {
        return 10;
    }

    @Unique
    private void updateCrystalBossBar() {
        int total = getTotalCrystals();
        this.dragonEvent.setProgress(crystalProgress(total));
        this.dragonEvent.setName(crystalName(total));
    }

    @Unique
    private float crystalProgress(int total) {
        return total > 0 ? (float)Mth.clamp(this.crystalsAlive, 0, total) / total : 0.0F;
    }

    @Unique
    private Component crystalName(int total) {
        return Component.translatable("entity.minecraft.end_crystal").append(": ").append(Component.literal(this.crystalsAlive + "/" + total));
    }
}