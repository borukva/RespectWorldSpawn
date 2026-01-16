package com.rikaisan.mixin;

import com.mojang.authlib.GameProfile;
import com.rikaisan.ModInit;
import net.minecraft.network.packet.c2s.common.SyncedClientOptions;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ServerPlayerEntity.class)
public abstract class ServerPlayerEntityMixin extends net.minecraft.entity.player.PlayerEntity {
    public ServerPlayerEntityMixin(World world, GameProfile profile) {
        super(world, profile);
    }

    @Inject(method = "getWorldSpawnPos", at = @At("HEAD"), cancellable = true)
    private void onGetWorldSpawnPos(ServerWorld world, BlockPos basePos, CallbackInfoReturnable<BlockPos> cir) {
        if (world.getGameRules().getBoolean(ModInit.RESPECT_SPAWN_HEIGHT)) {
            cir.setReturnValue(basePos);
        }
    }

    @Inject(method = "<init>", at = @At("RETURN"))
    private void onConstructor(MinecraftServer server, ServerWorld world, GameProfile profile, SyncedClientOptions clientOptions, CallbackInfo ci) {
        if (world.getGameRules().getBoolean(ModInit.RESPECT_SPAWN_ROTATION)) {
            float spawnAngle = world.getSpawnPoint().yaw();

            this.setYaw(spawnAngle);
            this.setHeadYaw(spawnAngle);
            this.setBodyYaw(spawnAngle);
        }
    }
}