package org.sabasco.riichimahjong;

import lombok.Getter;

public enum WINDS implements TileValueType {
    EAST("East", 0),
    SOUTH("South", 1),
    WEST("West", 2),
    NORTH("North", 3);

    @Override
    public boolean isHonor() {
        return true;
    }

    @Override
    public boolean isTerminalOrHonor() {
        return true;
    }
    
    @Override
    public boolean isNumber() {
        return false;
    }


    @Getter
    public final String label;

    @Getter
    public final int numberValue;
    
    WINDS(String label, int numberValue) {
        this.label = label;
        this.numberValue = numberValue;
    }

}