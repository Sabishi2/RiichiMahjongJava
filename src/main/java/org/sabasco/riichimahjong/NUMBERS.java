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

    public static NUMBERS getEnumByNumberValue(int numberValue) {
        return switch(numberValue) {
            case 1 -> NUMBERS.ONE;
            case 2 -> NUMBERS.TWO;
            case 3 -> NUMBERS.THREE;
            case 4 -> NUMBERS.FOUR;
            case 5 -> NUMBERS.FIVE;
            case 6 -> NUMBERS.SIX;
            case 7 -> NUMBERS.SEVEN;
            case 8 -> NUMBERS.EIGHT;
            case 9 -> NUMBERS.NINE;
            default -> NUMBERS.ONE;
        };
    } 

    public boolean isTerminal() {
        return this.equals(NUMBERS.ONE) || this.equals(NUMBERS.NINE); 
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

    NUMBERS(Integer numberValue) {
        this.label = numberValue.toString();
        this.numberValue = numberValue;
    }

}
