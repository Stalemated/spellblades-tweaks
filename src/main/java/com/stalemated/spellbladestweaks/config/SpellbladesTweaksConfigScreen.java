package com.stalemated.spellbladestweaks.config;

import com.stalemated.lib.compat.yacl.builder.YaclCategoryBuilder;
import com.stalemated.lib.compat.yacl.builder.YaclScreenBuilder;
import com.stalemated.lib.config.ConfigManager;
import com.stalemated.spellbladestweaks.SpellbladesTweaks;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class SpellbladesTweaksConfigScreen {
    private SpellbladesTweaksConfigScreen() {
    }

    public static Screen create(Screen parent) {
        return builder(parent, SpellbladesTweaksConfigRegistry.CONFIG).generateScreen();
    }

    static YaclScreenBuilder builder(Screen parent, ConfigManager<SpellbladesTweaksConfig> config) {
        return YaclScreenBuilder.create(parent, Component.translatable("spellblades_tweaks.config.title"), SpellbladesTweaks.MOD_ID)
                .category(config, "general", YaclCategoryBuilder::autoGenerate);
    }
}
