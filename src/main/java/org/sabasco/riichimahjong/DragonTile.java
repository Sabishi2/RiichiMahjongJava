/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.sabasco.riichimahjong;

import lombok.Getter;

public class DragonTile extends Tile {

    @Getter
    private final DRAGONS dragon;

    @Override
    public boolean isHonor() { return true; }


    public DragonTile(SUITS suit, DRAGONS dragon) {
        super(suit);
        this.dragon = dragon;
    }

    public enum DRAGONS {
        GREEN,
        WHITE,
        RED
    }

}
