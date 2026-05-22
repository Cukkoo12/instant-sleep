package com.cukkoo.instantsleep.mixin;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.clock.ClockTimeMarkers;
import net.minecraft.world.clock.ServerClockManager;
import net.minecraft.world.clock.WorldClock;
import net.minecraft.world.clock.WorldClocks;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BedBlock.class)
public class BedBlockMixin {

    @Inject(
        method = "useWithoutItem(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/phys/BlockHitResult;)Lnet/minecraft/world/InteractionResult;",
        at = @At("HEAD"),
        cancellable = true
    )
    private void instantsleep$useWithoutItem(
            BlockState state, Level level, BlockPos pos, Player player,
            BlockHitResult hit, CallbackInfoReturnable<InteractionResult> cir) {

        if (level.isClientSide()) return;
        if (!(level instanceof ServerLevel serverLevel)) return;

        ServerClockManager clockManager = serverLevel.clockManager();

        // WorldClock registry'sinden OVERWORLD holder'ı al
        Holder<WorldClock> clockHolder = serverLevel.registryAccess()
            .lookupOrThrow(Registries.WORLD_CLOCK)
            .getOrThrow(WorldClocks.OVERWORLD);

        long totalTicks = clockManager.getTotalTicks(clockHolder);
        long timeOfDay = totalTicks % 24000;

        // Gündüzse (gece başlamadıysa) normal davranışa bırak
        if (timeOfDay < 12542) return;

        // Anında sabaha atla
        clockManager.moveToTimeMarker(clockHolder, ClockTimeMarkers.WAKE_UP_FROM_SLEEP);

        // Uyuyan tüm oyuncuları uyandır
        serverLevel.players().forEach(p -> {
            if (p.isSleeping()) {
                p.stopSleepInBed(true, true);
            }
        });

        cir.setReturnValue(InteractionResult.SUCCESS);
    }
}
