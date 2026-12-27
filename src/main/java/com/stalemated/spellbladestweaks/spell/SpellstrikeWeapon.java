package com.stalemated.spellbladestweaks.spell;

import net.spell_engine.api.spell.SpellContainer;

public final class SpellstrikeWeapon {
    private SpellstrikeWeapon() {
    }

    public static boolean holdsSpells(SpellContainer container) {
        return container != null;
    }
}
