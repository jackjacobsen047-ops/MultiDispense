package com.example.multidispense.mixin;

import net.minecraft.block.BlockState;
import net.minecraft.block.DispenserBlock;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.util.math.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/**
 * Exposes DispenserBlock's protected dispense(...) so the mixin can call it
 * repeatedly. The call is virtual, so DropperBlock's override is respected.
 */
@Mixin(DispenserBlock.class)
public interface DispenserBlockInvoker {

    @Invoker("dispense")
    void multidispense$invokeDispense(ServerWorld world, BlockState state, BlockPos pos);
}
