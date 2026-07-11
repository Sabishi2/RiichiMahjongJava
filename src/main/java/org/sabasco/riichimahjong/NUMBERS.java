/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */

package org.sabasco.riichimahjong;

import lombok.Getter;

public enum NUMBERS implements TileValueType {
    ONE(1),
    TWO(2),
    THREE(3),
    FOUR(4),
    FIVE(5),
    SIX(6),
    SEVEN(7),
    EIGHT(8),
    NINE(9);

    public boolean isTerminal() {
        return this.equals(NUMBERS.ONE) || this.equals(NUMBERS.NINE); 
    }

    @Override
    public boolean isHonor() {
        return false;
    }

    @Getter
    public final String label;
    public final Integer numberValue;

    NUMBERS(Integer numberValue) {
        this.label = numberValue.toString();
        this.numberValue = numberValue;
    }

}
