package com.stalemated.spellbladestweaks;

import com.stalemated.lib.client.SLibConfigScreens;
import com.stalemated.spellbladestweaks.client.magus.MagusAfterimages;
import com.stalemated.spellbladestweaks.config.SpellbladesTweaksConfigScreen;
import net.fabricmc.api.ClientModInitializer;

public final class SpellbladesTweaksClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        SLibConfigScreens.register(SpellbladesTweaks.MOD_ID, () -> SpellbladesTweaksConfigScreen::create);
        MagusAfterimages.register();
    }
}
