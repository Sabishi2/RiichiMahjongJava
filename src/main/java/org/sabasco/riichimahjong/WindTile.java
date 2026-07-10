/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package org.sabasco.riichimahjong;

/**
 *
 * @author veham
 */
public class WindTile implements Tile {

    @Override
    public boolean isHonor() { return true; }

    @Override
    public Suits getSuit() {
        return Suits.WIND;
    }

    enum Winds {
        EAST,
        SOUTH,
        WEST,
        NORTH
    }
}
