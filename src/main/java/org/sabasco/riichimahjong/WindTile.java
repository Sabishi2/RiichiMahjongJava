/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.sabasco.riichimahjong;

import lombok.Getter;

public class WindTile extends Tile {

    @Getter
    private final WINDS wind;

    @Override
    public boolean isHonor() { return true; }

    public WindTile(SUITS suit, WINDS wind) {
        super(suit);
        this.wind = wind;
    }

    public enum WINDS {
        EAST,
        SOUTH,
        WEST,
        NORTH
    }
}
