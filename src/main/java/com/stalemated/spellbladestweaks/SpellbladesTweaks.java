package com.stalemated.spellbladestweaks;

import com.stalemated.spellbladestweaks.config.SpellbladesTweaksConfigRegistry;
import com.stalemated.spellbladestweaks.hexblade.HexThreat;
import net.fabricmc.api.ModInitializer;

public final class SpellbladesTweaks implements ModInitializer {
    public static final String MOD_ID = "spellblades_tweaks";

    @Override
    public void onInitialize() {
        SpellbladesTweaksConfigRegistry.register();
        HexThreat.register();
    }
}
