package io.github.momonyako.freeflight.forge;

import io.github.momonyako.freeflight.FreeFlight;
import net.minecraftforge.fml.common.Mod;

@Mod(FreeFlight.MOD_ID)
public final class FreeFlightForge {

    public FreeFlightForge() {
        FreeFlight.init();
    }
}
