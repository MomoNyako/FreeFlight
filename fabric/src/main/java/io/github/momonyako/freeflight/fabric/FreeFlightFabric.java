package io.github.momonyako.freeflight.fabric;

import io.github.momonyako.freeflight.FreeFlight;
import net.fabricmc.api.ModInitializer;

public final class FreeFlightFabric implements ModInitializer {
    @Override
    public void onInitialize() {
        FreeFlight.init();
    }
}
