package susen36.dragonlands.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.levelgen.feature.SpikeFeature;
import net.minecraft.world.level.levelgen.feature.configurations.SpikeConfiguration;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(SpikeFeature.class)
public abstract class MixinSpikeFeature {

    @WrapOperation(
        method = "placeSpike", require = 1,
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/core/BlockPos;distToLowCornerSqr(DDD)D"
        )
    )
    private double modifyRadiusCheck(BlockPos pos, double cx, double y, double cz, Operation<Double> original, ServerLevelAccessor level, RandomSource random, SpikeConfiguration config, SpikeFeature.EndSpike spike) {
        original.call(pos, cx, y, cz);
        int baseR = spike.getRadius();
        double originalThreshold = baseR * baseR + 1;
        
        if (spike.isGuarded()) {
            int cageHalfWidth = 2;
            boolean insideSquare = Math.abs(pos.getX() - (int)cx) <= cageHalfWidth && Math.abs(pos.getZ() - (int)cz) <= cageHalfWidth;
            return insideSquare ? 0.0D : originalThreshold + 1.0D;
        }

        int seaLevel = level.getSeaLevel();
        
        float progress = (float)(pos.getY() - seaLevel) / (float)(spike.getHeight() - seaLevel);
        int currentR = progress < 0.667F ? baseR : Mth.ceil(baseR * 0.6F);
        
        double newThreshold = currentR * currentR + 1;
        
        double distance = Mth.square(pos.getX() - cx) + Mth.square(pos.getY() - y) + Mth.square(pos.getZ() - cz);
        return distance - newThreshold + originalThreshold;
    }
}