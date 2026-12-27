package com.stalemated.spellbladestweaks.compat;

import com.bawnorton.mixinsquared.api.MixinCanceller;

import java.util.List;

public final class SpellbladesMixinCanceller implements MixinCanceller {
    private static final String AFTERIMAGE_MIXIN = "com.spellbladenext.mixin.RenderMixin";

    @Override
    public boolean shouldCancel(List<String> targetClassNames, String mixinClassName) {
        return AFTERIMAGE_MIXIN.equals(mixinClassName);
    }
}
