package com.example.multidispense;

import net.fabricmc.api.ModInitializer;

public class MultiDispenseMod implements ModInitializer {

    /**
     * How many items a dispenser or dropper ejects per redstone pulse.
     * Change this number to adjust the behaviour, then rebuild.
     */
    public static final int ITEMS_PER_PULSE = 12;

    @Override
    public void onInitialize() {
        // Nothing to set up at runtime — the behaviour is applied by the mixins
        // (see DispenserBlockMixin / DispenserBlockInvoker).
    }
}
