package io.github.MomoNyako.freeflight.fabric;

import io.github.MomoNyako.freeflight.Freeflight;
import net.fabricmc.api.ModInitializer;

public final class FreeflightFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        Freeflight.init();
    }
}
