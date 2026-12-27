package com.stalemated.spellbladestweaks.config;

import com.stalemated.lib.config.annotation.Comment;
import com.stalemated.lib.config.annotation.Sync;
import com.stalemated.lib.config.network.SyncMode;

@Sync(SyncMode.OVERRIDE_CLIENT)
public class SpellbladesTweaksConfig {
    @Comment("Damage from spells counts as magic for the Hexblades, so casting can bring their invasions. Spellblades and Such only counts vanilla magic damage")
    public boolean spellDamageAttractsHexblades = false;
}
