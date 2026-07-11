package org.sabasco.riichimahjong;

import lombok.Getter;

public enum WINDS implements TileValueType {
    EAST("East"),
    SOUTH("South"),
    WEST("West"),
    NORTH("North");

    @Override
    public boolean isHonor() {
        return true;
    }

    @Getter
    public final String label;

    WINDS(String label) {
        this.label = label;
    }

}