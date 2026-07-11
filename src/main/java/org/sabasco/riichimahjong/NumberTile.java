/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.sabasco.riichimahjong;

import lombok.Getter;

public class NumberTile extends Tile {
    
    private final boolean terminal;

    @Getter
    private final int number;

    public NumberTile(SUITS suit, int number) {
        super(suit);
        this.number = number;        
        this.terminal = (number == 1 || number == 9);     
    }

    @Override
    public boolean isHonor() {
        return false;
    }

    public boolean isTerminal() {
        return this.terminal;
    }

}
