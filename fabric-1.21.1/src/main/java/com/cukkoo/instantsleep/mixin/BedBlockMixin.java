package com.cukkoo.instantsleep.mixin;

import net.minecraft.block.BedBlock;
import net.minecraft.block.BlockState;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BedBlock.class)
public class BedBlockMixin {

    @Inject(
        method = "onUse(Lnet/minecraft/block/BlockState;Lnet/minecraft/world/World;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/util/Hand;Lnet/minecraft/util/hit/BlockHitResult;)Lnet/minecraft/util/ActionResult;",
        at = @At("HEAD"),
        cancellable = true
    )
    private void instantsleep$onUse(
            BlockState state, World world, BlockPos pos, PlayerEntity player,
            Hand hand, BlockHitResult hit, CallbackInfoReturnable<ActionResult> cir) {

        if (world.isClient()) return;
        if (!(world instanceof ServerWorld serverWorld)) return;

        long timeOfDay = serverWorld.getTimeOfDay() % 24000L;
        if (timeOfDay < 12542L) return;

        serverWorld.setTimeOfDay(serverWorld.getTimeOfDay() - timeOfDay + 24000L);

        serverWorld.getPlayers().forEach(p -> {
            if (p.isSleeping()) p.wakeUp(true, true);
        });

        cir.setReturnValue(ActionResult.SUCCESS);
    }
}
