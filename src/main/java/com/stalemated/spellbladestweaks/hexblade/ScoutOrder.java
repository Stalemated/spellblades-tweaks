package com.stalemated.spellbladestweaks.hexblade;

public enum ScoutOrder {
    FOLLOW,
    LOOK,
    WAIT;

    public static final int STOP_DISTANCE = 2;

    public static ScoutOrder of(double distance, boolean returningHome, boolean playerInvisible) {
        if (returningHome || playerInvisible) return WAIT;
        return distance > STOP_DISTANCE ? FOLLOW : LOOK;
    }
}
