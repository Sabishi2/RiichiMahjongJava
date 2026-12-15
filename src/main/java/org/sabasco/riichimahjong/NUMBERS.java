/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */

package org.sabasco.riichimahjong;

import lombok.Getter;

public enum Numbers implements TileValueType {
    ONE(1),
    TWO(2),
    THREE(3),
    FOUR(4),
    FIVE(5),
    SIX(6),
    SEVEN(7),
    EIGHT(8),
    NINE(9);

    public static Numbers getEnumByNumberValue(int numberValue) {
        return switch(numberValue) {
            case 1 -> Numbers.ONE;
            case 2 -> Numbers.TWO;
            case 3 -> Numbers.THREE;
            case 4 -> Numbers.FOUR;
            case 5 -> Numbers.FIVE;
            case 6 -> Numbers.SIX;
            case 7 -> Numbers.SEVEN;
            case 8 -> Numbers.EIGHT;
            case 9 -> Numbers.NINE;
            default -> Numbers.ONE;
        };
    } 

    public boolean isTerminal() {
        return this.equals(Numbers.ONE) || this.equals(Numbers.NINE); 
    }

    @Override
    public boolean isHonor() {
        return false;
    }

    @Override
    public boolean isTerminalOrHonor() {
        return isTerminal();
    }

    @Override
    public boolean isNumber() {
        return true;
    }

    @Getter
    public final String label;

    @Getter
    public final int numberValue;

    Numbers(Integer numberValue) {
        this.label = numberValue.toString();
        this.numberValue = numberValue;
    }

}
