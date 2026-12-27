package com.stalemated.spellbladestweaks.client.spell;

import net.minecraft.resources.ResourceLocation;

public enum ChangingIcon {
    RUNIC_ECHOES("echoes"),
    RUNIC_INVOCATION("runic_invocation");

    private final String spellPath;

    ChangingIcon(String spellPath) {
        this.spellPath = spellPath;
    }

    public boolean belongsTo(ResourceLocation spell) {
        return spell.getPath().equals(spellPath);
    }
}
