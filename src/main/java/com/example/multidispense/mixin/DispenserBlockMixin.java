package com.example.multidispense.mixin;

import com.example.multidispense.MultiDispenseMod;
import net.minecraft.block.BlockState;
import net.minecraft.block.DispenserBlock;
import net.minecraft.block.entity.BlockEntity;
import net.minecraft.block.entity.DispenserBlockEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.random.Random;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Replaces the single dispense that normally happens when a dispenser/dropper
 * is powered with a burst of {@link MultiDispenseMod#ITEMS_PER_PULSE} dispenses.
 *
 * DropperBlock extends DispenserBlock and does NOT override scheduledTick, so
 * this one mixin covers BOTH dispensers and droppers. The invoker call is
 * virtual, so a dropper still runs the dropper's own dispense logic.
 */
@Mixin(DispenserBlock.class)
public class DispenserBlockMixin {

    @Inject(method = "scheduledTick", at = @At("HEAD"), cancellable = true)
    private void multidispense$burst(BlockState state, ServerWorld world, BlockPos pos, Random random, CallbackInfo ci) {
        DispenserBlockInvoker invoker = (DispenserBlockInvoker) this;

        for (int n = 0; n < MultiDispenseMod.ITEMS_PER_PULSE; n++) {
            invoker.multidispense$invokeDispense(world, state, pos);

            // Stop early once the container is empty so we don't spam the
            // "nothing to dispense" click 12 times.
            BlockEntity be = world.getBlockEntity(pos);
            if (be instanceof DispenserBlockEntity container && container.isEmpty()) {
                break;
            }
        }

        // We fully replaced the vanilla single dispense, so cancel the original.
        ci.cancel();
    }
}
