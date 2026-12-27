package com.stalemated.spellbladestweaks;

import com.stalemated.spellbladestweaks.config.SpellbladesTweaksConfigRegistry;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class SpellbladesTweaks implements ModInitializer {
    public static final String MOD_ID = "spellblades_tweaks";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        SpellbladesTweaksConfigRegistry.register();
    }
}
