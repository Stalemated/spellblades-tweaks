package com.stalemated.spellbladestweaks.config;

import com.stalemated.lib.config.SLibConfig;
import com.stalemated.lib.config.SyncedConfigManager;
import com.stalemated.spellbladestweaks.SpellbladesTweaks;

public final class SpellbladesTweaksConfigRegistry {
    public static final SyncedConfigManager<SpellbladesTweaksConfig> CONFIG = SLibConfig.synced(SpellbladesTweaks.MOD_ID, SpellbladesTweaksConfig.class).build();

    private SpellbladesTweaksConfigRegistry() {
    }

    public static void register() {
        CONFIG.register();
    }
}
