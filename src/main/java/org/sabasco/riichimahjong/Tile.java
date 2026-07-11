/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.sabasco.riichimahjong;

import lombok.Getter;

public abstract class Tile {

    @Getter
    private final SUITS suit;

    abstract boolean isHonor();

    public Tile(SUITS suit) {
        this.suit = suit;
    }

    public enum SUITS {
        PIN,
        SOU,
        MAN,
        WIND,
        DRAGON
    }

}
