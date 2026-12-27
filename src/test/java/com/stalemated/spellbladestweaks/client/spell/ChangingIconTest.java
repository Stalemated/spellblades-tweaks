package com.stalemated.spellbladestweaks.client.spell;

import net.minecraft.resources.ResourceLocation;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ChangingIconTest {
    @ParameterizedTest
    @CsvSource({
            "spellbladenext:echoes, true, false",
            "invoke:runic_invocation, false, true",
            "wizards:fireball, false, false",
            "spellbladenext:runic_echoes, false, false"
    })
    void eachModOnlyChangesTheIconOfOneSpell(String spell, boolean changesInSpellblades, boolean changesInInvoke) {
        ResourceLocation id = new ResourceLocation(spell);

        assertEquals(changesInSpellblades, ChangingIcon.RUNIC_ECHOES.belongsTo(id));
        assertEquals(changesInInvoke, ChangingIcon.RUNIC_INVOCATION.belongsTo(id));
    }
}
