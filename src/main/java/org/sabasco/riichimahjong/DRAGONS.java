/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */

package org.sabasco.riichimahjong;

import lombok.Getter;

public enum DRAGONS implements TileValueType {
    GREEN("Green", 0),
    WHITE("White", 1),
    RED("Red", 2);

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


    DRAGONS(String label, int numberValue) {
        this.label = label;
        this.numberValue = numberValue;
    }

}