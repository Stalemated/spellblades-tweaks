package com.stalemated.spellbladestweaks.compat;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class SpellbladesMixinCancellerTest {
    @Test
    void onlyTheAfterimageMixinIsCancelled() {
        SpellbladesMixinCanceller canceller = new SpellbladesMixinCanceller();

        assertTrue(canceller.shouldCancel(List.of(), "com.spellbladenext.mixin.RenderMixin"));
        assertFalse(canceller.shouldCancel(List.of(), "com.spellbladenext.mixin.SpellRenderMixin"));
    }
}
