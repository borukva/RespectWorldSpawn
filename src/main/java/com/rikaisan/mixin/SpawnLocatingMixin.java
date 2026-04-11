package com.rikaisan.mixin;

import com.rikaisan.ModInit;
import net.minecraft.server.network.SpawnLocating;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.concurrent.CompletableFuture;

@Mixin(SpawnLocating.class)
public abstract class SpawnLocatingMixin {
    @Inject(method = "locateSpawnPos", at = @At("HEAD"), cancellable = true)
    private static void onLocateSpawnPos(ServerWorld world, BlockPos basePos, CallbackInfoReturnable<CompletableFuture<Vec3d>> cir) {
        if (world.getGameRules().getBoolean(ModInit.RESPECT_SPAWN_HEIGHT)) {
            cir.setReturnValue(CompletableFuture.completedFuture(Vec3d.ofBottomCenter(basePos)));
        }
    }
}