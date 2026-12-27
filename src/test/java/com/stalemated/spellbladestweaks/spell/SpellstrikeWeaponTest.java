package com.stalemated.spellbladestweaks.spell;

import net.spell_engine.api.spell.SpellContainer;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SpellstrikeWeaponTest {
    @Test
    void anItemWithoutSpellsIsIgnored() {
        assertFalse(SpellstrikeWeapon.holdsSpells(null));
    }

    @Test
    void aSpellWeaponStillCounts() {
        SpellContainer container = new SpellContainer(SpellContainer.ContentType.MAGIC, false, null, 0, List.of("spellbladenext:spellstrike"));

        assertTrue(SpellstrikeWeapon.holdsSpells(container));
    }
}
